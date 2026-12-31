import React, { useEffect } from 'react';
import { Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import type { RootStackParamList } from '../../App';
import { deviceInfo } from '../../native/deviceInfo';

type Props = NativeStackScreenProps<RootStackParamList, 'Chat'>;

export function ChatScreen({ route }: Props) {
  useEffect(() => { void deviceInfo.appVersion(); }, []);
  return <View><Text>Conversation: {route.params.conversationId}</Text></View>;
}
