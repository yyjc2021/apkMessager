package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;

/* loaded from: classes7.dex */
public final class EDb implements HOG {
    public final /* synthetic */ FriendsTabFragment A00;

    public EDb(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HOG
    public void CZ9(int i) {
        FriendsTabFragment friendsTabFragment = this.A00;
        FriendsTabFragment.A07(friendsTabFragment, i);
        friendsTabFragment.A0L = (FriendsSubTabTag) friendsTabFragment.A0X.get(i);
    }
}
