package p000X;

/* loaded from: classes10.dex */
public class QZ8 {
    public static final double A00(double d, double d2) {
        return (2.0d / (Math.exp((d2 * (-1.0d)) * d) + 1.0d)) - 1.0d;
    }

    public final C53445QHr A01(C52718PsA c52718PsA, C53718QYz c53718QYz) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = c53718QYz.A02;
        if (i7 > 1 && (i = c53718QYz.A03) > 1 && (i2 = c53718QYz.A00) > 1 && (i3 = c53718QYz.A01) > 1 && (i4 = c53718QYz.A04) > 1 && (i5 = c53718QYz.A05) > 1 && (i6 = c53718QYz.A06) > 1 && c52718PsA != null) {
            if (i7 >= i) {
                i7 = i;
            }
            if (i5 >= i6) {
                i5 = i6;
            }
            double d = i7;
            double d2 = i4;
            double dLog = c52718PsA.A0B + (c52718PsA.A09 * Math.log(d)) + (c52718PsA.A00 * Math.log(50.0d)) + (c52718PsA.A0A * Math.log(d2)) + (c52718PsA.A05 * Math.log(15000.0d)) + (c52718PsA.A06 * Math.log(1800.0d)) + (c52718PsA.A01 * Math.log(i3)) + (c52718PsA.A08 * ((d * 1.0d) / i5)) + (c52718PsA.A07 * ((i2 * 1.0d) / d2)) + (c53718QYz.A0A ? c52718PsA.A04 : 0.0d) + (c53718QYz.A07 ? c52718PsA.A02 : 0.0d) + ((c53718QYz.A09 || c53718QYz.A08) ? c52718PsA.A03 : 0.0d);
            if (dLog > 10.0d && dLog < 100.0d && !Double.isNaN(dLog)) {
                return new C53445QHr(this, dLog);
            }
        }
        return new C53445QHr(this, -1.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C53445QHr A02(C52716Ps8 c52716Ps8, QXG qxg) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        double dPow = -1.0d;
        int i8 = qxg.A02;
        if (i8 <= 1 || (i = qxg.A03) <= 1 || (i2 = qxg.A00) <= 1 || (i3 = qxg.A01) <= 1 || (i4 = qxg.A04) <= 1 || (i5 = qxg.A06) <= 1 || (i6 = qxg.A07) <= 1 || (i7 = qxg.A05) <= 1) {
            dPow = -1.0d;
        } else if (c52716Ps8 != null) {
            if (i8 >= i) {
                i8 = i;
            }
            if (i5 >= i6) {
                i5 = i6;
            }
            double dA00 = A00(i8 * 1.0d, 0.004166666666666667d);
            double d = i5;
            double dA002 = A00(d * 1.0d, 0.004166666666666667d);
            double d2 = i2 * 1.0d;
            double d3 = i4;
            double dA003 = A00(Math.min(d2, d3 * 3.0d) * 1.0d, 2.5E-7d);
            double dA004 = A00((A00(d3 * 1.0d, 2.0E-7d) / A00(d2, 2.0E-7d)) * 1.0d, 2.0d);
            double d4 = 0.98d;
            if (i5 < 1080) {
                d4 = 1.0d - (((1.0d - 0.98d) * d) / 1080.0d);
                if (d4 >= 1.0d) {
                    d4 = 0.999d;
                }
            }
            double d5 = c52716Ps8.A09;
            dPow = c52716Ps8.A08 + (dA00 * c52716Ps8.A03) + (dA002 * c52716Ps8.A07) + (dA003 * c52716Ps8.A01) + (i3 * c52716Ps8.A02) + (i7 * c52716Ps8.A06) + (((Math.pow(d4, d5) - 1.0d) / d5) * c52716Ps8.A0A * c52716Ps8.A05) + (dA004 * c52716Ps8.A04) + (qxg.A08 ? c52716Ps8.A00 : 0.0d);
            if (dPow <= 10.0d || dPow >= 100.0d) {
            }
        }
        return new C53445QHr(this, dPow);
    }
}
