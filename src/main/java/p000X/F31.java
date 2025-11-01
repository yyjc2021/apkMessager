package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F31 extends AD0 {
    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "VCL_MEETUP";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C31985Ewp c31985Ewp = new C31985Ewp(context, null);
        c31985Ewp.A03 = C34963GiG.A00;
        c31985Ewp.A02 = C273518x.A00(82052);
        c31985Ewp.A00 = AbstractC175878It.A01(c31985Ewp, "VideoChatLinkMeetupView");
        c31985Ewp.A01 = C273318u.A00(65981);
        C273418w.A0G(c31985Ewp.A02);
        AbstractC272018e.A05(100582);
        FbUserSession fbUserSession = c31985Ewp.A00;
        if (fbUserSession == null) {
            C24750yX.A0O("userSession");
            throw C0RU.createAndThrow();
        }
        Context context2 = c31985Ewp.getContext();
        C24750yX.A0G(context2, 2);
        F3E f3e = new F3E("VideoChatLinkMeetupPresenter");
        f3e.A01 = fbUserSession;
        f3e.A00 = context2;
        f3e.A07 = new F35(f3e, 2);
        f3e.A05 = AbstractC29061Hl.A00(context2, fbUserSession, 66479);
        f3e.A02 = AbstractC29061Hl.A00(context2, fbUserSession, 68187);
        f3e.A03 = C273318u.A01(context2, 100205);
        f3e.A06 = C273518x.A00(16776);
        f3e.A04 = C273518x.A00(65555);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c31985Ewp.A04 = f3e;
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) c31985Ewp).A0A), c31985Ewp, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31985Ewp;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BVB() {
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 6;
    }
}
