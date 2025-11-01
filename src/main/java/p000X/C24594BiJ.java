package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BiJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24594BiJ extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C29829DzA c29829DzA = C29829DzA.A00;
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, c29829DzA, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        c93934aXA0X.A2T(this.A02);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A03, zA1b);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), num2, C29830DzB.A00, 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        CAa cAa = new CAa(null, null, null, this.A04);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A47;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132035683);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA10 = AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA08), BSR.A00(EnumC34131dQ.A4M, c29v, c29t, AbstractC480029j.A08(c2h4A0V2, 2132035685)), BSR.A00(EnumC34131dQ.A6q, c29v, c29t, AbstractC480029j.A08(c2h4A0V2, 2132035684)));
        BT7 bt7 = new BT7(DFG.A00(this, 72), null, AbstractC480029j.A08(c2h4A0V2, 2132035681), null);
        String str = this.A05;
        c22826AsKA05.A2R(AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(bt7, cAa, null, null, str == null ? AbstractC480029j.A08(c2h4A0V2, 2132035680) : AbstractC480029j.A09(c2h4A0V2, str, 2132035682), listA10, true, true), null, this.A02, zA1b), c41681s62, c2h4A0V2, c29xA012));
        c22826AsKA05.A2S(true);
        return AbstractC165607oQ.A0Y(c22826AsKA05.A2N(), c41681s6, c2h4A0V, c29xA01);
    }
}
