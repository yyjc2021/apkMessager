package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BhJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24532BhJ extends C1H4 {
    public Bitmap A00;
    public FbUserSession A01;
    public InterfaceC60151UAv A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0E;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!this.A04) {
            Bitmap bitmap = this.A00;
            if (bitmap != null) {
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
                c53eA0L.A2S(new C5M1(bitmap));
                c53eA0L.A2Q(this.A02);
                AbstractC22354AkF.A1F(c53eA0L, "QrCodeBitmapImageComponent");
                c53eA0L.A1E(C01882._name_removed__res_0x7f190071);
                c53eA0L.A1A(C01882._name_removed__res_0x7f190071);
                c53eA0L.A1z(AnonymousClass277.VERTICAL, 2132344901);
                c53eA0L.A1o(c28u);
                c1gbA0E = AbstractC165617oR.A0E(c53eA0L);
            }
            return C2H5.A0U(c41681s6, c2h4A0V);
        }
        MigColorScheme migColorScheme = this.A03;
        C29Y c29y = C29X.A02;
        c1gbA0E = new C24981BoY(C61682qx.A00(AbstractC165637oT.A0S(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A0j, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190071)), c2h4A0V, C01882._name_removed__res_0x7f190071, 0), C0RG.A00, c28u), C0RG.A0H, 0, AbstractC480029j.A05(c2h4A0V, 2132344901)), EnumC45781zm.A02, migColorScheme, enumC49622Gn, null);
        c2h4A0V.A00(c1gbA0E);
        return C2H5.A0U(c41681s6, c2h4A0V);
    }
}
