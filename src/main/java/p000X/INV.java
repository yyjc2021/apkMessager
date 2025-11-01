package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class INV extends C1H4 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public C120855mo A04;
    public List A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC36438HSt.A0n(this.A02), AbstractC36438HSt.A0n(this.A00), AbstractC36438HSt.A0n(this.A01));
        C120855mo c120855mo = this.A04;
        C51553OvL c51553OvL = new C51553OvL();
        EnumC44251wz enumC44251wz = EnumC44251wz.A03;
        E55 e55 = new E55(8, c479229a, this);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        List list = this.A05;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            float f = this.A03;
            list.size();
            long jA06 = AbstractC165617oR.A06();
            C29Y c29y = C29X.A02;
            int iA03 = AbstractC42038JuL.A03(anonymousClass655A0Y, EnumC40033Iyx.A0H, null);
            Integer num = C0RG.A00;
            AnonymousClass655.A00(new IPD(C61682qx.A00(AbstractC165637oT.A0O(AbstractC22362AkN.A0f(null, num, iA03), num, f, 0), C0RG.A08, 0, jA06), null, C43764Kkm.A00(anonymousClass655A0Y, obj, this, 38), jA06), anonymousClass655A0Y, Integer.valueOf(i), false);
            i = i2;
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, null, null, AnonymousClass657.A04(c51553OvL, c41681s6, c77983jn, null, enumC44251wz, null, 0, Integer.MAX_VALUE, AbstractC165617oR.A02(c479229a, jA04), false, false, z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, e55, null, true, true, true, true, true, false, false);
    }
}
