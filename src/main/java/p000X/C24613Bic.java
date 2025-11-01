package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bic, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24613Bic extends C1H4 {
    public int A00;
    public int A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A04)), AbstractC22353AkE.A0l(zA1b ? 1 : 0, 9221401712017801216L | this.A01), zA1b ? 1 : 0, this.A00 | 9221401712017801216L);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        c93934aXA0X.A2Q();
        c93934aXA0X.A2T(this.A04);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A05, zA1b);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5e;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132025526);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132025525);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, BW5.A00(new BT7(DFH.A01(this, 31), null, AbstractC480029j.A08(c2h4A0V, 2132025524), null), CAZ.A00(COA.A0x, null), AbstractC480029j.A08(c2h4A0V, 2132025531), AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA08, strA082, null), new BSR(EnumC34131dQ.A3d, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132025530), AbstractC480029j.A08(c2h4A0V, 2132025529), null), new BSR(EnumC34131dQ.A6h, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132025528), AbstractC480029j.A08(c2h4A0V, 2132025527), null))), null, this.A04, zA1b), c41681s6, c2h4A0V, c29xA0K);
    }
}
