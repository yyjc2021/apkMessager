package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdQ */
/* loaded from: classes6.dex */
public final class C24291BdQ extends C1H4 {
    public C89744Gn A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        long jA0F = AbstractC165627oS.A0F();
        long jA0G = AbstractC165627oS.A0G();
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A07, 0, jA0F);
        Integer num = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0U(c29xA0Q, AbstractC165607oQ.A0s(num, 0, jA0G), 0, jA06), C0RG.A0H, 0, jA0F);
        MigColorScheme migColorScheme = this.A01;
        int iAk6 = migColorScheme.Ak6();
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c479229a, 25.0d));
        gradientDrawableA09.setColor(iAk6);
        C29X c29xA0K = AbstractC22361AkM.A0K(C61692qy.A01(c29xA00, C0RG.A00, gradientDrawableA09, 2), 0);
        boolean z = this.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0d(c29xA0K, c479229a, z ? 2132027260 : 2132027258, 0), num, new C22439Ald(this, 49), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A7q, c45761zkA0K);
        c2ggA05.A2P(migColorScheme.B7S());
        AbstractC22356AkH.A1C(c2ggA05);
        c2ggA05.A0t(4.0f);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, z ? 2132027257 : 2132027259);
        c2heA05.A2d();
        c2heA05.A2U();
        c2heA05.A2g(1);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA01);
    }
}
