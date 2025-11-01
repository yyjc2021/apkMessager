package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class G5I {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public LithoView A04;
    public C40852JVe A05;
    public MigColorScheme A06;
    public Integer A07;

    public static void A00(FbUserSession fbUserSession, G5I g5i) {
        int i;
        C93954aZ c93954aZA09;
        LithoView lithoView = g5i.A04;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
        c93934aXA0X.A2T(g5i.A06);
        Integer num = g5i.A07;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            i = 2132023465;
        } else {
            i = 2132021929;
            if (num == C0RG.A01) {
                i = 2132021136;
            }
        }
        c93934aXA0X.A2S(i);
        Integer num3 = g5i.A07;
        c93934aXA0X.A2U(num3 == num2 ? EnumC34121dP.A04 : EnumC34121dP.A03);
        c93934aXA0X.A2V(new KEF(g5i, 2));
        if (num3 == num2) {
            int i2 = AbstractC93944aY.A00;
            DBA dba = new DBA("");
            dba.A0C(lithoView.getContext().getString(2132021147));
            dba.A0B(g5i.A06);
            dba.A0A(new GwI(g5i, fbUserSession, 4));
            c93954aZA09 = dba.A09();
        } else {
            c93954aZA09 = null;
        }
        c93934aXA0X.A2W(c93954aZA09);
        c93934aXA0X.A2a(false);
        AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
    }
}
