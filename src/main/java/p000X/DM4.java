package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DM4 implements InterfaceC75793dd {
    public final /* synthetic */ FriendRequestReportBlockBottomSheetFragment A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public DM4(FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment, String str, String str2) {
        this.A02 = str;
        this.A01 = str2;
        this.A00 = friendRequestReportBlockBottomSheetFragment;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        User user2 = user;
        if (user == null) {
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(this.A02);
            c1cpA0g.A0v = this.A01;
            user2 = new User(c1cpA0g);
        }
        FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = this.A00;
        C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(friendRequestReportBlockBottomSheetFragment, 99573);
        CHG chg = MigBottomSheetDialogFragment.A00;
        FbUserSession fbUserSession = friendRequestReportBlockBottomSheetFragment.fbUserSession;
        FNA fna = FNA.A0J;
        EnumC32502FMu enumC32502FMu = EnumC32502FMu.A0J;
        C0X0 c0x0 = friendRequestReportBlockBottomSheetFragment.A00;
        if (c0x0 == null) {
            C24750yX.A0O("fragmentManager");
            throw C0RU.createAndThrow();
        }
        c34424GQq.A09(c0x0, fbUserSession, fna, enumC32502FMu, user2);
    }
}
