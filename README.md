# rn-geocode-android

reverse geocode for android

## Installation


```sh
npm install rn-geocode-android
```


## Usage


```js
import { reverseGeocode } from 'rn-geocode-android';

// ...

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
```


## Contributing

- [Development workflow](CONTRIBUTING.md#development-workflow)
- [Sending a pull request](CONTRIBUTING.md#sending-a-pull-request)
- [Code of conduct](CODE_OF_CONDUCT.md)

## License

MIT

---

Made with [create-react-native-library](https://github.com/callstack/react-native-builder-bob)
