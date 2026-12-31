import { NativeModules } from 'react-native';

type DeviceInfoNativeModule = { getAppVersion(): Promise<string> };
const nativeModule = NativeModules.DeviceInfoModule as DeviceInfoNativeModule | undefined;

/** Typed facade so screens never depend on untyped NativeModules directly. */
export const deviceInfo = {
  async appVersion(): Promise<string> {
    if (!nativeModule) return 'unknown';
    return nativeModule.getAppVersion();
  },
};
