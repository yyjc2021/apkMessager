package p000X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQL extends C1H4 {
    public C29X A00;
    public C40959JZo A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function3 A06;
    public boolean A07;
    public boolean A08;

    private final C39689ItH A05(InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx, Function0 function0, boolean z) {
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A06;
        EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A08;
        return new C39689ItH(z ? this.A08 ? EnumC40032Iyw.A1c : EnumC40032Iyw.A1b : EnumC40032Iyw.A1o, EnumC40033Iyx.A3f, enumC40033Iyx, EnumC40024Iyo.A0K, EnumC40025Iyp.A0i, enumC40029Iyt, enumC40029Iyt, enumC40030Iyu, enumC40030Iyu, C0RG.A00, C0RG.A01, AbstractC480029j.A08(interfaceC881248q, 2132026844), function0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.KPC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.KPB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r61v0, types: [X.IQL, java.lang.Object] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC40033Iyx enumC40033Iyx;
        ?? kpc;
        EnumC40033Iyx enumC40033Iyx2;
        C24750yX.A0G(c479229a, 0);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        boolean z = this.A01.A00.A00;
        C2JI.A00(c479229a, new HZE(8, this, c36894Hf4A00), AbstractC93744aC.A1a(z));
        C29X c29x = this.A00;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0f = AbstractC22355AkG.A0f(num, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0f);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C40959JZo c40959JZo = this.A01;
        C41757Jn2 c41757Jn2 = c40959JZo.A02;
        C120995n2 c120995n2 = null;
        if (c41757Jn2.A03) {
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()), null, null);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
            int i = 0;
            C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0Y(AbstractC22360AkL.A0T(null, 0, jDoubleToRawLongBits), AbstractC22353AkE.A0m(0, jDoubleToRawLongBits), 0, Double.doubleToRawLongBits(c40959JZo.A00.A01 ? 0.0d : 12.0d)), C0RG.A0C, false, 2);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            List list = c41757Jn2.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                KPZ kpz = (KPZ) obj;
                EnumC39756IuP enumC39756IuP = kpz.A00;
                boolean z3 = this.A01.A02.A01;
                EnumC40033Iyx enumC40033Iyx3 = null;
                String str = kpz.A03;
                if (z3) {
                    if (this.A07) {
                        enumC40033Iyx2 = EnumC40033Iyx.A3I;
                        enumC40033Iyx3 = EnumC40033Iyx.A3f;
                    } else {
                        enumC40033Iyx2 = null;
                    }
                    C24750yX.A0G(str, 2);
                    kpc = new KPB();
                    kpc.A00 = i;
                    kpc.A03 = str;
                    kpc.A01 = enumC40033Iyx2;
                    kpc.A02 = enumC40033Iyx3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    C43367KeF c43367KeF = new C43367KeF(i, 6, this);
                    C43375KeN c43375KeN = new C43375KeN(0, enumC39756IuP, this, kpz);
                    if (this.A07) {
                        enumC40033Iyx = EnumC40033Iyx.A3I;
                        enumC40033Iyx3 = EnumC40033Iyx.A3f;
                    } else {
                        enumC40033Iyx = null;
                    }
                    C24750yX.A0G(str, 2);
                    kpc = new KPC();
                    kpc.A00 = i;
                    kpc.A04 = str;
                    kpc.A06 = c43367KeF;
                    kpc.A05 = c43375KeN;
                    kpc.A02 = enumC40033Iyx;
                    kpc.A03 = enumC40033Iyx3;
                    kpc.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                arrayListA1R.add(kpc);
                i = i2;
            }
            AnonymousClass655.A02(anonymousClass655A0Y, arrayListA1R, C43970KoN.A00, C44046Kpi.A00);
            c120995n2 = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA01, null, AnonymousClass657.A07(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        }
        c2h4A0V.A00(c120995n2);
        C2JG c2jgA00 = C2JB.A00(c479229a, new HZH(c36894Hf4A00, 10));
        boolean z4 = !z;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026852);
        C38566IQh c38566IQh = null;
        if (this.A01.A00.A01) {
            Object objA0M = c2h4A0V.A00.A0M(InterfaceC44222Kt4.class);
            if (objA0M == null) {
                throw AnonymousClass001.A0O();
            }
            long jA042 = AbstractC22352AkD.A04(C41837JqI.A00((InterfaceC44222Kt4) objA0M).DAv(EnumC40029Iyt.A1W));
            HZE hze = new HZE(7, this, c36894Hf4A00);
            EnumC22924Atw enumC22924Atw = EnumC22924Atw.A06;
            C42274K1f c42274K1f = new C42274K1f(hze, 10);
            C39689ItH c39689ItHA05 = z4 ? A05(c2h4A0V, EnumC40033Iyx.A2G, new HZH(hze, 9), AbstractC165627oS.A1Y(c2jgA00)) : A05(c2h4A0V, EnumC40033Iyx.A2F, C43732KkG.A00, false);
            EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0X;
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1X;
            EnumC40033Iyx enumC40033Iyx4 = this.A07 ? EnumC40033Iyx.A3I : null;
            C29X c29xA0i = AbstractC36438HSt.A0i(null, 0, jA042);
            long jA0G = AbstractC165627oS.A0G();
            C29X c29xA00 = C61682qx.A00(c29xA0i, C0RG.A0I, 0, jA0G);
            long jA0B = AbstractC165627oS.A0B();
            c38566IQh = new C38566IQh(c42274K1f, AbstractC165627oS.A0Y(AbstractC22362AkN.A0U(C61682qx.A00(c29xA00, C0RG.A07, 0, jA0B), AbstractC165607oQ.A0s(C0RG.A1G, 0, jA0G), 0, jA0B), num, C43982KoZ.A00(this, 48)), c36894Hf4A00, enumC22924Atw, EnumC40033Iyx.A04, enumC40033Iyx4, enumC40033Iyx4, enumC40033Iyx4, enumC40024Iyo, enumC40029Iyt, C42760KKh.A0F, C42760KKh.A0G, c39689ItHA05, null, strA08, "", new HZE(6, c2jgA00, c36894Hf4A00), null, null, 1, z4);
        }
        return AbstractC165607oQ.A0Y(c38566IQh, c41681s6, c2h4A0V, c29xA0d);
    }
}
