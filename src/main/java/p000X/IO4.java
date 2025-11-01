package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO4 extends C1H4 {
    public float A00;
    public int A01;
    public int A02;
    public C29X A03;
    public C27806D5g A04;
    public EnumC39808IvF A05;
    public EnumC39809IvG A06;
    public C37448Hqp A07;
    public C37461Hr6 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function3 A0D;
    public Function3 A0E;
    public Function3 A0F;

    /* JADX WARN: Removed duplicated region for block: B:107:0x0315  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C29X c29xA00;
        C61672qw c61672qwA0q;
        C29X c29xA0Q;
        int i;
        C1GB c1gbA0F;
        C1GB c1gb;
        C24750yX.A0G(c479229a, 0);
        C37448Hqp c37448Hqp = this.A07;
        C41772JnI c41772JnI = (C41772JnI) AbstractC51082Nu.A00(c479229a, c37448Hqp.A05);
        C41777JnN c41777JnN = (C41777JnN) AbstractC51082Nu.A00(c479229a, this.A08.A04);
        float fA00 = AbstractC22358AkJ.A00(c479229a, C43751KkZ.A00(c479229a, this, 10), new Object[0]);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, -fA00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43543KhA.A00);
        C2JI.A00(c479229a, C43542Kh9.A00, AbstractC22352AkD.A1a());
        C2S1.A00(c479229a, AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "NAV_BAR_TRANSITION_KEY"));
        C29X c29x = this.A03;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3J;
        int iA03 = AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null);
        Integer num = C0RG.A00;
        C61692qy c61692qyA0n = AbstractC22358AkJ.A0n(num, iA03);
        C29Y c29y = C29X.A02;
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0n);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iOrdinal = this.A05.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
                Integer num2 = C0RG.A01;
                C29X c29xA003 = C61672qw.A00(c29xA002, num2, 100.0f, 0);
                long jA05 = AbstractC22352AkD.A05(this.A01);
                Integer num3 = C0RG.A03;
                C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA05);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                float f = this.A00;
                InterfaceC60216UDy interfaceC60216UDy = c41772JnI.A07;
                InterfaceC60216UDy interfaceC60216UDy2 = c41772JnI.A06;
                int i2 = c41772JnI.A03;
                int i3 = c41772JnI.A02;
                String str = c41772JnI.A05;
                int i4 = c41772JnI.A01;
                C29X c29xA0Q2 = AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0);
                C27806D5g c27806D5g = this.A04;
                Function1 function1 = this.A0C;
                C36628Had c36628HadA00 = C36628Had.A00(this, 14);
                C43983Koa c43983KoaA00 = C43983Koa.A00(this, 26);
                C36628Had c36628HadA002 = C36628Had.A00(this, 15);
                C43983Koa c43983KoaA002 = C43983Koa.A00(this, 27);
                C43983Koa c43983KoaA003 = C43983Koa.A00(this, 28);
                C36628Had c36628HadA003 = C36628Had.A00(this, 16);
                AbstractC22360AkL.A1O(interfaceC60216UDy, interfaceC60216UDy2);
                C24750yX.A0G(function1, 14);
                C24750yX.A0G(c27806D5g, 17);
                C24750yX.A0G(c45441zCA0J, 18);
                IO8 io8 = new IO8();
                io8.A08 = c37448Hqp;
                io8.A01 = f;
                io8.A0I = interfaceC60216UDy;
                io8.A0H = interfaceC60216UDy2;
                io8.A09 = str;
                io8.A02 = i4;
                io8.A04 = i2;
                io8.A03 = i3;
                io8.A06 = c29xA0Q2;
                io8.A0E = c36628HadA00;
                io8.A0D = c43983KoaA00;
                io8.A0G = c36628HadA002;
                io8.A0B = c43983KoaA002;
                io8.A0C = function1;
                io8.A0A = c43983KoaA003;
                io8.A0F = c36628HadA003;
                io8.A07 = c27806D5g;
                io8.A05 = c45441zCA0J;
                io8.A00 = fA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(io8);
                C29X c29xA05 = AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1));
                int i5 = this.A02;
                long jA052 = AbstractC22352AkD.A05(i5);
                Integer num4 = C0RG.A1O;
                C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(c29xA05, num4, 0, jA052), AbstractC22358AkJ.A0n(num, AbstractC42038JuL.A03(c2h4A0V2, enumC40033Iyx, null)), num, 100.0f, 0);
                long jA04 = AbstractC22352AkD.A04(i5 + 92.0f);
                Integer num5 = C0RG.A0C;
                C29X c29xA005 = C61672qw.A00(C61682qx.A00(c29xA0M, num5, 0, jA04), num5, 0.0f, 1);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C29X c29xA0O = AbstractC22359AkK.A0O(c45441zCA0J, AbstractC165627oS.A0X(c41681s63, c29xA005, EnumC51922Rv.GLOBAL, "NAV_BAR_TRANSITION_KEY"), num3);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(null, num, 100.0f, 0), 20.0d, 0);
                C38417IKo c38417IKo = new C38417IKo();
                c38417IKo.A01 = function1;
                c38417IKo.A00 = c29xA0I;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c38417IKo);
                AbstractC165627oS.A1I(new C38542IPj(AbstractC22361AkM.A0M(C61682qx.A00(null, num4, 0, AbstractC165617oR.A06()), AbstractC165607oQ.A0s(num3, 0, AbstractC165627oS.A0G()), num5, 0.0f, 1), c27806D5g, null, C36628Had.A00(this, 17), interfaceC60216UDy, i2), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0O);
                c1gbA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA004);
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    throw AnonymousClass001.A0L("Horizontal grid AI Home Layout using separate fragment");
                }
                EnumC39956Ixd enumC39956Ixd = c41772JnI.A04;
                if (enumC39956Ixd == EnumC39956Ixd.A04 || enumC39956Ixd == EnumC39956Ixd.A03) {
                    c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
                    c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A01, 100.0f, 0);
                    C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA00, c61672qwA0q);
                    IKD ikd = new IKD();
                    ikd.A00 = c29xA0d2;
                    c1gb = ikd;
                } else if (enumC39956Ixd == EnumC39956Ixd.A02 && c41772JnI.A06.isEmpty()) {
                    c29xA0Q = AbstractC22363AkO.A0Q(null, num, 100.0f, 0);
                    i = 20;
                    C43757Kkf c43757KkfA01 = C43757Kkf.A01(this, i);
                    C38415IKm c38415IKm = new C38415IKm();
                    c38415IKm.A00 = c29xA0Q;
                    c38415IKm.A01 = c43757KkfA01;
                    c1gb = c38415IKm;
                } else {
                    C43757Kkf c43757KkfA012 = C43757Kkf.A01(c2jgA00, 21);
                    C43757Kkf c43757KkfA013 = C43757Kkf.A01(c2jgA00, 22);
                    C43983Koa c43983KoaA004 = C43983Koa.A00(this, 18);
                    C43757Kkf c43757KkfA014 = C43757Kkf.A01(this, 23);
                    Function0 function0 = this.A09;
                    String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018485);
                    C2H6 c2h6A0n = AbstractC36437HSs.A0n(50.0d);
                    if (!AbstractC165627oS.A1Y(c2jgA00)) {
                        boolean z = c41777JnN.A04.length() > 0;
                        AbstractC93754aD.A1M(function0, c29y);
                        C38501INu c38501INu = new C38501INu();
                        c38501INu.A05 = c43757KkfA012;
                        c38501INu.A06 = c43757KkfA013;
                        c38501INu.A08 = c43983KoaA004;
                        c38501INu.A07 = c43757KkfA014;
                        c38501INu.A04 = function0;
                        c38501INu.A00 = c29y;
                        c38501INu.A03 = strA08;
                        c38501INu.A02 = "";
                        c38501INu.A01 = c2h6A0n;
                        c38501INu.A0A = true;
                        c38501INu.A0B = z;
                        c38501INu.A09 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2h4A0V.A00(c38501INu);
                        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22361AkM.A0I(C61672qw.A00(null, num, 100.0f, 0)), num, C43983Koa.A00(this, 19));
                        long jA042 = AbstractC165617oR.A04();
                        C4FK c4fk = C120885mr.A0S;
                        C41681s6 c41681s64 = c2h4A0V.A00;
                        AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
                        C77983jn c77983jn = anonymousClass050.A02;
                        boolean z2 = anonymousClass050.A0Y;
                        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s64);
                        AnonymousClass655.A02(anonymousClass655A0Y, (AbstractC165627oS.A1Y(c2jgA00) || c41777JnN.A04.length() > 0) ? C17700kr.A00 : c41772JnI.A06, C43869Kmf.A00, new C36627Hac(22, c41772JnI, this));
                        if (!AbstractC165627oS.A1Y(c2jgA00) && c41777JnN.A04.length() <= 0) {
                            Function0 function02 = this.A0A;
                            C24750yX.A0G(function02, 1);
                            IKC ikc = new IKC();
                            ikc.A00 = function02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AnonymousClass655.A00(ikc, anonymousClass655A0Y, null, false);
                        }
                        AnonymousClass655.A00(C2H5.A0q(anonymousClass655A0Y.A00, AbstractC165637oT.A0J(null, 75.0d, 0)), anonymousClass655A0Y, null, false);
                        c1gbA0F = new C120995n2(c4fk, null, null, null, null, c29xA0Y, null, AnonymousClass657.A06(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA042), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
                    }
                }
            }
            return AbstractC165607oQ.A0Y(c1gbA0F, c41681s6, c2h4A0V, c29xA0d);
        }
        EnumC39956Ixd enumC39956Ixd2 = c41772JnI.A04;
        if (enumC39956Ixd2 == EnumC39956Ixd.A04 || enumC39956Ixd2 == EnumC39956Ixd.A03) {
            c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
            c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A01, 100.0f, 0);
            C29X c29xA0d22 = AbstractC165607oQ.A0d(c29xA00, c61672qwA0q);
            IKD ikd2 = new IKD();
            ikd2.A00 = c29xA0d22;
            c1gb = ikd2;
        } else if (enumC39956Ixd2 == EnumC39956Ixd.A02 && c41772JnI.A06.isEmpty()) {
            c29xA0Q = AbstractC22363AkO.A0Q(null, num, 100.0f, 0);
            i = 24;
            C43757Kkf c43757KkfA015 = C43757Kkf.A01(this, i);
            C38415IKm c38415IKm2 = new C38415IKm();
            c38415IKm2.A00 = c29xA0Q;
            c38415IKm2.A01 = c43757KkfA015;
            c1gb = c38415IKm2;
        } else {
            float f2 = this.A00;
            InterfaceC60216UDy interfaceC60216UDy3 = c41772JnI.A07;
            InterfaceC60216UDy interfaceC60216UDy4 = c41772JnI.A06;
            int i6 = c41772JnI.A03;
            int i7 = c41772JnI.A00;
            int i8 = c41772JnI.A01;
            C29X c29xA0Q3 = AbstractC22363AkO.A0Q(null, num, 100.0f, 0);
            C43757Kkf c43757KkfA016 = C43757Kkf.A01(this, 25);
            boolean zA1W = C18O.A1W(enumC39956Ixd2, EnumC39956Ixd.A08);
            C43983Koa c43983KoaA005 = C43983Koa.A00(this, 22);
            C43983Koa c43983KoaA006 = C43983Koa.A00(this, 23);
            C43983Koa c43983KoaA007 = C43983Koa.A00(this, 24);
            C43983Koa c43983KoaA008 = C43983Koa.A00(this, 25);
            C36628Had c36628HadA004 = C36628Had.A00(this, 12);
            C36628Had c36628HadA005 = C36628Had.A00(this, 13);
            C27806D5g c27806D5g2 = this.A04;
            C18O.A1L(interfaceC60216UDy3, 2, interfaceC60216UDy4);
            C24750yX.A0G(c27806D5g2, 16);
            IO5 io5 = new IO5();
            io5.A00 = f2;
            io5.A0E = interfaceC60216UDy3;
            io5.A0D = interfaceC60216UDy4;
            io5.A03 = i6;
            io5.A01 = i7;
            io5.A02 = i8;
            io5.A04 = c29xA0Q3;
            io5.A06 = c43757KkfA016;
            io5.A0F = zA1W;
            io5.A07 = c43983KoaA005;
            io5.A09 = c43983KoaA006;
            io5.A08 = c43983KoaA007;
            io5.A0A = c43983KoaA008;
            io5.A0C = c36628HadA004;
            io5.A0B = c36628HadA005;
            io5.A05 = c27806D5g2;
            c1gb = io5;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1gbA0F = c1gb;
        return AbstractC165607oQ.A0Y(c1gbA0F, c41681s6, c2h4A0V, c29xA0d);
    }
}
