package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bmw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24881Bmw extends C1H4 {
    public MigColorScheme A00;
    public static final long A02 = AbstractC165627oS.A0E();
    public static final long A01 = Double.doubleToRawLongBits(130.0d);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, A02);
        MigColorScheme migColorScheme = this.A00;
        int iBCk = migColorScheme.BCk();
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, zA1b);
        AbstractC22361AkM.A1L(c479229a, c6g4A0O, iBCk, jA04);
        AbstractC165647oU.A15(c479229a, c6g4A0O, jA04, zA1b);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, A01);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132035592);
        int iB7S = migColorScheme.B7S();
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA08, zA1b ? 1 : 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return AbstractC22359AkK.A0Q(C2H5.A0Z(c41681s6, c2h4A0V, c29xA002), c29xA00, c6g4A0O);
    }
}
