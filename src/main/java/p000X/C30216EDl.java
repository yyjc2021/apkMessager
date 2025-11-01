package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;

/* renamed from: X.EDl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30216EDl implements InterfaceC12370Yv {
    public final /* synthetic */ FriendsTabFragment A00;

    public C30216EDl(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        FriendsTabFragment friendsTabFragment = this.A00;
        FriendsSubTabTag friendsSubTabTag = (FriendsSubTabTag) friendsTabFragment.A0X.get(i);
        friendsTabFragment.A0L = friendsSubTabTag;
        FriendsSubTabTag friendsSubTabTag2 = FriendsSubTabTag.A06;
        AnonymousClass643 anonymousClass643 = (AnonymousClass643) friendsTabFragment.A0C.get();
        if (friendsSubTabTag == friendsSubTabTag2) {
            anonymousClass643.A05(friendsTabFragment.A1Q(), friendsTabFragment.A0Y == C0RG.A01 ? "stories_tab" : "friends_tab", ((C22489AmT) friendsTabFragment.A0x.get()).A02(friendsTabFragment.requireContext(), FriendsTabFragment.A01(friendsTabFragment)));
        } else {
            anonymousClass643.A03();
        }
        FriendsTabFragment.A06(friendsTabFragment);
        InterfaceC36282HMi interfaceC36282HMi = friendsTabFragment.A0M;
        if (interfaceC36282HMi != null) {
            interfaceC36282HMi.CS4();
        }
    }
}
