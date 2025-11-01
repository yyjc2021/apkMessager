package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.9K9 */
/* loaded from: classes5.dex */
public final class C9K9 extends C1H4 {
    public float A00;
    public List A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A00);
        Integer num2 = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(-1.0d);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num2, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            c2h4A0V2.A00((C1GB) it.next());
        }
        c2h4A0V.A00(new BtZ(C2H5.A0Z(c41681s62, c2h4A0V2, c29xA002), null, null, null, null, 1, jA04, jDoubleToRawLongBits2, zA1b, zA1b));
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
