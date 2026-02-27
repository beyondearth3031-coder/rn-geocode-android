package com.rngeocodeandroid;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

public class RnGeocodeAndroidPackage extends BaseReactPackage {
    @Override
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        if (name.equals(RnGeocodeAndroidModule.NAME)) {
            return new RnGeocodeAndroidModule(reactContext);
        } else {
            return null;
        }
    }

    @Override
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return () -> {
            Map<String, ReactModuleInfo> moduleInfo = new HashMap<>();
            moduleInfo.put(
                RnGeocodeAndroidModule.NAME,
                new ReactModuleInfo(
                    RnGeocodeAndroidModule.NAME,
                    RnGeocodeAndroidModule.NAME,
                    false,
                    false,
                    false,
                    true
                )
            );
            return moduleInfo;
        };
    }
}
