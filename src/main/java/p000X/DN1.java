package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.hscrollitemviewbinder.FriendRequestHScrollItemViewBinderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes6.dex */
public final class DN1 implements InterfaceC30144EAe {
    public final /* synthetic */ FriendRequestHScrollItemViewBinderImplementation A00;

    public DN1(FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation) {
        this.A00 = friendRequestHScrollItemViewBinderImplementation;
    }

    @Override // p000X.InterfaceC30144EAe
    public void Bzq(C122265pH c122265pH, MigColorScheme migColorScheme) {
        C24750yX.A0G(c122265pH, 0);
        FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation = this.A00;
        C477828k c477828k = friendRequestHScrollItemViewBinderImplementation.A0A;
        c477828k.A06(c122265pH);
        Context context = friendRequestHScrollItemViewBinderImplementation.A00;
        String str = c122265pH.A06;
        C477828k.A01(context, c477828k, str, "MESSENGER_INBOX_ALL_COUNT", null);
        friendRequestHScrollItemViewBinderImplementation.A05.A01(EnumC81693qi.A0d, C18O.A0c(str));
        AbstractC22364AkP.A0z(friendRequestHScrollItemViewBinderImplementation.A04);
    }

    @Override // p000X.InterfaceC30144EAe
    public void CAO(C122265pH c122265pH) {
        C24750yX.A0G(c122265pH, 0);
        FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation = this.A00;
        friendRequestHScrollItemViewBinderImplementation.A06.A02(EnumC131656Hr.A0C, friendRequestHScrollItemViewBinderImplementation.A02, c122265pH.A06);
        AbstractC22364AkP.A0z(friendRequestHScrollItemViewBinderImplementation.A04);
    }

    @Override // p000X.InterfaceC30144EAe
    public void CEx(C122265pH c122265pH) {
        C24750yX.A0G(c122265pH, 0);
        FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation = this.A00;
        C27809D5j c27809D5j = friendRequestHScrollItemViewBinderImplementation.A06;
        FbUserSession fbUserSession = friendRequestHScrollItemViewBinderImplementation.A02;
        String str = c122265pH.A06;
        c27809D5j.A04(fbUserSession, friendRequestHScrollItemViewBinderImplementation.A0C, str);
        friendRequestHScrollItemViewBinderImplementation.A05.A01(EnumC81693qi.A1D, C18O.A0c(str));
    }

    @Override // p000X.InterfaceC30144EAe
    public void CQ1(View view, C122265pH c122265pH, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c122265pH, migColorScheme);
        Integer num = C0RG.A01;
        String str = c122265pH.A06;
        String str2 = c122265pH.A03;
        String str3 = c122265pH.A04;
        boolean z = c122265pH.A09;
        int i = c122265pH.A00;
        String str4 = c122265pH.A05;
        List list = c122265pH.A07;
        List list2 = c122265pH.A08;
        long j = c122265pH.A01;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, zA0Q ? 1 : 0);
        AbstractC22361AkM.A0z(5, num, list, list2);
        C122265pH c122265pH2 = new C122265pH(num, str, str2, str3, str4, list, list2, i, j, z);
        FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation = this.A00;
        C477828k c477828k = friendRequestHScrollItemViewBinderImplementation.A0A;
        c477828k.A07(c122265pH, c122265pH2);
        C477828k.A00(friendRequestHScrollItemViewBinderImplementation.A00, c477828k, str, "MESSENGER_INBOX_ALL_COUNT", null, null);
        friendRequestHScrollItemViewBinderImplementation.A05.A01(EnumC81693qi.A0V, C18O.A0c(str));
        AbstractC22364AkP.A0z(friendRequestHScrollItemViewBinderImplementation.A04);
    }

    @Override // p000X.InterfaceC30144EAe
    public /* synthetic */ void CdI(C122265pH c122265pH) {
    }
}
