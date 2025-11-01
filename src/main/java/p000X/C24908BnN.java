package p000X;

import com.facebook.messaging.composer.platformmenu.row.PlatformMenuNavigateRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.BnN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24908BnN extends C1H4 {
    public final C136926bK A00;
    public final PlatformMenuNavigateRow A01;
    public final MigColorScheme A02;

    public C24908BnN(C136926bK c136926bK, PlatformMenuNavigateRow platformMenuNavigateRow, MigColorScheme migColorScheme) {
        C24750yX.A0G(platformMenuNavigateRow, 1);
        this.A01 = platformMenuNavigateRow;
        this.A02 = migColorScheme;
        this.A00 = c136926bK;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, AbstractC22357AkI.A07());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC22362AkN.A0I(null, 12.0d, zA1b ? 1 : 0), new C29969E3k(47, c2h4A0V, this));
        String string = AbstractC480329m.A00(c2h4A0V).getString(2132030582);
        if (string != null) {
            c29xA0P = AbstractC165637oT.A0U(c29xA0P, string, zA1b ? 1 : 0);
        }
        C29X c29xA01 = C61692qy.A01(c29xA0P, C0RG.A01, "android.widget.ImageView", zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
        c2ggA0K.A2S(C01892.msgr_ic_arrow_back);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22354AkF.A1D(c2ggA0K, migColorScheme);
        AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C29X c29xA0H = AbstractC22362AkN.A0H(null, 16.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V3.A00, migColorScheme, zA1b ? 1 : 0);
        c2heA0n.A2q(this.A01.A00);
        c2heA0n.A2U();
        c2heA0n.A2d();
        c2heA0n.A2g(1);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V3, c2h4A0V, c29xA0H, c2heA0n);
        return C2H5.A0f(c41681s6, c2h4A0V, c29xA00);
    }
}
