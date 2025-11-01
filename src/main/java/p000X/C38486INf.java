package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38486INf extends C1H4 {
    public C40343JAm A00;
    public C40343JAm A01;
    public Function0 A02;
    public Function1 A03;
    public InterfaceC60216UDy A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:27:0x011e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        InterfaceC60216UDy interfaceC60216UDy = this.A04;
        C40343JAm c40343JAm = (C40343JAm) AbstractC12100Xa.A0V(interfaceC60216UDy);
        if (c40343JAm == null || (str = c40343JAm.A01) == null) {
            str = "";
        }
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43640Kik.A00);
        AbstractC51102Nw.A00(c479229a, new C43333Kda(c2jgA00, c120855moA00, this, (InterfaceC09350Kg) null), new Object[]{this.A00, c2jgA00.A00()});
        EnumC44251wz enumC44251wz = EnumC44251wz.A02;
        long jA06 = AbstractC165617oR.A06();
        long jA03 = AbstractC165617oR.A03();
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22362AkN.A0M(C61682qx.A00(null, C0RG.A0H, 0, AbstractC165627oS.A0B()), 90.0d, 0), C0RG.A00, 0);
        boolean z2 = this.A05;
        C43942Knq c43942Knq = C43942Knq.A00;
        Integer num = C0RG.A04;
        if (z2) {
            c43942Knq = null;
        }
        C29X c29xA01 = C61692qy.A01(c29xA0P, num, c43942Knq, 2);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA03);
        C43760Kki c43760KkiA01 = C43760Kki.A01(c2jgA00, 20);
        C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA06);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z3 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        boolean z4 = this.A07;
        if (z4) {
            String strA08 = AbstractC480029j.A08(anonymousClass655A0Y, 2132026568);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1b;
            String strA082 = AbstractC480029j.A08(anonymousClass655A0Y, 2132026568);
            Function0 function0 = this.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A1G, 0, jA06);
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3v;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2I;
            C24750yX.A0G(function0, 7);
            INQ inq = new INQ();
            inq.A01 = enumC40032Iyw;
            inq.A04 = strA082;
            inq.A03 = enumC40033Iyx;
            inq.A02 = enumC40033Iyx2;
            inq.A06 = true;
            inq.A00 = c29xA00;
            inq.A05 = function0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(inq, anonymousClass655A0Y, strA08, false);
        }
        int i = 0;
        for (Object obj : interfaceC60216UDy) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C40343JAm c40343JAm2 = (C40343JAm) obj;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(i);
            sbA0k.append('_');
            sbA0k.append(c40343JAm2 != null ? c40343JAm2.A01 : null);
            sbA0k.append('_');
            sbA0k.append(z4);
            String string = sbA0k.toString();
            Function1 function1 = this.A03;
            if (this.A06) {
                z = true;
                if (!C24750yX.areEqual(c40343JAm2, this.A01)) {
                    z = false;
                }
            }
            C24750yX.A0G(function1, 3);
            C38474IMt c38474IMt = new C38474IMt();
            c38474IMt.A00 = i;
            c38474IMt.A01 = c40343JAm2;
            c38474IMt.A02 = function1;
            c38474IMt.A03 = z2;
            c38474IMt.A04 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c38474IMt, anonymousClass655A0Y, string, false);
            i = i2;
        }
        C120995n2 c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA01, null, AnonymousClass657.A0A(c41681s6, c77983jn, enumC44251wz, 0, AbstractC165617oR.A02(c479229a, jA04), false, z3), anonymousClass655A0Y.A01, c120855moA00, null, c2h6A0f, c2h6A0f2, null, null, c2h6A0f3, null, null, null, null, null, null, null, null, c43760KkiA01, null, null, true, true, true, true, true, false, false);
        AbstractC138016dJ.A01(c120995n2, str);
        return c120995n2;
    }
}
