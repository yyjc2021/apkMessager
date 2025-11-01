package p000X;

import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IMH extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public C29X A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1GB c1gb = this.A01;
        DisplayMetrics displayMetricsA0D = AbstractC22356AkH.A0D();
        C24750yX.A0C(displayMetricsA0D);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        String strA0Y = AnonymousClass001.A0Y(c1gb);
        C24750yX.A0C(strA0Y);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv, strA0Y);
        float f = displayMetricsA0D.heightPixels;
        c51932RwA0L.A01(f);
        c51932RwA0L.A02(f);
        AbstractC22352AkD.A1L(c51932RwA0L);
        AbstractC22358AkJ.A1J(c51932RwA0L);
        C2S1.A00(c479229a, c51932RwA0L);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36317337216954717L);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(2698774113730146L));
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C1GB c1gbA2N = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03) {
            if (zA1X) {
                C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c2h4A0V.A00);
                c2goA0e.A2C(strA0Y);
                c2goA0e.A1n(enumC51922Rv);
                c1gbA2N = c2goA0e.A2N();
            } else {
                c1gbA2N = c1gb;
            }
        }
        c2h4A0V.A00(c1gbA2N);
        return AbstractC22352AkD.A0V(C2H5.A0F(c41681s6, c2h4A0V, c29x), null, c03rArrA1b);
    }
}
