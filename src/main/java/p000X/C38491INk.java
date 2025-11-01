package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.INk */
/* loaded from: classes8.dex */
public final class C38491INk extends C1H4 {
    public C29X A00;
    public C40959JZo A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public Function2 A05;
    public Function2 A06;
    public Function2 A07;
    public boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014d A[PHI: r9
      0x014d: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v8 java.lang.String), (r9v8 java.lang.String) binds: [B:112:0x0149, B:99:0x00b8, B:101:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.KP5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.KP4, java.lang.Object] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        ?? A1R;
        String strA08;
        boolean z;
        C41746Jmr c41746Jmr;
        C39700ItS c39700ItS;
        C41746Jmr c41746Jmr2;
        ?? kp5;
        C24750yX.A0G(c479229a, 0);
        AbstractC40255J6s abstractC40255J6s = this.A01.A01;
        if (abstractC40255J6s instanceof C39701ItT) {
            List list = ((C39701ItT) abstractC40255J6s).A04;
            A1R = AnonymousClass177.A1R(list);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                InterfaceC44196Kse interfaceC44196Kse = (InterfaceC44196Kse) obj;
                if (interfaceC44196Kse instanceof KPU) {
                    kp5 = new KP4();
                    kp5.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    if (!(interfaceC44196Kse instanceof KPV)) {
                        throw C18N.A16();
                    }
                    JZ7 jz7 = ((KPV) interfaceC44196Kse).A01;
                    String str = jz7.A01;
                    C22500Ame c22500Ame = new C22500Ame(i, 26, interfaceC44196Kse, this);
                    C43367KeF c43367KeF = new C43367KeF(i, 5, this);
                    C22500Ame c22500Ame2 = new C22500Ame(i, 27, interfaceC44196Kse, this);
                    boolean z2 = this.A08;
                    C41513Jir c41513Jir = C41513Jir.A00;
                    C43994Kop c43994Kop = jz7.A02 ? null : new C43994Kop(11, interfaceC44196Kse, this);
                    kp5 = new KP5();
                    kp5.A00 = i;
                    kp5.A02 = str;
                    kp5.A05 = c22500Ame;
                    kp5.A04 = c43367KeF;
                    kp5.A03 = c22500Ame2;
                    kp5.A07 = z2;
                    kp5.A01 = c41513Jir;
                    kp5.A06 = c43994Kop;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                A1R.add(kp5);
                i = i2;
            }
        } else {
            if (!(abstractC40255J6s instanceof C39700ItS)) {
                throw C18N.A16();
            }
            A1R = C17700kr.A00;
        }
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        if (!A1R.isEmpty()) {
            C29X c29x = this.A00;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0H, 0, AbstractC165627oS.A0F());
            HZH hzh = new HZH(c120855moA00, 6);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z3 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y, A1R, C43969KoM.A00, C44045Kph.A00);
            return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A05(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z3), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, hzh, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29x);
        }
        boolean z4 = abstractC40255J6s instanceof C39700ItS;
        if (!z4 || (c39700ItS = (C39700ItS) abstractC40255J6s) == null || (c41746Jmr2 = c39700ItS.A00) == null) {
            strA08 = null;
            if (!z4) {
                z = true;
            }
            Function0 function0 = this.A03;
            Function0 function02 = this.A02;
            C29Y c29y2 = C29X.A02;
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22361AkM.A0P(AbstractC22362AkN.A0I(C61682qx.A00(null, C0RG.A0H, 0, Double.doubleToRawLongBits(98.0d)), 12.0d, 0), new C22409Al9(28, function0, z)), C0RG.A0Y, C43982KoZ.A00(function02, 43));
            C41681s6 c41681s63 = c479229a.A06;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            if (strA08 == null) {
                strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026846);
            }
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0X;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
            long jA0F = AbstractC165627oS.A0F();
            C39688ItG c39688ItGA00 = C39688ItG.A00(jA0F);
            EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
            c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, strA08, null, null, null, 0, 0, false));
            if (z) {
                c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0E, C39688ItG.A00(jA0F), AbstractC480029j.A08(c2h4A0V2, 2132026848), null, null, null, 0, 0, false));
            }
            return C2H5.A0B(c41681s63, c2h4A0V2, c29xA0Y);
        }
        strA08 = c41746Jmr2.A00;
        C39700ItS c39700ItS2 = (C39700ItS) abstractC40255J6s;
        if (c39700ItS2 != null && (c41746Jmr = c39700ItS2.A00) != null) {
            z = c41746Jmr.A01;
        }
        Function0 function03 = this.A03;
        Function0 function022 = this.A02;
        C29Y c29y22 = C29X.A02;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC22361AkM.A0P(AbstractC22362AkN.A0I(C61682qx.A00(null, C0RG.A0H, 0, Double.doubleToRawLongBits(98.0d)), 12.0d, 0), new C22409Al9(28, function03, z)), C0RG.A0Y, C43982KoZ.A00(function022, 43));
        C41681s6 c41681s632 = c479229a.A06;
        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s632);
        if (strA08 == null) {
        }
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0X;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2Q;
        long jA0F2 = AbstractC165627oS.A0F();
        C39688ItG c39688ItGA002 = C39688ItG.A00(jA0F2);
        EnumC65342xb enumC65342xb2 = EnumC65342xb.TEXT_START;
        c2h4A0V22.A00(new IQY(null, null, enumC65342xb2, null, enumC40033Iyx2, enumC40028Iys2, c39688ItGA002, strA08, null, null, null, 0, 0, false));
        if (z) {
        }
        return C2H5.A0B(c41681s632, c2h4A0V22, c29xA0Y2);
    }
}
