package com.rngeocodeandroid

import com.facebook.react.bridge.ReactApplicationContext

class RnGeocodeAndroidModule(reactContext: ReactApplicationContext) :
  NativeRnGeocodeAndroidSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeRnGeocodeAndroidSpec.NAME
  }
}
