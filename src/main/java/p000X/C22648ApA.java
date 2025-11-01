package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;

/* renamed from: X.ApA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22648ApA {
    public final /* synthetic */ EEC A00;

    public C22648ApA(EEC eec) {
        this.A00 = eec;
    }

    public void A00() {
        C30209EDd c30209EDd;
        C22486AmQ c22486AmQ = this.A00.A04;
        if (c22486AmQ == null || (c30209EDd = c22486AmQ.A00.A03) == null) {
            return;
        }
        FriendsTabFragment friendsTabFragment = c30209EDd.A00;
        if (friendsTabFragment.A0N != null) {
            AbstractC22363AkO.A1O(friendsTabFragment);
            friendsTabFragment.A0N.start();
        } else {
            GL5 gl5 = friendsTabFragment.A0P;
            if (gl5 != null) {
                GL5.A00(gl5).A00.A00.CCY(true);
            }
        }
        friendsTabFragment.A0Z = AnonymousClass001.A0t();
    }
}
