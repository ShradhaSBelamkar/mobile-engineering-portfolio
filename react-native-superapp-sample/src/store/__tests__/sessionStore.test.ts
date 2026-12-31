import { useSessionStore } from '../sessionStore';

describe('sessionStore', () => {
  beforeEach(() => useSessionStore.getState().signOut());

  it('tracks unread count and never goes negative', () => {
    useSessionStore.getState().setUnreadCount(3);
    expect(useSessionStore.getState().unreadCount).toBe(3);
    useSessionStore.getState().setUnreadCount(-1);
    expect(useSessionStore.getState().unreadCount).toBe(0);
  });
});
