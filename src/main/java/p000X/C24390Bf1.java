package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bf1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24390Bf1 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24936Bnp c24936Bnp;
        Object objA00 = C2J4.A00(c479229a, C29349DrC.A00, AbstractC22352AkD.A1b(c479229a));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0T(AbstractC165637oT.A0J(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0)), 90.0d, 0), num, objA00), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA00 = C61682qx.A00(c29xA01, C0RG.A0j, 1, jA04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03) {
            c24936Bnp = new C24936Bnp(AbstractC22362AkN.A0O(null, 8.0d, 0), C29V.A0B, this.A01, Float.valueOf(16.0f));
        } else {
            c24936Bnp = null;
        }
        c2h4A0V.A00(c24936Bnp);
        String str = this.A02;
        int iBCT = this.A01.BCT();
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, str, 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
