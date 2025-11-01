package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpa */
/* loaded from: classes6.dex */
public final class C25045Bpa extends C1H4 {
    public FbUserSession A00;
    public C26830CkF A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    private final BT7 A05(InterfaceC881248q interfaceC881248q) {
        if (this.A05) {
            return BT7.A00(DFG.A00(this, 99), AbstractC480029j.A08(interfaceC881248q, 2132023082), AbstractC93754aD.A0t(AbstractC480029j.A08(interfaceC881248q, 2132023087)), this, 100);
        }
        return new BT7(DFG.A00(this, 101), null, AbstractC480029j.A08(interfaceC881248q, 2132023082), null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BW5 bw5;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        MigColorScheme migColorScheme = this.A02;
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A03(c93934aXA0X, this, 86);
        c93934aXA0X.A2U(this.A04 ? EnumC34121dP.A02 : EnumC34121dP.A03);
        AbstractC22361AkM.A1G(c2h4A0V, migColorScheme, c93934aXA0X);
        MigColorScheme migColorScheme2 = this.A02;
        boolean z = this.A03;
        CAZ cazA00 = CAZ.A00(COA.A0K, null);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023089);
        if (z) {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A24;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023090);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            bw5 = new BW5(A05(c2h4A0V), cazA00, null, AbstractC480029j.A08(c2h4A0V, 2132023086), strA08, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A28, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132023091))), zA1b, true);
        } else {
            bw5 = new BW5(A05(c2h4A0V), cazA00, AbstractC480029j.A08(c2h4A0V, 2132023088), AbstractC480029j.A08(c2h4A0V, 2132023086), strA08, null, zA1b, true);
        }
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, bw5, null, migColorScheme2, this.A06), c41681s6, c2h4A0V, c29xA0d);
    }
}
