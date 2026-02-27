import RnGeocodeAndroid from './NativeRnGeocodeAndroid';

export function reverseGeocode(
  latitude: number,
  longitude: number
): { address: string[] | null; placeName: string } {
  return RnGeocodeAndroid.reverseGeocode(latitude, longitude);
}
