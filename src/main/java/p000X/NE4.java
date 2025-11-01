package p000X;

import android.content.Context;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class NE4 {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public LithoView A03;
    public C49616NrV A04;
    public MigColorScheme A05;
    public EnumC34121dP A06;
    public InterfaceC36401HRb A07;
    public AbstractC93944aY A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    private final C93914aV A00(C41681s6 c41681s6) {
        String str;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(true);
        InterfaceC36401HRb interfaceC36401HRb = this.A07;
        if (interfaceC36401HRb == null) {
            str = "migOnUpListener";
        } else {
            c93934aXA05.A2V(interfaceC36401HRb);
            c93934aXA05.A2U(this.A06);
            MigColorScheme migColorScheme = this.A05;
            if (migColorScheme != null) {
                c93934aXA05.A2T(migColorScheme);
                c93934aXA05.A2X(this.A0A);
                c93934aXA05.A01.A09 = this.A09;
                c93934aXA05.A2W(this.A08);
                c93934aXA05.A2a(this.A0B);
                c93934aXA05.A2E(true);
                return c93934aXA05.A2N();
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(NE4 ne4) {
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36321129673016653L);
        LithoView lithoView = ne4.A03;
        if (zA1X) {
            if (lithoView != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                lithoView.A11(ne4.A00(c41681s6));
                return;
            }
        } else if (lithoView != null) {
            C41681s6 c41681s62 = lithoView.A0A;
            C24750yX.A0C(c41681s62);
            lithoView.A10(ne4.A00(c41681s62));
            return;
        }
        C24750yX.A0O("view");
        throw C0RU.createAndThrow();
    }
}
