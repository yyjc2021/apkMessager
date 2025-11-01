package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DQC implements InterfaceC36302HNd {
    public final /* synthetic */ FvG A00;

    public DQC(FvG fvG) {
        this.A00 = fvG;
    }

    @Override // p000X.InterfaceC36302HNd
    public void DKz(User user) {
        EVh eVh = this.A00.A00;
        EVh.A02(eVh);
        C273418w.A0G(eVh.A0A);
        Context contextRequireContext = eVh.requireContext();
        FbUserSession fbUserSessionA05 = C273418w.A05(eVh.A08);
        C24750yX.A0G(fbUserSessionA05, 3);
        C273318u.A01(contextRequireContext, 83291);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextRequireContext, 147797);
        C27801Bb c27801Bb = new C27801Bb(contextRequireContext, 83309);
        DNX dnx = new DNX(eVh);
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(eVh);
        C2w4 c2w4 = C2w4.NONE;
        c271918dA0J.get();
        N15 n15 = new N15(contextRequireContext, fbUserSessionA05, user, 0);
        if (C273418w.A0B(((C27755D2q) AbstractC272018e.A07(contextRequireContext, 83283)).A00).Ac7(C27755D2q.A01, true)) {
            HideContactNuxFragment hideContactNuxFragmentA00 = AbstractC26413Cd4.A00(c2w4, user, "privacy_setting", -1);
            hideContactNuxFragmentA00.A04 = n15;
            hideContactNuxFragmentA00.A03 = dnx;
            hideContactNuxFragmentA00.A0x(c0x0A0C, "hide_contact_confirmation_nux_fragment");
            return;
        }
        n15.A00();
        C27486Cvv c27486Cvv = (C27486Cvv) c27801Bb.get();
        String str = user.A17;
        C24750yX.A0C(str);
        c27486Cvv.A01(c2w4, str, "privacy_setting", "confirmed", -1);
        dnx.C8P();
    }
}
