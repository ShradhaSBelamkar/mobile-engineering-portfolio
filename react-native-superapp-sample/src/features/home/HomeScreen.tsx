import React from 'react';
import { Button, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import type { RootStackParamList } from '../../App';
import { useSessionStore } from '../../store/sessionStore';

type Props = NativeStackScreenProps<RootStackParamList, 'Home'>;

export function HomeScreen({ navigation }: Props) {
  const unread = useSessionStore((s) => s.unreadCount);
  return (
    <View>
      <Text>SuperApp Home</Text>
      <Text>Unread messages: {unread}</Text>
      <Button title="Open chat" onPress={() => navigation.navigate('Chat', { conversationId: 'demo' })} />
    </View>
  );
}
