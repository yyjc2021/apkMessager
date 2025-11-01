package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRR extends C1H4 {
    public static final long A05 = AbstractC165627oS.A0F();
    public AnonymousClass473 A00;
    public DeterministicThreadAIViewModel A01;
    public C41765JnA A02;
    public Function1 A03;
    public boolean A04;

    public static final C26T A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        return C2H5.A0Q(interfaceC881248q.AgU(), AbstractC22362AkN.A0f(AbstractC22362AkN.A0Q(C61682qx.A00(null, C0RG.A0C, 0, AbstractC22356AkH.A07()), 16.0d, 0), C0RG.A00, AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A2d, null)));
    }

    public static final C26T A06(InterfaceC881248q interfaceC881248q, C2JG c2jg, IRR irr) {
        C1GB c1gbA0K;
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        AnonymousClass473 anonymousClass473 = irr.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026392);
        C24750yX.A0G(anonymousClass473, 0);
        C1BN.A0A();
        c2h4A0V.A00(A09(C18O.A0l(C1CO.A03(), strA08, 1225826658901492140L)));
        List list = irr.A02.A03;
        if (list != null) {
            C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A0H, 0, AbstractC165617oR.A05()), list.size() == 1 ? 320 : 172, 0), C0RG.A00, 0);
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()), null, null);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s6 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(list), C43950Kny.A00, new C22608AoS(45, list, irr, c2jg));
            c1gbA0K = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0P, null, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, true, false, null, 0, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            Integer num = C0RG.A00;
            long jA03 = AbstractC165617oR.A03();
            JAN jan = new JAN();
            jan.A02 = jA06;
            jan.A03 = jA03;
            jan.A00 = jA06;
            jan.A01 = jA03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(172.0d);
            long jA05 = AbstractC165617oR.A05();
            C29X c29x = new C29X(null, null);
            Integer num2 = C0RG.A0A;
            c2h4A0V2.A00(new IQJ(c29x.A00(C61682qx.A00(null, num2, 0, jA05)), null, AbstractC22352AkD.A0f(jDoubleToRawLongBits), AbstractC22352AkD.A0f(jDoubleToRawLongBits), jan, null, null, num, 0));
            c1gbA0K = AbstractC22355AkG.A0K(new IQJ(new C29X(null, null).A00(C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, AbstractC165627oS.A0B()), num2, 0, jA05)), AbstractC22352AkD.A0f(jA03), AbstractC22352AkD.A0f(jDoubleToRawLongBits), AbstractC22352AkD.A0f(jDoubleToRawLongBits), null, null, null, num, 0), c41681s62, c2h4A0V2);
        }
        return AbstractC165607oQ.A0Y(c1gbA0K, c41681s6AgU, c2h4A0V, c29xA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.2H4, X.48q] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.1H4, X.IPd] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1GB] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.26T] */
    public static final C26T A07(InterfaceC881248q interfaceC881248q, IRR irr, String str, List list) {
        C1GB c1gbA2N;
        ?? c38536IPd;
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
        Integer num = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(A09(str));
        if (list != null) {
            Integer num2 = C0RG.A00;
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, num2, 0), num, 10.0d, 0);
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3M;
            GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
            AbstractC42038JuL.A0C(gradientDrawableA09, c2h4A0V, enumC40033Iyx);
            gradientDrawableA09.setCornerRadius(AbstractC22358AkJ.A01(c2h4A0V, jA06));
            C29X c29xA01 = C61692qy.A01(c29xA0O, num2, gradientDrawableA09, 2);
            C41681s6 c41681s6 = c2h4A0V.A00;
            ?? A0V = AbstractC165627oS.A0V(c41681s6);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                AbstractC11850Vz.A05(i < AnonymousClass001.A05(list) ? AbstractC16250gj.A1H(AbstractC22356AkH.A1b(null, AnonymousClass001.A0K(), AbstractC22357AkI.A13(obj, false))) : C24750yX.A07(AbstractC22357AkI.A13(obj, false)), arrayListA0t);
                i = i2;
            }
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it);
                if (AnonymousClass001.A1U(c03rA12.second)) {
                    c38536IPd = A05(A0V);
                } else {
                    C39587Ird c39587Ird = (C39587Ird) c03rA12.first;
                    if (c39587Ird != null) {
                        DeterministicThreadAIViewModel deterministicThreadAIViewModel = irr.A01;
                        boolean z = irr.A04;
                        Function1 function1 = irr.A03;
                        long j = C38536IPd.A05;
                        AbstractC22360AkL.A1N(deterministicThreadAIViewModel, function1);
                        c38536IPd = new C38536IPd();
                        c38536IPd.A01 = deterministicThreadAIViewModel;
                        c38536IPd.A02 = c39587Ird;
                        c38536IPd.A04 = z;
                        c38536IPd.A03 = function1;
                        c38536IPd.A00 = 2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c38536IPd = 0;
                    }
                }
                A0V.A00(c38536IPd);
            }
            c1gbA2N = C2H5.A0F(c41681s6, A0V, c29xA01);
        } else {
            int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3M, null);
            C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 10.0d, 0);
            int iA032 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3J, null);
            long jA0H = AbstractC165627oS.A0H();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s62, false);
            AbstractC22361AkM.A1L(c2h4A0V, c6g4A0O, iA03, jA06);
            AbstractC22360AkL.A1H(c2h4A0V, c6g4A0O, jA0H);
            c6g4A0O.A2X(iA032);
            c6g4A0O.A2R();
            c6g4A0O.A2Q();
            AbstractC22361AkM.A1N(c6g4A0O, false);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(A08(c2h4A0V2));
            c2h4A0V2.A00(A05(c2h4A0V2));
            c2h4A0V2.A00(A08(c2h4A0V2));
            c2h4A0V2.A00(A05(c2h4A0V2));
            c6g4A0O.A2d(AbstractC165617oR.A0H(A08(c2h4A0V2), c41681s62, c2h4A0V2));
            AbstractC49322Fi.A00(c6g4A0O, c29xA0O2);
            c1gbA2N = c6g4A0O.A2N();
        }
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6AgU, c2h4A0V, c29xA002);
    }

    public static final AnonymousClass271 A08(InterfaceC881248q interfaceC881248q) {
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, jA06);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        long jA0A = AbstractC22357AkI.A0A();
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA0A);
        Integer num2 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(C61682qx.A00(c29xA002, num2, 0, jA0A), num2, 0.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        long jA03 = AbstractC165617oR.A03();
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA03);
        Float fValueOf = Float.valueOf(100.0f);
        AbstractC165627oS.A1I(new IQJ(null, c2h6A0f, null, null, null, fValueOf, fValueOf, num, 0), c41681s6, c2h4A0V2, c2h4A0V, c29xA003);
        C29X c29xA0M = AbstractC165637oT.A0M(AbstractC22361AkM.A0I(AbstractC165637oT.A0O(null, num2, 12.0d, 0)), AbstractC22354AkF.A0o(0, jA06), 0, AbstractC165627oS.A0E());
        AbstractC165627oS.A1I(new IQJ(null, AbstractC22352AkD.A0f(jA03), null, null, null, fValueOf, fValueOf, num, 0), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA0M);
        return C2H5.A0W(c41681s6AgU, c2h4A0V, c29xA00);
    }

    public static final IQY A09(String str) {
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        long jA06 = AbstractC22357AkI.A06();
        return new IQY(null, AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, jA06), 0, AbstractC165617oR.A05()), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str, null, null, null, 0, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0225  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        float f;
        C41681s6 c41681s6;
        C1GB c120995n2;
        C24750yX.A0G(c479229a, 0);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43650Kiu.A00);
        C2JI.A00(c479229a, C43764Kkm.A00(C5EN.A00(c479229a, C43651Kiv.A00), c2jgA00, this, 29), new Object[]{c2jgA00.A00(), Boolean.valueOf(this.A04)});
        C2JG c2jgA002 = C2JB.A00(c479229a, C43744KkS.A00(c36894Hf4A00, 35));
        C2JG c2jgA003 = C2JB.A00(c479229a, C43652Kiw.A00);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        C24750yX.A0G(this.A00, 0);
        C1BN.A0A();
        float fAxJ = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxJ(72623679318656458L, 80L);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, fAxJ, 0);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0T = AbstractC22360AkL.A0T(c29xA00, 0, jA06);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (this.A04) {
            C41765JnA c41765JnA = this.A02;
            if (c41765JnA.A00 == null && c41765JnA.A04 == null && c41765JnA.A05 == null && c41765JnA.A03 == null) {
                f = 1.0f;
                C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(null, num2, 1.0f, 1), C0RG.A0Y, C43986Kod.A00(this, 39));
                C28u c28u = C28u.CENTER;
                c41681s6 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                AnonymousClass473 anonymousClass473 = this.A00;
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026391);
                C24750yX.A0G(anonymousClass473, 0);
                AbstractC165637oT.A12(FbInjector.A00());
                String strA0l = C18O.A0l(C1CO.A03(), strA08, 1225826658902737334L);
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
                EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
                C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
                C39687ItF c39687ItF = C39687ItF.A00;
                c2h4A0V2.A00(new IQY(null, c29xA01, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA0l, null, null, null, 0, 0, false));
                String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132026390);
                AbstractC93764aE.A0h();
                String strA0l2 = C18O.A0l(C1CO.A03(), strA082, 1225826658902802871L);
                c2h4A0V2.A00(new IQY(null, AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0t(num, c28u, 1), 0, jA06), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A02, c39687ItF, strA0l2, null, null, null, 0, 0, false));
                c120995n2 = C2H5.A08(c41681s6, c2h4A0V2, c29xA0Y);
            } else {
                f = 1.0f;
                C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                c41681s6 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
                AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16250gj.A1H(EnumC39820IvR.A02, EnumC39820IvR.A06, EnumC39820IvR.A04, EnumC39820IvR.A03, EnumC39820IvR.A05), C43948Knw.A00, new C22608AoS(44, c2jgA003, this, c2jgA00));
                c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA002, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
        }
        c2h4A0V.A00(c120995n2);
        Object objA0M = c41681s6.A0M(InterfaceC44222Kt4.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        long jA042 = AbstractC22352AkD.A04(C41837JqI.A00((InterfaceC44222Kt4) objA0M).DAv(EnumC40029Iyt.A1W));
        C43754Kkc c43754KkcA00 = C43754Kkc.A00(c36894Hf4A00, this, 18);
        Integer num3 = C0RG.A0C;
        C29X c29xA0Z = AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num3, 0, jA042), 0, jA06);
        C28u c28u2 = C28u.CENTER;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        AnonymousClass473 anonymousClass4732 = this.A00;
        String strA083 = AbstractC480029j.A08(c2h4A0V3, 2132026399);
        C24750yX.A0G(anonymousClass4732, 0);
        C1BN.A0A();
        String strA0l3 = C18O.A0l(C1CO.A03(), strA083, 1225826658901819824L);
        C42274K1f c42274K1f = new C42274K1f(c43754KkcA00, 9);
        EnumC22924Atw enumC22924Atw = EnumC22924Atw.A06;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0X;
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1X;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3I;
        c2h4A0V3.A00(new C38566IQh(c42274K1f, AbstractC22362AkN.A0P(C61672qw.A00(null, num2, f, 1), 8.0d, 0), c36894Hf4A00, enumC22924Atw, EnumC40033Iyx.A04, enumC40033Iyx2, enumC40033Iyx2, enumC40033Iyx2, enumC40024Iyo, enumC40029Iyt, C42760KKh.A0F, C42760KKh.A0G, null, null, strA0l3, "", C43754Kkc.A00(c36894Hf4A00, c2jgA002, 17), null, null, 1, true));
        if (AbstractC18130li.A0A(c36894Hf4A00.A01()).length() > 0) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2R;
            Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V3, EnumC40033Iyx.A02, null);
            long jA07 = AbstractC22358AkJ.A07();
            AbstractC36440HSv.A16(c2h4A0V3, AbstractC22360AkL.A0W(AbstractC165637oT.A0R(AbstractC165637oT.A0N(C61682qx.A00(null, num3, 0, jA07), AbstractC165607oQ.A0s(num, 0, jA07), num, c28u2, 1), num2, 2, true), C43986Kod.A00(c43754KkcA00, 38), 2), enumC40032Iyw, numA0B);
        }
        return AbstractC165607oQ.A0Y(C2H5.A0c(c41681s6, c2h4A0V3, c29xA0Z), c41681s62, c2h4A0V, c29xA0T);
    }
}
