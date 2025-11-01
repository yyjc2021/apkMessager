package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Amn */
/* loaded from: classes6.dex */
public final class C22509Amn extends C1H4 {
    public final C89744Gn A00;
    public final FbUserSession A01;
    public final C29X A02;
    public final MigColorScheme A03;
    public final boolean A04;

    public C22509Amn(FbUserSession fbUserSession, C89744Gn c89744Gn, C29X c29x, MigColorScheme migColorScheme, boolean z) {
        AbstractC22360AkL.A1N(fbUserSession, migColorScheme);
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A00 = c89744Gn;
        this.A03 = migColorScheme;
        this.A02 = c29x;
    }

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
        boolean z = this.A04;
        MigColorScheme migColorScheme = this.A03;
        int iB7K = z ? migColorScheme.B7K() : migColorScheme.Ak6();
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c479229a, 25.0d));
        gradientDrawableA09.setColor(iB7K);
        C29X c29xA002 = C61692qy.A01(C61692qy.A01(c29xA00, C0RG.A00, gradientDrawableA09, 2), num, new C22405Al5(this, 3), 2).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC165617oR.A16(c2ggA05, z ? EnumC34131dQ.A4G : EnumC34131dQ.A4I, c45761zkA0K);
        c2ggA05.A2P(z ? migColorScheme.AwF() : migColorScheme.B7S());
        AbstractC22356AkH.A1C(c2ggA05);
        c2ggA05.A0t(4.0f);
        c2ggA05.A17(2132022995);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, z ? 2132023457 : 2132023456);
        c2heA05.A2d();
        c2heA05.A2n(z ? C29V.A07 : C29V.A09);
        c2heA05.A2g(1);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA002);
    }
}
