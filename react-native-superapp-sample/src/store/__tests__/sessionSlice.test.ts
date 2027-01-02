import reducer, { setUnreadCount, signIn, signOut } from '../sessionSlice';

describe('sessionSlice', () => {
  it('tracks unread count and never goes negative', () => {
    let state = reducer(undefined, signIn('user-1'));
    state = reducer(state, setUnreadCount(3));
    expect(state.unreadCount).toBe(3);

    state = reducer(state, setUnreadCount(-1));
    expect(state.unreadCount).toBe(0);
  });

  it('clears the session on sign out', () => {
    let state = reducer(undefined, signIn('user-1'));
    state = reducer(state, setUnreadCount(2));
    state = reducer(state, signOut());

    expect(state).toEqual({ userId: null, unreadCount: 0 });
  });
});
