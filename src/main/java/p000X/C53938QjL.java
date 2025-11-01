package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import redex.C$StoreFenceHelper;

/* renamed from: X.QjL */
/* loaded from: classes10.dex */
public final class C53938QjL {
    public R1V A00;
    public C53550QNp A01;
    public float[] A02;

    public static double A00(double d) {
        double dSin = Math.sin(AbstractC50866Og1.A01(d));
        return 0.5d - (Math.log((dSin + 1.0d) / (1.0d - dSin)) / 12.566370614359172d);
    }

    public static double A01(double d) {
        return (d + 180.0d) / 360.0d;
    }

    public static double A02(double d) {
        return ((Math.atan(Math.exp((1.0d - (d * 2.0d)) * 3.141592653589793d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d;
    }

    public double A03(float f) {
        AbstractC51389OsH abstractC51389OsH = this.A00.A0E;
        return f / (abstractC51389OsH.A0K * abstractC51389OsH.A0C);
    }

    public LatLng A04(float f, float f2) {
        A08(this.A02, f, f2);
        return new LatLng(A02(r2[1]), (r2[0] * 360.0d) - 180.0d);
    }

    public C53598QQw A05() {
        AbstractC51389OsH abstractC51389OsH = this.A00.A0E;
        LatLng latLngA04 = A04(r6.A06, abstractC51389OsH.A0E - r6.A05);
        LatLng latLngA042 = A04(abstractC51389OsH.A0G - r6.A07, abstractC51389OsH.A0E - r6.A05);
        LatLng latLngA043 = A04(r6.A06, r6.A08);
        LatLng latLngA044 = A04(abstractC51389OsH.A0G - r6.A07, r6.A08);
        JY1 jy1 = new JY1();
        jy1.A01(latLngA04);
        jy1.A01(latLngA043);
        jy1.A01(latLngA042);
        jy1.A01(latLngA044);
        LatLngBounds latLngBoundsA00 = jy1.A00();
        C53598QQw c53598QQw = new C53598QQw();
        c53598QQw.A02 = latLngA04;
        c53598QQw.A03 = latLngA042;
        c53598QQw.A00 = latLngA043;
        c53598QQw.A01 = latLngA044;
        c53598QQw.A04 = latLngBoundsA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53598QQw;
    }

    public final void A06(C53550QNp c53550QNp) {
        AbstractC51389OsH abstractC51389OsH = this.A00.A0E;
        double d = abstractC51389OsH.A03;
        double d2 = abstractC51389OsH.A01;
        c53550QNp.A03 = d - d2;
        c53550QNp.A00 = d + d2;
        double d3 = abstractC51389OsH.A02;
        double d4 = abstractC51389OsH.A00;
        double d5 = d3 - d4;
        c53550QNp.A01 = d5;
        double d6 = d3 + d4;
        c53550QNp.A02 = d6;
        if (d5 < 0.0d) {
            double dCeil = (int) Math.ceil(-d5);
            c53550QNp.A01 = d5 + dCeil;
            c53550QNp.A02 = d6 + dCeil;
        }
    }

    public void A07(float[] fArr, double d, double d2) {
        AbstractC51389OsH abstractC51389OsH = this.A00.A0E;
        double dCeil = abstractC51389OsH.A02;
        C53550QNp c53550QNp = this.A01;
        A06(c53550QNp);
        if (c53550QNp.A01 > dCeil || dCeil > c53550QNp.A02) {
            dCeil += (int) Math.ceil(r0 - dCeil);
        }
        float f = (float) (d2 - abstractC51389OsH.A03);
        float f2 = abstractC51389OsH.A0K;
        fArr[0] = ((float) (d - dCeil)) * f2;
        fArr[1] = f * f2;
        abstractC51389OsH.A0P.mapVectors(fArr);
        fArr[0] = fArr[0] + abstractC51389OsH.A04;
        fArr[1] = fArr[1] + abstractC51389OsH.A05;
    }

    public void A08(float[] fArr, float f, float f2) {
        AbstractC51389OsH abstractC51389OsH = this.A00.A0E;
        fArr[0] = f - abstractC51389OsH.A04;
        fArr[1] = f2 - abstractC51389OsH.A05;
        abstractC51389OsH.A0Q.mapVectors(fArr);
        double d = abstractC51389OsH.A02;
        double d2 = fArr[0];
        double d3 = abstractC51389OsH.A0K;
        double d4 = d + (d2 / d3);
        double d5 = abstractC51389OsH.A03 + (fArr[1] / d3);
        if (d4 > 1.0d) {
            d4 -= 1.0d;
        } else if (d4 < 0.0d) {
            d4 += 1.0d;
        }
        fArr[0] = (float) d4;
        fArr[1] = (float) d5;
    }
}
