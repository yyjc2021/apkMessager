package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.Bc8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24211Bc8 extends C1H4 {
    public FbUserSession A00;
    public C27444CvD A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018852);
        CAX cax = new CAX(CO9.A0L, 1.4395604f, false);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
        C41681s6 c41681s62 = c2h4A0V.A00;
        SpannableString spannableStringA00 = D0T.A00(C41681s6.A00(c41681s62), new C22580Anz(this, C29688Dwh.A01(this, 47), 9), c2h4A0V, 2132018850, 2132018849);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), null, AbstractC480029j.A08(c2h4A0V, 2132032970), null), cax, null, null, strA08, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, spannableStringA00), BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132018851))), false, true), null, migColorScheme, false));
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22362AkN.A1T(this.A02, c93934aXA05, false);
        c93934aXA05.A2c(false);
        c93934aXA05.A2Z(false);
        c93934aXA05.A0R();
        C28261DSh.A01(c2h4A0V, c93934aXA05, this, 102);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
