package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatarprofile.p024ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GAP {
    public final /* synthetic */ EWZ A00;
    public final /* synthetic */ FTX A01;
    public final /* synthetic */ User A02;

    public GAP(EWZ ewz, FTX ftx, User user) {
        this.A00 = ewz;
        this.A01 = ftx;
        this.A02 = user;
    }

    public final void A00() {
        EWZ ewz = this.A00;
        C273418w.A0G(ewz.A05);
        FbUserSession fbUserSession = ewz.A03;
        boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72343376866912153L);
        FTX ftx = this.A01;
        Fragment fragment = ewz.A01;
        if (zA1X) {
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(fragment);
            User user = this.A02;
            C24750yX.A0G(user, 2);
            ((C27401CuO) AbstractC272018e.A05(66214)).A00(c0x0A0C, EnumC131656Hr.A0P, fbUserSession, null, user);
            return;
        }
        C0X0 c0x0A0C2 = AbstractC22355AkG.A0C(fragment);
        ChangeProfilePictureBottomMenuFragment changeProfilePictureBottomMenuFragment = new ChangeProfilePictureBottomMenuFragment();
        changeProfilePictureBottomMenuFragment.A01 = Gv5.A03(ftx, 112);
        changeProfilePictureBottomMenuFragment.A00 = Gv5.A03(ftx, 113);
        changeProfilePictureBottomMenuFragment.A0x(c0x0A0C2, AbstractC22351AkC.A00(132));
    }
}
