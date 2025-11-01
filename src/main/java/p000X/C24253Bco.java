package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bco, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24253Bco extends C1H4 {
    public CXs A00;
    public MigColorScheme A01;
    public CharSequence A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC22360AkL.A0V(null, AbstractC76923hg.A01(c479229a, C22660ApM.A00(c2h4A0V, this, 49)));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Z = AbstractC22362AkN.A0Z(c29xA0V, AbstractC22353AkE.A0n(0, jA06), 0, AbstractC165627oS.A0G());
        CharSequence charSequence = this.A02;
        int iBCT = this.A01.BCT();
        long jA0A = AbstractC165637oT.A0A(13.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, charSequence, 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0Z, c2imA0Y);
        return C2H5.A0S(c41681s6A0N, c2h4A0V);
    }
}
