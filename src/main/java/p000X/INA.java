package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INA extends C1H4 {
    public C29X A00;
    public EnumC39811IvI A01;
    public List A02;
    public Function0 A03;
    public Function2 A04;
    public Function2 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C36749Hce c36749Hce = new C36749Hce(this, 13);
        int i = 0;
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C43746KkU.A00(c479229a, 34), new Object[]{C0Es.A00});
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(102.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jDoubleToRawLongBits), C0RG.A0u, 0, jDoubleToRawLongBits);
        Integer numA0s = AbstractC22354AkF.A0s();
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        List list = this.A02;
        if (list.isEmpty()) {
            do {
                String strA0V = AbstractC10760Rg.A0V("loading_glimmer_", i);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(76.0d);
                long jA08 = AbstractC22358AkJ.A08();
                C38448ILt c38448ILt = new C38448ILt();
                c38448ILt.A00 = i;
                c38448ILt.A02 = jDoubleToRawLongBits2;
                c38448ILt.A01 = jA08;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(c38448ILt, anonymousClass655A0Y, strA0V, false);
                i++;
            } while (i < 5);
        } else {
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(list), C43932Kng.A00, C36628Had.A00(this, 39));
        }
        return new C120995n2(c4fk, c4ck, null, c36749Hce, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, numA0s, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
