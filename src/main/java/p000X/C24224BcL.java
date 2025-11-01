package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24224BcL extends C1H4 {
    public C26870Cku A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25014Bp5 c25014Bp5;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        AbstractC22362AkN.A1T(this.A01, c93934aXA0h, zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 130);
        boolean z = this.A02;
        MigColorScheme migColorScheme = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023607);
        CAZ cazA00 = CAZ.A00(COA.A0u, null);
        if (z) {
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 152), null, AbstractC480029j.A08(c2h4A0V, 2132023632), null), cazA00, AbstractC480029j.A08(c2h4A0V, 2132023606), null, strA08, null, zA1b, true), null, migColorScheme, zA1b);
        } else {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A24;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132022279);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 153), null, AbstractC480029j.A08(c2h4A0V, 2132022278), null), cazA00, null, null, strA08, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A7h, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022280))), zA1b, true), null, migColorScheme, zA1b);
        }
        return AbstractC165607oQ.A0Y(c25014Bp5, c41681s6, c2h4A0V, c29xA00);
    }
}
