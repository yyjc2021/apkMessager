package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bnf */
/* loaded from: classes6.dex */
public final class C24926Bnf extends C1H4 {
    public static final long A03 = AbstractC165627oS.A0E();
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C27035Cnl c27035Cnl = (C27035Cnl) AbstractC272018e.A05(82103);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7q;
        String strA08 = AbstractC480029j.A08(c479229a, 2132031347);
        C26T c26tA0F = null;
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, strA08);
        BSR bsrA002 = BSR.A00(EnumC34131dQ.A31, c29v, c29t, AbstractC480029j.A08(c479229a, 2132031344));
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4N;
        C41681s6 c41681s6 = c479229a.A06;
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
        AbstractC22354AkF.A1A(c0dkA0H, c479229a, 2132031343);
        List<BSR> listA1H = AbstractC16250gj.A1H(bsrA00, bsrA002, BSR.A00(enumC34131dQ2, c29v, c29t, AbstractC22362AkN.A07(c0dkA0H, AbstractC480029j.A08(c479229a, 2132031342))), BSR.A00(EnumC34131dQ.A51, c29v, c29t, AbstractC480029j.A08(c479229a, 2132031345)));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0P(null, num, 0), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = A03;
        Integer num2 = C0RG.A0G;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, num2, 0, j), num, C28u.CENTER, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        List list = this.A02;
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24750yX.A0G(list, 3);
        C24268Bd3 c24268Bd3 = new C24268Bd3();
        c24268Bd3.A00 = fbUserSession;
        c24268Bd3.A01 = migColorScheme;
        c24268Bd3.A02 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24268Bd3, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132031346);
        c2heA05.A2o(C29T.A06);
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        c2heA05.A2p(this.A01);
        c2heA05.A2Q();
        c2heA05.A2n(c29v);
        c2heA05.A0s(8.0f);
        c2heA05.A0r(24.0f);
        c2heA05.A0O();
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        if (!listA1H.isEmpty()) {
            C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
            long jA06 = AbstractC165617oR.A06();
            long jA05 = AbstractC22352AkD.A05(c27035Cnl.A00 ? 24 : 32);
            C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jA06);
            Integer num3 = C0RG.A0D;
            C29X c29xA0J = AbstractC22362AkN.A0J(C61682qx.A00(c29xA003, num3, 0, jA05), 8.0d, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            for (BSR bsr : listA1H) {
                C29X c29xA0O = AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, 0), num3, 20.0d, 0);
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                BYK bykA05 = C25389Bvp.A05(c2h4A0V4.A00);
                FbUserSession fbUserSession2 = this.A00;
                C25389Bvp c25389Bvp = bykA05.A01;
                c25389Bvp.A00 = fbUserSession2;
                BitSet bitSet = bykA05.A02;
                bitSet.set(iA04);
                c25389Bvp.A03 = this.A01;
                bitSet.set(0);
                c25389Bvp.A01 = bsr;
                bitSet.set(1);
                c25389Bvp.A02 = c27035Cnl;
                bitSet.set(3);
                AbstractC88894Cm.A05(bitSet, bykA05.A03, 4);
                bykA05.A0D();
                AbstractC165627oS.A1H(bykA05.A01, c41681s63, c2h4A0V4, c2h4A0V3, c29xA0O);
            }
            c26tA0F = C2H5.A0F(c41681s62, c2h4A0V3, c29xA0J);
        }
        return AbstractC165607oQ.A0Y(c26tA0F, c41681s6, c2h4A0V, c29xA00);
    }
}
