package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bgi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24495Bgi extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC34121dP enumC34121dP = this.A04 ? EnumC34121dP.A02 : EnumC34121dP.A03;
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme = this.A01;
        c93934aXA0h.A2T(migColorScheme);
        c93934aXA0h.A2a(zA1b);
        c93934aXA0h.A2U(enumC34121dP);
        AbstractC22353AkE.A1Q(migColorScheme, c93934aXA0h);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 88);
        MigColorScheme migColorScheme2 = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031706);
        CAZ cazA00 = CAZ.A00(COA.A0F, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5S;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031703);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132031702);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFG.A00(this, 107), null, AbstractC480029j.A08(c2h4A0V, 2132031699), null), null, cazA00, strA08, null, null, null, null, AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A28, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132031705), AbstractC480029j.A08(c2h4A0V, 2132031704), null)), zA1b, true), migColorScheme2, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
