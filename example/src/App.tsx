import { Text, View, StyleSheet } from 'react-native';
import { reverseGeocode } from 'rn-geocode-android';

const geocodeResult = reverseGeocode(11.052023, 77.036354);

export default function App() {
  return (
    <View style={styles.container}>
      <Text>Place Name: {geocodeResult.placeName}</Text>
      <Text>
        Address:{' '}
        {geocodeResult.address ? geocodeResult.address.join(', ') : 'N/A'}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});
