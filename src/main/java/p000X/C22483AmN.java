package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.AmN */
/* loaded from: classes6.dex */
public final class C22483AmN implements EAG {
    public final /* synthetic */ FriendsTabFragment A00;

    public C22483AmN(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.EAG
    public void CNB(long j, String str, int i, Boolean bool) {
        FriendsTabFragment friendsTabFragment = this.A00;
        if (friendsTabFragment.mListener != null) {
            ThreadKey threadKeyA07 = ThreadKey.A07(j);
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("friends_tab_recommended_public_channels_trigger");
            C118315hS c118315hS = (C118315hS) C272118f.A01(68126);
            FbUserSession fbUserSession = friendsTabFragment.A03;
            Long lValueOf = Long.valueOf(j);
            c118315hS.A0D(fbUserSession, EnumC28201Db.A0O, EnumC28021Bz.A0j, lValueOf);
            friendsTabFragment.mListener.CIS(threadKeyA07, navigationTriggerA03, bool, str);
        }
    }

    @Override // p000X.EAG
    public void CNC(long j, String str, int i, Boolean bool) {
        ((SJ0) this.A00.A09.get()).A01(new DT5(bool, this, str, 3, j), null, Pj8.A0n.toString(), j);
    }

    @Override // p000X.EAG
    public void CSd() {
        C23374B5v.A04(this.A00.A04, EnumC28021Bz.A1u);
    }
}
