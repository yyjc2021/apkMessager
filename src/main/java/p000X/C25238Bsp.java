package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsp */
/* loaded from: classes6.dex */
public final class C25238Bsp extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C22454Alu A03;
    public C45441zC A04;
    public AbstractC27651CzM A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public String A09;
    public Function0 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public static final int[] A0H = {-466190, -2232834, -2230803};
    public static final int[] A0G = {-16640418, -13303470, -12517322};

    private final C26T A05(InterfaceC881248q interfaceC881248q, int i, int i2) {
        C29Y c29y = C29X.A02;
        int iBHB = this.A06.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2), num, 100.0f, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(A0B(c2h4A0V, C29T.A0C, i));
        return AbstractC165607oQ.A0Y(A0B(c2h4A0V, C29T.A02, i2), c41681s6AgU, c2h4A0V, c29xA00);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        long jA0D = AbstractC165627oS.A0D();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0D);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0K = AbstractC22363AkO.A0K(c29xA00, enumC45451zD, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(A08(c2h4A0V, num, 0.0f));
        return AbstractC165617oR.A0J(A08(c2h4A0V, C0RG.A00, AbstractC165607oQ.A02(enumC45451zD)), c41681s6AgU, c2h4A0V, c29xA0K);
    }

    private final AnonymousClass271 A07(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC22363AkO.A0K(C61682qx.A00(null, C0RG.A0C, 0, AbstractC165627oS.A0D()), EnumC45451zD.A05, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        return AbstractC165617oR.A0J(A08(c2h4A0V, C0RG.A01, 0.0f), c41681s6AgU, c2h4A0V, c29xA0K);
    }

    private final AnonymousClass271 A08(InterfaceC881248q interfaceC881248q, Integer num, float f) {
        float f2;
        int[] iArr = this.A0C ? A0G : A0H;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            f2 = 150.0f;
            if (iIntValue != 1) {
                f2 = 200.0f;
            }
        } else {
            f2 = 100.0f;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(AbstractC22361AkM.A0J(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(C0RG.A09, 0, AbstractC22352AkD.A04(f)), 0, AbstractC22359AkK.A06()), f2, 0), 32.0d, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return AbstractC165617oR.A0J(new C25276Btd(this.A04, this.A06, iArr, f2), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA0J);
    }

    private final AbstractC63432tz A09(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, EnumC25886CIg enumC25886CIg, int i) {
        Iterable iterable;
        Object obj;
        C27377Ctq c27377CtqA0A;
        C29T c29t;
        C29V c29v;
        if (this.A0D) {
            EnumC25886CIg enumC25886CIg2 = EnumC25886CIg.A02;
            C29Y c29y = C29X.A02;
            if (enumC25886CIg == enumC25886CIg2) {
                C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), C0RG.A09, 0, AbstractC22359AkK.A07()), AbstractC22353AkE.A0m(0, C18O.A05(EnumC45451zD.A04)), 0, C18O.A05(EnumC45451zD.A08));
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                c2h4A0V.A00(A06(c2h4A0V));
                return AbstractC165607oQ.A0Y(A07(c2h4A0V), c41681s6AgU, c2h4A0V, c29xA0Y);
            }
            Integer num = C0RG.A00;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
            long jA07 = AbstractC22359AkK.A07();
            long jA05 = C18O.A05(EnumC45451zD.A04);
            C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A09, 0, jA07);
            Integer num2 = C0RG.A0A;
            C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA05);
            C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
            c2h4A0V2.A00(A06(c2h4A0V2));
            C29X c29xA0J = AbstractC165637oT.A0J(null, 32.0d, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            C29X c29xA0c = AbstractC22362AkN.A0c(c29xA0J, enumC45451zD, num2, 0);
            C41681s6 c41681s6 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V3.A00(A08(c2h4A0V3, num, 0.0f));
            AbstractC165627oS.A1H(A08(c2h4A0V3, C0RG.A01, AbstractC165607oQ.A02(enumC45451zD)), c41681s6, c2h4A0V3, c2h4A0V2, c29xA0c);
            return AbstractC165607oQ.A0Y(A07(c2h4A0V2), c41681s6AgU2, c2h4A0V2, c29xA002);
        }
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132018456);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C22454Alu c22454Alu = this.A03;
        if (c22454Alu != null) {
            if (enumC25886CIg == EnumC25886CIg.A02) {
                iterable = (Iterable) c22454Alu.A02;
                obj = c22454Alu.A00;
            } else {
                iterable = (Iterable) c22454Alu.A03;
                obj = c22454Alu.A01;
            }
            Set setA0x = AbstractC12100Xa.A0x(iterable);
            int i2 = 0;
            boolean zA1P = AnonymousClass001.A1P(setA0x.size(), i);
            for (Object obj2 : (List) obj) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                String str = (String) obj2;
                String strValueOf = String.valueOf(i2);
                C22563Ani c22563Ani = new C22563Ani(i, 5, this, enumC25886CIg);
                Integer numValueOf = setA0x.contains(str) ? Integer.valueOf(this.A06.B7K()) : null;
                if (setA0x.contains(str)) {
                    c29t = C29T.A03;
                    c29v = C29V.A07;
                } else if (zA1P) {
                    c29t = C29T.A03;
                    c29v = C29V.A05;
                } else {
                    c27377CtqA0A = null;
                    arrayListA0t.add(new C22795Arn(null, c27377CtqA0A, numValueOf, strValueOf, str, "", null, null, c22563Ani, E1L.A00, 0, 0));
                    i2 = i3;
                }
                c27377CtqA0A = A0A(c29v, c29t);
                arrayListA0t.add(new C22795Arn(null, c27377CtqA0A, numValueOf, strValueOf, str, "", null, null, c22563Ani, E1L.A00, 0, 0));
                i2 = i3;
            }
        }
        C22454Alu c22454Alu2 = this.A03;
        boolean zA1P2 = AnonymousClass001.A1P(c22454Alu2 == null ? 0 : AbstractC22352AkD.A02(enumC25886CIg == EnumC25886CIg.A02 ? c22454Alu2.A02 : c22454Alu2.A03), i);
        ArrayList arrayListA0f = AbstractC12100Xa.A0f(new C22795Arn(null, zA1P2 ? A0A(C29V.A05, C29T.A03) : null, null, String.valueOf(arrayListA0t.size()), strA08, "", null, null, new C22400Al0(5, this, enumC25886CIg, zA1P2), E1L.A00, 0, 0), arrayListA0t);
        if (arrayListA0f.isEmpty()) {
            return null;
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0J2 = AbstractC22363AkO.A0J(AbstractC165637oT.A0P(null, C0RG.A00, 0), EnumC45451zD.A05, 0);
        C41681s6 c41681s6AgU3 = interfaceC881248q.AgU();
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6AgU3);
        C1086858p c1086858p = new C1086858p(arrayListA0f);
        MigColorScheme migColorScheme = this.A06;
        int size = arrayListA0f.size();
        C24750yX.A0G(migColorScheme, 3);
        C25252Bt7 c25252Bt7 = new C25252Bt7();
        c25252Bt7.A01 = fbUserSession;
        c25252Bt7.A02 = c1086858p;
        c25252Bt7.A03 = migColorScheme;
        c25252Bt7.A00 = size;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c25252Bt7, c41681s6AgU3, c2h4A0V4, c29xA0J2);
    }

    public static final C27377Ctq A0A(C29V c29v, C29T c29t) {
        return new C27377Ctq(null, c29v, c29t, null, null, null, null, 0.6f, C01882._name_removed__res_0x7f19000a, C01882._name_removed__res_0x7f190019, C01882._name_removed__res_0x7f19001b, 0, false, false);
    }

    private final C2H9 A0B(InterfaceC881248q interfaceC881248q, C29T c29t, int i) {
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        c2heA0X.A2p(this.A06);
        c2heA0X.A0T();
        AbstractC93744aC.A1D(c2heA0X, EnumC45451zD.A03);
        AbstractC165617oR.A1C(c2heA0X, EnumC45451zD.A07);
        AbstractC165607oQ.A1S(c2heA0X, interfaceC881248q, i);
        c2heA0X.A2o(c29t);
        c2heA0X.A2D(true);
        c2heA0X.A2I(true);
        c2heA0X.A2V();
        c2heA0X.A2R();
        return c2heA0X.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA03;
        C24750yX.A0G(c479229a, 0);
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        C41681s6 c41681s6 = c479229a.A06;
        long jA05 = AbstractC22352AkD.A05(AbstractC22358AkJ.A0J(c41681s6).heightPixels);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C29Y c29y = C29X.A02;
        int iBHB = this.A06.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(AbstractC165637oT.A0Q(null, num, iBHB, 2), num, 100.0f, 0), C0RG.A0u, 0, jA05);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A0B) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V2, 2132018412);
            DBA.A06(dbaA02, c2h4A0V2, 2132018413);
            dbaA02.A0B(this.A06);
            c93954aZA03 = DBA.A03(dbaA02, this, 14);
        } else {
            c93954aZA03 = null;
        }
        boolean z = this.A0F;
        String strA08 = z ? AbstractC480029j.A08(c2h4A0V2, 2132018350) : this.A09;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s63);
        c93934aXA05.A2T(this.A06);
        c93934aXA05.A2a(false);
        c93934aXA05.A2b(z);
        c93934aXA05.A2X(strA08);
        c93934aXA05.A2P();
        C28261DSh.A03(c93934aXA05, this, 13);
        AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA05, c93954aZA03);
        int i2 = this.A00;
        int i3 = this.A01;
        C26T c26tA0Y = null;
        if (this.A0F) {
            c26tA0Y = AbstractC165607oQ.A0Y(new IRP(null, EnumC39899Iwi.A05, null, EnumC39917Ix0.A04, EnumC39943IxQ.A03, this.A09, i3, i2, false), c41681s63, AbstractC165627oS.A0V(c41681s63), AbstractC22362AkN.A0G(null, 7.0d, 0));
        }
        C2HE c2heA0e = AbstractC22353AkE.A0e(c26tA0Y, c41681s63, c2h4A0V2, 0);
        c2heA0e.A2p(this.A06);
        c2heA0e.A0q(100.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1C(c2heA0e, enumC45451zD);
        AbstractC93744aC.A1D(c2heA0e, enumC45451zD);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V2, 2132018465);
        c2heA0e.A2a();
        c2heA0e.A2D(true);
        c2heA0e.A2I(true);
        c2heA0e.A2U();
        c2heA0e.A2Q();
        c2heA0e.A2R();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        FbUserSession fbUserSession = this.A02;
        c2h4A0V2.A00(A05(c2h4A0V2, 2132018461, 2132018462));
        c2h4A0V2.A00(A09(fbUserSession, c2h4A0V2, EnumC25886CIg.A02, C18N.A08(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession), 72623125266760976L)));
        c2h4A0V2.A00(A05(c2h4A0V2, 2132018463, 2132018464));
        c2h4A0V.A00(new C22828AsM(AbstractC165607oQ.A0Y(A09(fbUserSession, c2h4A0V2, EnumC25886CIg.A03, C18N.A08(AbstractC22353AkE.A0i(c34781eiA0U), 72623125266695439L)), c41681s62, c2h4A0V2, c29xA00), null, null, null, null, null, jA04, jA04, false, false, false, true, true, true));
        if (this.A0E) {
            C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), C0RG.A0j, 1, jA04);
            MigColorScheme migColorScheme = this.A06;
            C29X c29xA01 = C61692qy.A01(c29xA002, num, AbstractC50172Iv.A04(0.0f, migColorScheme.BHB(), migColorScheme.BHB(), migColorScheme.BHB()), 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme2 = this.A06;
            boolean z2 = !this.A0D;
            AbstractC165627oS.A1I(new C25098BqR(C61672qw.A00(AbstractC165637oT.A0R(null, C0RG.A0F, 2, z2), C0RG.A01, 0.0f, 1), C29V.A0B, DSI.A01(this, 13), EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V3, 2132018412), null, null, null, z2), c41681s62, c2h4A0V3, c2h4A0V, c29xA01);
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
