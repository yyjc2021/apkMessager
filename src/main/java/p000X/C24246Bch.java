package p000X;

import android.net.Uri;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bch, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24246Bch extends C1H4 {
    public BTP A00;
    public AbstractC26204CYl A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1)), 60.0f + 20.0f, 1);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(c29xA0I, num, c28u, 1);
        long jA07 = AbstractC22357AkI.A07();
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA012, num2, zA1b ? 1 : 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA013 = C61692qy.A01(null, num2, Boolean.valueOf(zA1b), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (BTP btp : this.A02) {
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0H(C61682qx.A00(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA07), num, zA1b ? 1 : 0, jA07), 8.0d, zA1b ? 1 : 0), C22660ApM.A00(btp, this, 7), 2);
            String str = ((BTR) this.A00.A01).A01;
            BTR btr = (BTR) btp.A01;
            if (C24750yX.areEqual(str, btr.A01)) {
                C41681s6 c41681s63 = c2h4A0V2.A00;
                int iA01 = C41601rw.A02.A01(c41681s63.A0C);
                Integer numValueOf = Integer.valueOf(iA01);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(3.0d);
                long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(11.0d);
                C1287564u c1287564u = new C1287564u(c41681s63);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                AbstractC22355AkG.A1B(c1287564u, AbstractC22359AkK.A0o(c1287564u, c2h4A0V2, anonymousClass277, numValueOf, iA01), anonymousClass277, jDoubleToRawLongBits2);
                c1287564u.A04(AbstractC165617oR.A02(c2h4A0V2, jDoubleToRawLongBits3));
                c29xA01 = C61692qy.A01(null, C0RG.A01, c1287564u.A01(), 1);
            } else {
                c29xA01 = null;
            }
            C29X c29xA002 = c29xA0W.A00(c29xA01);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
            Uri uri = (Uri) btr.A00;
            Float fValueOf = Float.valueOf(1.0f);
            Float fValueOf2 = Float.valueOf(11.0f);
            C24971BoO c24971BoO = new C24971BoO();
            c24971BoO.A00 = uri;
            c24971BoO.A02 = fValueOf;
            c24971BoO.A03 = fValueOf2;
            c24971BoO.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22358AkJ.A1C(c24971BoO, c41681s64, c2h4A0V3, c2h4A0V2, c29xA002);
        }
        return AbstractC165617oR.A0J(new BtZ(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA013), null, null, null, null, 1, jA04, jDoubleToRawLongBits, zA1b, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
