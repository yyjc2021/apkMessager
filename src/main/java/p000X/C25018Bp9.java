package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bp9 */
/* loaded from: classes6.dex */
public final class C25018Bp9 extends C1H4 {
    public final FbUserSession A00;
    public final S2B A01;
    public final MigColorScheme A02;
    public final EnumC34121dP A03;
    public final InterfaceC36401HRb A04;
    public final String A05;

    public C25018Bp9(FbUserSession fbUserSession, S2B s2b, MigColorScheme migColorScheme, EnumC34121dP enumC34121dP, InterfaceC36401HRb interfaceC36401HRb, String str) {
        AbstractC22360AkL.A1N(fbUserSession, interfaceC36401HRb);
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A02 = migColorScheme;
        this.A04 = interfaceC36401HRb;
        this.A03 = enumC34121dP;
        this.A01 = s2b;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C114015Wm c114015WmA0m;
        C24750yX.A0G(c479229a, 0);
        S2B s2b = this.A01;
        if (s2b != null) {
            MigColorScheme migColorScheme = this.A02;
            int iA02 = AbstractC93754aD.A0O().A02(EnumC34141dR.A1f);
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c479229a, 2132023493);
            c141436jZA0W.A00(migColorScheme);
            c141436jZA0W.A00 = iA02;
            c114015WmA0m = AbstractC22354AkF.A0m(s2b, c141436jZA0W);
        } else {
            c114015WmA0m = null;
        }
        C93934aX c93934aXA05 = C93914aV.A05(c479229a.A06);
        c93934aXA05.A2X(this.A05);
        c93934aXA05.A2T(this.A02);
        c93934aXA05.A2a(false);
        c93934aXA05.A2U(this.A03);
        c93934aXA05.A2V(this.A04);
        c93934aXA05.A2W(c114015WmA0m);
        return c93934aXA05.A2N();
    }
}
