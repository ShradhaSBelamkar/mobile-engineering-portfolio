import { createSlice, type PayloadAction } from '@reduxjs/toolkit';

export type SessionState = {
  userId: string | null;
  unreadCount: number;
};

const initialState: SessionState = {
  userId: null,
  unreadCount: 0,
};

export const sessionSlice = createSlice({
  name: 'session',
  initialState,
  reducers: {
    signIn(state, action: PayloadAction<string>) {
      state.userId = action.payload;
    },
    setUnreadCount(state, action: PayloadAction<number>) {
      state.unreadCount = Math.max(0, action.payload);
    },
    signOut(state) {
      state.userId = null;
      state.unreadCount = 0;
    },
  },
});

export const { signIn, setUnreadCount, signOut } = sessionSlice.actions;
export default sessionSlice.reducer;
