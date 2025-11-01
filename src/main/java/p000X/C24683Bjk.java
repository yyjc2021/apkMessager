package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bjk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24683Bjk extends C1H4 {
    public FbUserSession A00;
    public EnumC25921CJt A01;
    public C25687C4h A02;
    public MigColorScheme A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C64X c64x = (C64X) C2J4.A00(c479229a, new C29674DwT(this, 22), AbstractC93744aC.A1a(this.A06));
        c64x.D3p(64.0f);
        C29Y c29y = C29X.A02;
        C1GB c1gbA2N = null;
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC165637oT.A0P(AbstractC165637oT.A0J(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0s(C0RG.A0H, 0, AbstractC22358AkJ.A08())), 90.0d, 0), C0RG.A00, 0), 0.0d, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            FbUserSession fbUserSession = this.A00;
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C24054BZb c24054BZbA05 = C25397Bvx.A05(c2h4A0V.A00);
            c24054BZbA05.A01.A02 = fbUserSession;
            c24054BZbA05.A02.set(1);
            c24054BZbA05.A2P(c45761zkA0O.A04(EnumC34131dQ.A6Z));
            c24054BZbA05.A01.A03 = this.A03;
            c24054BZbA05.A02.set(0);
            c24054BZbA05.A01.A05 = AbstractC480029j.A08(c2h4A0V, 2132022815);
            c24054BZbA05.A02.set(2);
            c24054BZbA05.A0w(16.0f);
            AbstractC165617oR.A1L(c24054BZbA05, C29965E3g.A00(this, 37));
            c1gbA2N = c24054BZbA05.A2N();
            C24750yX.A0C(c1gbA2N);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            EnumC34141dR enumC34141dR = EnumC34141dR.A3h;
            C2JK c2jk = C2JK.SIZE_36;
            MigColorScheme migColorScheme = this.A03;
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132022816);
            boolean z = this.A05;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22660ApM.A00(c2h4A0V2, this, 9));
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC22354AkF.A0o(0, jA06), 0, AbstractC22357AkI.A05());
            EnumC79033lr enumC79033lr = EnumC79033lr.A02;
            EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
            c2h4A0V2.A00(new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, c29xA0M, null, null, enumC45781zm, enumC79033lr, null, migColorScheme, strA08, z));
            c1gbA2N = AbstractC22355AkG.A0K(new C79043ls(EnumC34141dR.A2y, c2jk, AbstractC165607oQ.A0b(C22660ApM.A00(c2h4A0V2, this, 10)), null, null, null, null, enumC45781zm, enumC79033lr, null, migColorScheme, AbstractC480029j.A08(c2h4A0V2, 2132022814), this.A04), c41681s62, c2h4A0V2);
        }
        c2h4A0V.A00(c1gbA2N);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V, 2132034606);
        c2heA0p.A2d();
        c2heA0p.A2n(C29V.A04);
        c2heA0p.A2p(this.A03);
        AbstractC165617oR.A1S(c2heA0p, C29965E3g.A00(this, 38));
        c2heA0p.A1Q(c64x);
        c2heA0p.A2Q();
        c2heA0p.A2m(EnumC49722Gy.A03);
        c2heA0p.A0p(72.0f);
        c2heA0p.A0a(40.0f);
        c2heA0p.A0t(16.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA0I);
    }
}
