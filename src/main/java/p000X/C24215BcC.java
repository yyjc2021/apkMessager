package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24215BcC extends C1H4 {
    public FbUserSession A00;
    public C27444CvD A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22364AkP.A18(this.A02, c93934aXA05, false);
        C28261DSh.A01(c2h4A0V, c93934aXA05, this, 107);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029119);
        CAZ cazA00 = CAZ.A00(COA.A0V, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132029112);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, strA082);
        BSR bsrA002 = BSR.A00(EnumC34131dQ.A24, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132029113));
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6h;
        Context contextA00 = C41681s6.A00(c41681s62);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, StringTreeSet.OFFSET_BASE_ENCODING), null, AbstractC480029j.A08(c2h4A0V, 2132032970), null), cazA00, null, null, strA08, AbstractC22356AkH.A10(bsrA00, bsrA002, BSR.A00(enumC34131dQ2, c29v, c29t, D0T.A01(C18N.A0F(contextA00), new C22580Anz(this, C29671DwQ.A00(this, 1), 11), AbstractC480029j.A08(c2h4A0V, 2132029114), AbstractC480029j.A08(c2h4A0V, 2132029115), "[[setting_link]]"))), false, true), null, migColorScheme, false), c41681s6, c2h4A0V, c29xA00);
    }
}
