package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24599BiO extends C1H4 {
    public FbUserSession A00;
    public E9P A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BSR[] bsrArr;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme = this.A02;
        c93934aXA0h.A2T(migColorScheme);
        c93934aXA0h.A2a(zA1b);
        c93934aXA0h.A2U(this.A05 ? EnumC34121dP.A03 : EnumC34121dP.A06);
        AbstractC22353AkE.A1Q(migColorScheme, c93934aXA0h);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 114);
        MigColorScheme migColorScheme2 = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029404);
        CAZ cazA00 = CAZ.A00(COA.A0F, null);
        if (this.A04) {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A59;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132029400);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            bsrArr = new BSR[]{BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132029401)), BSR.A00(EnumC34131dQ.A28, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132029402))};
        } else {
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2x;
            String strA083 = AbstractC480029j.A08(c2h4A0V, 2132029398);
            C29V c29v2 = C29V.A09;
            C29T c29t2 = C29T.A0D;
            bsrArr = new BSR[]{BSR.A00(enumC34131dQ2, c29v2, c29t2, strA083), BSR.A00(EnumC34131dQ.A4n, c29v2, c29t2, AbstractC480029j.A08(c2h4A0V, 2132029399))};
        }
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFG.A00(this, 134), null, AbstractC480029j.A08(c2h4A0V, 2132029403), null), null, cazA00, strA08, null, null, null, null, AbstractC16250gj.A1H(bsrArr), zA1b, true), migColorScheme2, this.A03), c41681s6, c2h4A0V, c29xA00);
    }
}
