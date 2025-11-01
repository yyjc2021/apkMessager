package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class EDp {
    public final /* synthetic */ FriendsTabFragment A00;

    public EDp(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    public static void A00(EDp eDp, EJ2 ej2, ThreadKey threadKey, User user) throws NumberFormatException {
        FriendsTabFragment friendsTabFragment = eDp.A00;
        FriendsTabFragment.A08(friendsTabFragment, ej2, threadKey);
        C81393qD c81393qD = (C81393qD) friendsTabFragment.A0j.get();
        long j = Long.parseLong(user.A17);
        String str = ej2.A09;
        FbUserSession fbUserSession = friendsTabFragment.A03;
        C24750yX.A0G(fbUserSession, 2);
        if (ECJ.A1R(c81393qD)) {
            C81393qD.A02(fbUserSession, c81393qD, "tab", "an", str, 4, -1, 3, j);
        }
    }

    public void A01(EJ2 ej2, User user) throws NumberFormatException {
        FriendsTabFragment friendsTabFragment = this.A00;
        ((C30220EDr) friendsTabFragment.A07.get()).A04(friendsTabFragment.A03, ej2);
        ThreadKey threadKeyA0S = ECG.A0S((C51S) friendsTabFragment.A17.get(), user.A0n);
        friendsTabFragment.A0s.get();
        if (C31481Sx.A00()) {
            A00(this, ej2, threadKeyA0S, user);
            return;
        }
        SettableFuture settableFutureA04 = ((C112695Px) friendsTabFragment.A16.get()).A04(friendsTabFragment.A03, user, false);
        C1E6.A0C(friendsTabFragment.A12, new EGA(4, ej2, user, this), settableFutureA04);
    }

    public EDp() {
    }
}
