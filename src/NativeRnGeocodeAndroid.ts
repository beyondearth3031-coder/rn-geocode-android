import { TurboModuleRegistry, type TurboModule } from 'react-native';

export interface Spec extends TurboModule {
  reverseGeocode(
    latitude: number,
    longitude: number
  ): { address: string[] | null; placeName: string };
}

export default TurboModuleRegistry.getEnforcing<Spec>('RnGeocodeAndroid');
