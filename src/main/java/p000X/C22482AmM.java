package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;

/* renamed from: X.AmM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22482AmM implements InterfaceC36281HMh {
    public final /* synthetic */ FriendsTabFragment A00;

    public C22482AmM(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.InterfaceC36281HMh
    public void COw() {
        FriendsTabFragment friendsTabFragment = this.A00;
        if (friendsTabFragment.mDetached) {
            return;
        }
        if (friendsTabFragment.A0N != null) {
            AbstractC22363AkO.A1O(friendsTabFragment);
            friendsTabFragment.A0N.start();
        } else {
            GL5 gl5 = friendsTabFragment.A0P;
            if (gl5 != null) {
                gl5.A01();
            }
        }
    }
}
