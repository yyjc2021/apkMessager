package p000X;

import android.net.Uri;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24447Bfw extends C1H4 {
    public Uri A00;
    public C26822Ck7 A01;
    public C2H6 A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        C24750yX.A0G(c479229a, 0);
        C29X c29xA00 = C29X.A02;
        C2H6 c2h6 = this.A02;
        if (c2h6 != null) {
            c29xA00 = C61682qx.A00(null, C0RG.A0j, 1, c2h6.A00);
        }
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1);
        if (c29xA00 == c29xA00) {
            c29xA00 = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA00, c61692qyA0t);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(c29xA0d, num, c28u, 1);
        Integer num2 = C0RG.A0C;
        C29X c29xA0Q = AbstractC165637oT.A0Q(C61692qy.A01(c29xA012, num2, false, 2), num, 0, 2);
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA002 = C61682qx.A00(c29xA0Q, num2, 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA013 = C61692qy.A01(null, num2, false, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (CXI cxi : this.A03) {
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0H(C61682qx.A00(C61682qx.A00(null, num2, 0, jA07), num, 0, jA07), 8.0d, 0), new C187128rE(0, this, cxi), 2);
            Uri uri = this.A00;
            Uri uri2 = cxi.A01;
            if (C24750yX.areEqual(uri, uri2)) {
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(3.0d);
                long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(11.0d);
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c2h4A0V2.A00, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                C41731sB c41731sBA01 = AbstractC480329m.A01(c2h4A0V2);
                c1287564uA0K.A08(anonymousClass277, -1);
                AbstractC22355AkG.A1B(c1287564uA0K, c41731sBA01, anonymousClass277, jDoubleToRawLongBits2);
                c1287564uA0K.A04(AbstractC165617oR.A02(c2h4A0V2, jDoubleToRawLongBits3));
                c29xA01 = C61692qy.A01(null, C0RG.A01, c1287564uA0K.A01(), 1);
            } else {
                c29xA01 = null;
            }
            C29X c29xA003 = c29xA0W.A00(c29xA01);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            Float fValueOf = Float.valueOf(11.0f);
            Float fValueOf2 = Float.valueOf(1.0f);
            C24930Bnj c24930Bnj = new C24930Bnj();
            c24930Bnj.A00 = uri2;
            c24930Bnj.A02 = fValueOf;
            c24930Bnj.A01 = fValueOf2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22358AkJ.A1C(c24930Bnj, c41681s63, c2h4A0V3, c2h4A0V2, c29xA003);
        }
        return AbstractC165617oR.A0J(new BtZ(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA013), null, null, null, null, 1, jA04, jDoubleToRawLongBits, false, false), c41681s6, c2h4A0V, c29xA002);
    }
}
