package p000X;

import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24604BiT extends C1H4 {
    public ClickableSpan A00;
    public FbUserSession A01;
    public C26875Ckz A02;
    public MigColorScheme A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A03(c93934aXA0X, this, 137);
        c93934aXA0X.A2U(this.A05 ? EnumC34121dP.A02 : EnumC34121dP.A06);
        AbstractC22361AkM.A1G(c2h4A0V, migColorScheme, c93934aXA0X);
        MigColorScheme migColorScheme2 = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031756);
        CAZ cazA00 = CAZ.A00(COA.A0W, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1T;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031753);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132031751);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 163), null, AbstractC480029j.A08(c2h4A0V, this.A04 ? 2132031749 : 2132031750), null), cazA00, null, null, strA08, AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A2k, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132031754), D0T.A01(AbstractC22358AkJ.A0E(c41681s62), this.A00, AbstractC480029j.A08(c2h4A0V, 2132031752), AbstractC480029j.A08(c2h4A0V, 2132031755), "[[learn-more-backups]]"), null)), true, true), null, migColorScheme2, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
