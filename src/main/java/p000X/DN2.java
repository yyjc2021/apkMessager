package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.vlistitemviewbinder.FriendRequestVListItemViewBinderImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes6.dex */
public final class DN2 implements InterfaceC30144EAe {
    public final /* synthetic */ FriendRequestVListItemViewBinderImplementation A00;

    public DN2(FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation) {
        this.A00 = friendRequestVListItemViewBinderImplementation;
    }

    @Override // p000X.InterfaceC30144EAe
    public void Bzq(C122265pH c122265pH, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c122265pH, migColorScheme);
        Integer num = C0RG.A0C;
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
        FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = this.A00;
        C477828k c477828k = friendRequestVListItemViewBinderImplementation.A09;
        c477828k.A07(c122265pH, c122265pH2);
        C477828k.A01(friendRequestVListItemViewBinderImplementation.A00, c477828k, str, "MESSENGER_INBOX", null);
        AbstractC22364AkP.A0z(friendRequestVListItemViewBinderImplementation.A03);
        friendRequestVListItemViewBinderImplementation.A04.A01(EnumC81693qi.A0d, C18O.A0c(str));
    }

    @Override // p000X.InterfaceC30144EAe
    public void CAO(C122265pH c122265pH) {
        C24750yX.A0G(c122265pH, 0);
        FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = this.A00;
        friendRequestVListItemViewBinderImplementation.A05.A02(EnumC131656Hr.A0C, friendRequestVListItemViewBinderImplementation.A02, c122265pH.A06);
        AbstractC22364AkP.A0z(friendRequestVListItemViewBinderImplementation.A03);
    }

    @Override // p000X.InterfaceC30144EAe
    public void CEx(C122265pH c122265pH) {
        C24750yX.A0G(c122265pH, 0);
        FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = this.A00;
        C27809D5j c27809D5j = friendRequestVListItemViewBinderImplementation.A05;
        FbUserSession fbUserSession = friendRequestVListItemViewBinderImplementation.A02;
        String str = c122265pH.A06;
        c27809D5j.A04(fbUserSession, friendRequestVListItemViewBinderImplementation.A0B, str);
        friendRequestVListItemViewBinderImplementation.A04.A01(EnumC81693qi.A1D, C18O.A0c(str));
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
        FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = this.A00;
        C477828k c477828k = friendRequestVListItemViewBinderImplementation.A09;
        c477828k.A07(c122265pH, c122265pH2);
        C477828k.A00(friendRequestVListItemViewBinderImplementation.A00, c477828k, str, "MESSENGER_INBOX", null, null);
        AbstractC22364AkP.A0z(friendRequestVListItemViewBinderImplementation.A03);
        friendRequestVListItemViewBinderImplementation.A04.A01(EnumC81693qi.A0V, C18O.A0c(str));
    }

    @Override // p000X.InterfaceC30144EAe
    public void CdI(C122265pH c122265pH) {
        C24750yX.A0G(c122265pH, 0);
        CHG chg = MigBottomSheetDialogFragment.A00;
        String str = c122265pH.A06;
        String str2 = c122265pH.A03;
        C0X0 c0x0 = this.A00.A01;
        C24750yX.A0G(str, 0);
        C18P.A1I(str2, c0x0);
        FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = new FriendRequestReportBlockBottomSheetFragment();
        friendRequestReportBlockBottomSheetFragment.A00 = c0x0;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(CriticalAppData.USER_ID, str);
        bundleA0G.putString("DISPLAY_NAME", str2);
        friendRequestReportBlockBottomSheetFragment.setArguments(bundleA0G);
        friendRequestReportBlockBottomSheetFragment.A0x(c0x0, "FriendRequestReportBlockBottomSheetFragment");
    }
}
