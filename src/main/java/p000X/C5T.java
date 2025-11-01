package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5T extends AD0 {
    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "ViewJoinRequests";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C25247Bt0 c25247Bt0 = new C25247Bt0(context, null);
        c25247Bt0.A02 = new Cn2(c25247Bt0);
        AbstractC272018e.A05(82457);
        String strA01 = C8J1.A01(c25247Bt0);
        Context context2 = c25247Bt0.getContext();
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(c25247Bt0, "ViewJoinRequestsDrawerView");
        C24750yX.A0J(context2, fbUserSessionA01);
        C5Y c5y = new C5Y(strA01);
        c5y.A00 = context2;
        c5y.A01 = fbUserSessionA01;
        c5y.A03 = C273318u.A01(context2, 68401);
        c5y.A02 = C273318u.A01(context2, 66204);
        c5y.A04 = new C9RB(c5y, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25247Bt0.A01 = c5y;
        c25247Bt0.A00 = C273318u.A01(context, 66204);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22359AkK.A19(c25247Bt0);
        return c25247Bt0;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BVB() {
        return true;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean D7q(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 13;
    }
}
