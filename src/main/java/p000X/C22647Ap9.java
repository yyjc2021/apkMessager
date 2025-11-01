package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* renamed from: X.Ap9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22647Ap9 extends AbstractC30342EIz {
    public final /* synthetic */ FriendsTabFragment A00;

    public C22647Ap9(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.AbstractC30342EIz
    public void A00() {
        FriendsTabFragment friendsTabFragment = this.A00;
        friendsTabFragment.A0f.get();
        friendsTabFragment.getContext();
        GF6.A00(friendsTabFragment.getChildFragmentManager(), true);
    }

    @Override // p000X.AbstractC30342EIz
    public void A01() {
        FriendsTabFragment.A04(this.A00);
    }

    @Override // p000X.AbstractC30342EIz
    public void A02() {
        FriendsTabFragment friendsTabFragment = this.A00;
        friendsTabFragment.A0a = false;
        FriendsTabFragment.A05(friendsTabFragment);
        friendsTabFragment.A0a = false;
        if (friendsTabFragment.A0N != null) {
            AbstractC22363AkO.A1O(friendsTabFragment);
            friendsTabFragment.A0N.start();
        } else {
            GL5 gl5 = friendsTabFragment.A0P;
            if (gl5 != null) {
                gl5.A01();
            }
        }
        FriendsTabFragment.A03(friendsTabFragment);
        friendsTabFragment.A0H.A05(true);
    }

    @Override // p000X.AbstractC30342EIz
    public void A03(FbUserSession fbUserSession, UserKey userKey, String str, Map map) {
        FriendsTabFragment friendsTabFragment = this.A00;
        Context context = friendsTabFragment.getContext();
        EA8 ea8 = friendsTabFragment.mListener;
        if (ea8 != null) {
            if (context == null) {
                C51S c51s = (C51S) friendsTabFragment.A17.get();
                C24750yX.A0G(userKey, 0);
                ea8.CIR(C51S.A00(c51s, userKey), NavigationTrigger.A06(AbstractC93724aA.A00(84), str));
                return;
            }
            User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), userKey.f3830id);
            C32974FgS c32974FgS = (C32974FgS) friendsTabFragment.A0z.get();
            FbUserSession fbUserSession2 = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession2);
            SettableFuture settableFutureA01 = c32974FgS.A01(fbUserSession2, userA0i);
            C1E6.A0C(friendsTabFragment.A19, new C28532DcM(this, userKey, str, 1), settableFutureA01);
        }
    }
}
