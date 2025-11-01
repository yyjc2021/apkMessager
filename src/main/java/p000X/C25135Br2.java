package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Br2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25135Br2 extends C1H4 {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public CZN A03;
    public D9J A04;
    public InterfaceC30140EAa A05;
    public MigColorScheme A06;
    public List A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C29V c29v, C29T c29t, String str) {
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22363AkO.A0J(C61672qw.A00(null, C0RG.A00, 100.0f, 0), EnumC45451zD.A03, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2p(this.A06);
        c2heA0p.A2q(str);
        c2heA0p.A2o(c29t);
        c2heA0p.A2n(c29v);
        AbstractC165617oR.A1G(c2heA0p, EnumC45451zD.A09);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0b(c41681s6AgU, c2h4A0V, c29xA0J);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0131  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        C1GB c120995n22;
        C1GB c1gbA2N;
        String str;
        String str2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A06;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C26T c26tA0F = null;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        long jA06 = AbstractC22356AkH.A06();
        Integer num3 = C0RG.A0C;
        C29X c29xA0Q = AbstractC165637oT.A0Q(C61682qx.A00(c29xA003, num3, zA1b ? 1 : 0, jA06), num, migColorScheme.BHB(), 2);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA0Q, num, c28u, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        BZZ bzzA05 = C25480BxI.A05(c2h4A0V2.A00);
        FbUserSession fbUserSession = this.A02;
        bzzA05.A2Q(fbUserSession);
        C25480BxI c25480BxI = bzzA05.A01;
        c25480BxI.A07 = migColorScheme;
        bzzA05.A0q(100.0f);
        c25480BxI.A0A = "";
        boolean z = this.A0A;
        bzzA05.A2T(AbstractC480029j.A08(c2h4A0V2, z ? 2132018195 : 2132018194));
        bzzA05.A2R(C29T.A0C);
        bzzA05.A2S(this.A05);
        bzzA05.A01.A01 = 268435459;
        bzzA05.A01.A00 = migColorScheme.B5o();
        bzzA05.A2P(c45761zkA0O.A00());
        C25480BxI c25480BxI2 = bzzA05.A01;
        c25480BxI2.A0E = true;
        c25480BxI2.A0C = "search_in_chat_edit_text_tag";
        bzzA05.A01.A0B = Integer.valueOf(migColorScheme.B7P());
        c2h4A0V.A00(C3EC.A00(AbstractC165617oR.A0J(bzzA05.A2N(), c41681s62, c2h4A0V2, c29xA01), c41681s62, 6));
        boolean z2 = this.A0B;
        if (z2 && z) {
            List<BRZ> list = this.A08;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (BRZ brz : list) {
                String str3 = brz.A00;
                if (str3 != null && (str = brz.A01) != null && (str2 = brz.A02) != null) {
                    CZN czn = this.A03;
                    C24750yX.A0G(czn, 3);
                    arrayListA0t.add(new C22795Arn(null, null, null, str3, str, "", "", "", new C29717DxA(czn, str2, str, 3), C29781DyO.A00, zA1b ? 1 : 0, zA1b ? 1 : 0));
                }
            }
            if (!arrayListA0t.isEmpty()) {
                C0CN c0cn = new C0CN();
                float fA00 = AbstractC26246CaH.A00(zA1b);
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                float fA02 = fA00 + AbstractC165607oQ.A02(enumC45451zD);
                List list2 = this.A07;
                float size = fA02 * list2.size();
                C29X c29xA004 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA004, AbstractC165607oQ.A0s(C0RG.A1G, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A06)), AbstractC165607oQ.A0s(C0RG.A02, zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), zA1b ? 1 : 0, C18O.A05(enumC45451zD2));
                long jA04 = AbstractC165617oR.A04();
                AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z3 = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
                String strA08 = AbstractC480029j.A08(anonymousClass655A0Y, 2132019404);
                C29V c29v = C29V.A0B;
                C29T c29t = C29T.A03;
                AnonymousClass655.A00(A05(anonymousClass655A0Y, c29v, c29t, strA08), anonymousClass655A0Y, null, zA1b);
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22363AkO.A0J(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), enumC45451zD, zA1b ? 1 : 0), C0RG.A0Y, C22403Al3.A02(this, arrayListA0t, 22));
                C41681s6 c41681s63 = anonymousClass655A0Y.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C1086858p c1086858p = new C1086858p(arrayListA0t);
                C18O.A1L(fbUserSession, 1, migColorScheme);
                Bt3 bt3 = new Bt3();
                bt3.A00 = fbUserSession;
                bt3.A01 = c1086858p;
                bt3.A02 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(bt3);
                AnonymousClass655.A00(C2H5.A0b(c41681s63, c2h4A0V3, c29xA0Y), anonymousClass655A0Y, null, zA1b);
                AnonymousClass655.A00(A05(anonymousClass655A0Y, c29v, c29t, AbstractC480029j.A08(anonymousClass655A0Y, 2132033727)), anonymousClass655A0Y, null, zA1b);
                C29X c29xA0O = AbstractC22361AkM.A0O(AbstractC165637oT.A0O(null, num3, size, zA1b ? 1 : 0), num2, 1);
                C23198Ayq c23198AyqA00 = Ca6.A00(anonymousClass655A0Y, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
                C4FK c4fk = C120885mr.A0S;
                AnonymousClass050 anonymousClass0502 = c41681s63.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z4 = anonymousClass0502.A0Y;
                AnonymousClass655 anonymousClass655A0Y2 = AbstractC22352AkD.A0Y(c41681s63);
                AnonymousClass655.A02(anonymousClass655A0Y2, list2, Dy0.A00, new C22608AoS(9, c0cn, this, fbUserSession));
                AnonymousClass655.A00(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0O, null, AnonymousClass657.A06(c41681s63, c77983jn2, AbstractC165617oR.A02(anonymousClass655A0Y, jA04), z4), anonymousClass655A0Y2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b), anonymousClass655A0Y, null, zA1b);
                c120995n2 = new C120995n2(null, null, null, null, null, c29xA0K, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z3), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
            }
        } else {
            c120995n2 = null;
        }
        c2h4A0V.A00(c120995n2);
        if (z2) {
            c120995n22 = null;
        } else {
            long jA062 = AbstractC22359AkK.A06();
            C0CN c0cn2 = new C0CN();
            C29X c29xA005 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
            C23198Ayq c23198AyqA002 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(jA062), null, AbstractC22352AkD.A0f(jA062));
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            AnonymousClass050 anonymousClass0503 = c41681s62.A03.A01;
            C77983jn c77983jn3 = anonymousClass0503.A02;
            boolean z5 = anonymousClass0503.A0Y;
            AnonymousClass655 anonymousClass655A0Y3 = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y3, this.A07, C29766Dxz.A00, new C22608AoS(8, c0cn2, this, fbUserSession));
            c120995n22 = new C120995n2(c4fk2, c23198AyqA002, null, null, null, c29xA005, null, AnonymousClass657.A06(c41681s62, c77983jn3, AbstractC165617oR.A02(c2h4A0V, jA042), z5), anonymousClass655A0Y3.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
        }
        c2h4A0V.A00(c120995n22);
        if (this.A09) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s62);
            c22876At8A05.A1o(c28u);
            c22876At8A05.A0R();
            c22876At8A05.A1w(AnonymousClass277.TOP, 50.0f);
            c22876At8A05.A2Q(migColorScheme);
            c1gbA2N = c22876At8A05.A2N();
        } else {
            c1gbA2N = null;
        }
        c2h4A0V.A00(c1gbA2N);
        if (this.A0D) {
            C29X c29xA006 = C61672qw.A00(AbstractC22361AkM.A0L(AbstractC165637oT.A0Q(AbstractC165637oT.A0N(null, AbstractC22355AkG.A0e(num3, 1), num, c28u, 1), num, migColorScheme.BHB(), 2), 1), C0RG.A15, 50.0f, 1);
            long jA07 = AbstractC22357AkI.A07();
            C29X c29xA0U = AbstractC22362AkN.A0U(c29xA006, AbstractC165607oQ.A0s(C0RG.A1G, zA1b ? 1 : 0, jA07), zA1b ? 1 : 0, jA07);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s64, migColorScheme, zA1b ? 1 : 0);
            AbstractC165607oQ.A1S(c2heA0n, c2h4A0V4, 2132034761);
            c2heA0n.A2X();
            c2heA0n.A2U();
            c2heA0n.A2S();
            C2GD c2gd = C2GD.STATIC;
            c2heA0n.A25(c2gd);
            C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V4, migColorScheme, c2heA0n, zA1b ? 1 : 0);
            AbstractC22358AkJ.A1P(c2heA0Y, AbstractC480029j.A08(c2h4A0V4, 2132034760));
            c2heA0Y.A2S();
            AbstractC93744aC.A1E(c2heA0Y, EnumC45451zD.A07);
            c2heA0Y.A25(c2gd);
            AbstractC93744aC.A1H(c2h4A0V4, c2heA0Y);
            c26tA0F = C2H5.A0F(c41681s62, c2h4A0V4, c29xA0U);
        }
        return AbstractC165607oQ.A0Y(c26tA0F, c41681s6, c2h4A0V, c29xA002);
    }
}
