package p000X;

import android.content.Context;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class G5f {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public LithoView A04;
    public C35518Gth A05;
    public InterfaceC36401HRb A06;
    public String A07;
    public String A08;
    public boolean A09;

    public static final void A00(G5f g5f) {
        LithoView lithoView = g5f.A04;
        String str = "view";
        if (lithoView != null) {
            C24750yX.A0C(lithoView.A0A);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(g5f.A02);
            String str2 = g5f.A08;
            String str3 = g5f.A07;
            EnumC34121dP enumC34121dP = EnumC34121dP.A02;
            InterfaceC36401HRb interfaceC36401HRb = g5f.A06;
            if (interfaceC36401HRb != null) {
                boolean z = g5f.A09;
                C29Y c29y = C29X.A02;
                lithoView.A10(new C25126Bqt(AbstractC165637oT.A0T(null, C0RG.A01, true), migColorSchemeA0o, EnumC93924aW.A02, enumC34121dP, interfaceC36401HRb, null, str2, str3, 0, true, z, false, false));
                return;
            }
            str = "migOnUpListener";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
