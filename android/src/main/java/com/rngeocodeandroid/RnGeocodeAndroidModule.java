
package com.rngeocodeandroid;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class RnGeocodeAndroidModule extends NativeRnGeocodeAndroidSpec {
    private final ReactApplicationContext reactApplicationContext;

    public RnGeocodeAndroidModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.reactApplicationContext = reactContext;
    }

    public static final String NAME = NativeRnGeocodeAndroidSpec.NAME;


    @Override
    public WritableMap reverseGeocode(double latitude, double longitude) {
        Context context = reactApplicationContext;
        if (context == null) {
            throw new RuntimeException("Context is not available for reverse geocoding");
        }

        if (!Geocoder.isPresent()) {
            throw new RuntimeException("Geocoder service is not available on this device");
        }

        try {
            Geocoder geocoder = new Geocoder(context, Locale.getDefault());
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 5);

            WritableMap result = Arguments.createMap();
            WritableArray addressArray = Arguments.createArray();
            boolean hasAddressLines = false;
            boolean addressLineAdded = false;
            List<String> collectedLines = new ArrayList<>();
            String placeName = "Unnamed Location";

            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);

                int maxIndex = address.getMaxAddressLineIndex();
                for (int i = 0; i <= maxIndex; i++) {
                    String line = address.getAddressLine(i);
                    if (line != null) {
                        String trimmed = line.trim();
                        if (!trimmed.isEmpty()) {
                            collectedLines.add(trimmed);
                        }
                    }
                }

                String[] candidates = new String[] {
                        sanitizePlaceName(address.getFeatureName()),
                        sanitizePlaceName(address.getSubThoroughfare()),
                        sanitizePlaceName(address.getThoroughfare()),
                        sanitizePlaceName(address.getSubLocality()),
                        sanitizePlaceName(address.getLocality()),
                        sanitizePlaceName(address.getAdminArea())
                };

                for (String candidate : candidates) {
                    if (candidate != null && !candidate.isEmpty()) {
                        placeName = candidate;
                        break;
                    }
                }
            }

            String placePattern = placeName != null ? "(?i)^" + Pattern.quote(placeName) + "\\s*,?\\s*" : null;

            for (String line : collectedLines) {
                if (placeName.equalsIgnoreCase(line)) {
                    continue;
                }

                String cleanLine = line;
                if (placePattern != null) {
                    cleanLine = cleanLine.replaceFirst(placePattern, "");
                }

                cleanLine = cleanLine.trim();
                if (cleanLine.isEmpty() || placeName.equalsIgnoreCase(cleanLine)) {
                    continue;
                }

                addressLineAdded = true;
                addressArray.pushString(cleanLine);
            }

            hasAddressLines = addressLineAdded;

            if (hasAddressLines) {
                result.putArray("address", addressArray);
            } else {
                result.putNull("address");
            }

            result.putString("placeName", placeName);
            return result;
        } catch (IOException ioException) {
            throw new RuntimeException("GEOCODER_IO", ioException);
        } catch (IllegalArgumentException illegalArgumentException) {
            throw new RuntimeException("INVALID_COORDINATES", illegalArgumentException);
        } catch (Exception exception) {
            throw new RuntimeException("GEOCODER_ERROR", exception);
        }
    }

    private String sanitizePlaceName(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
