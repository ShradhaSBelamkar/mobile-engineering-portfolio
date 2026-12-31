import { create } from 'zustand';

type SessionState = {
  userId: string | null;
  unreadCount: number;
  signIn: (userId: string) => void;
  setUnreadCount: (count: number) => void;
  signOut: () => void;
};

export const useSessionStore = create<SessionState>((set) => ({
  userId: null,
  unreadCount: 0,
  signIn: (userId) => set({ userId }),
  setUnreadCount: (unreadCount) => set({ unreadCount: Math.max(0, unreadCount) }),
  signOut: () => set({ userId: null, unreadCount: 0 }),
}));
