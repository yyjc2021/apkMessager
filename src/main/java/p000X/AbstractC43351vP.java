package p000X;

import android.graphics.Color;

/* renamed from: X.1vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC43351vP {
    public static final ThreadLocal A00 = new ThreadLocal();

    public static double A00(int i) {
        ThreadLocal threadLocal = A00;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (dArr.length != 3) {
            throw AnonymousClass001.A0L("outXyz must have a length of 3.");
        }
        double d = iRed / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = iGreen / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = iBlue / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
        return dArr[1] / 100.0d;
    }

    public static double A01(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            throw AbstractC10760Rg.A04("background can not be translucent: #", Integer.toHexString(i2));
        }
        if (Color.alpha(i) < 255) {
            i = A05(i, i2);
        }
        double dA00 = A00(i) + 0.05d;
        double dA002 = A00(i2) + 0.05d;
        return Math.max(dA00, dA002) / Math.min(dA00, dA002);
    }

    public static int A02(double d, double d2, double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / 100.0d;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / 100.0d;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / 100.0d;
        double dPow = d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d;
        double dPow2 = d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d;
        double dPow3 = d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound >= 0 ? Math.min(iRound, 255) : 0;
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 >= 0 ? Math.min(iRound2, 255) : 0;
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, 255) : 0);
    }

    public static int A03(float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(0) * f2) + (Color.alpha(-16777216) * f)), (int) ((Color.red(0) * f2) + (Color.red(-16777216) * f)), (int) ((Color.green(0) * f2) + (Color.green(-16777216) * f)), (int) ((Color.blue(0) * f2) + (Color.blue(-16777216) * f)));
    }

    public static int A04(float f, int i, int i2) {
        if (Color.alpha(i2) != 255) {
            throw AbstractC10760Rg.A04("background can not be translucent: #", Integer.toHexString(i2));
        }
        double d = f;
        if (A01(A06(i, 255), i2) < d) {
            return -1;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 255;
        do {
            int i6 = (i4 + i5) / 2;
            if (A01(A06(i, i6), i2) < d) {
                i4 = i6;
            } else {
                i5 = i6;
            }
            i3++;
            if (i3 > 10) {
                return i5;
            }
        } while (i5 - i4 > 1);
        return i5;
    }

    public static int A05(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int i3 = 255 - iAlpha2;
        int i4 = 255 - (((255 - iAlpha) * i3) / 255);
        return Color.argb(i4, i4 == 0 ? 0 : (((Color.red(i) * 255) * iAlpha2) + ((Color.red(i2) * iAlpha) * i3)) / (i4 * 255), i4 == 0 ? 0 : (((Color.green(i) * 255) * iAlpha2) + ((Color.green(i2) * iAlpha) * i3)) / (i4 * 255), i4 == 0 ? 0 : (((Color.blue(i) * 255) * iAlpha2) + ((Color.blue(i2) * iAlpha) * i3)) / (i4 * 255));
    }

    public static int A06(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw AnonymousClass001.A0L("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i2 << 24);
    }

    public static int A07(float[] fArr) {
        int iRound;
        float f;
        int iRound2;
        float f2;
        float f3;
        float f4;
        float f5;
        int iRound3;
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[2];
        float fAbs = (1.0f - Math.abs((f8 * 2.0f) - 1.0f)) * f7;
        float f9 = f8 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f6 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f6) / 60) {
            case 0:
                iRound = Math.round((fAbs + f9) * 255.0f);
                f = fAbs2 + f9;
                iRound2 = Math.round(f * 255.0f);
                f2 = f9 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            case 1:
                iRound = Math.round((fAbs2 + f9) * 255.0f);
                f = fAbs + f9;
                iRound2 = Math.round(f * 255.0f);
                f2 = f9 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            case 2:
                iRound = Math.round(f9 * 255.0f);
                f3 = (fAbs + f9) * 255.0f;
                iRound2 = Math.round(f3);
                f5 = fAbs2 + f9;
                f2 = f5 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            case 3:
                iRound = Math.round(f9 * 255.0f);
                f4 = (fAbs2 + f9) * 255.0f;
                iRound2 = Math.round(f4);
                f5 = fAbs + f9;
                f2 = f5 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            case 4:
                iRound = Math.round((fAbs2 + f9) * 255.0f);
                f4 = f9 * 255.0f;
                iRound2 = Math.round(f4);
                f5 = fAbs + f9;
                f2 = f5 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            case 5:
            case 6:
                iRound = Math.round((fAbs + f9) * 255.0f);
                f3 = f9 * 255.0f;
                iRound2 = Math.round(f3);
                f5 = fAbs2 + f9;
                f2 = f5 * 255.0f;
                iRound3 = Math.round(f2);
                break;
            default:
                iRound3 = 0;
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return Color.rgb(iRound >= 0 ? Math.min(iRound, 255) : 0, iRound2 >= 0 ? Math.min(iRound2, 255) : 0, iRound3 >= 0 ? Math.min(iRound3, 255) : 0);
    }

    public static void A08(int i, int i2, int i3, float[] fArr) {
        float f;
        float fAbs;
        float f2 = i / 255.0f;
        float f3 = i2 / 255.0f;
        float f4 = i3 / 255.0f;
        float fMax = Math.max(f2, Math.max(f3, f4));
        float fMin = Math.min(f2, Math.min(f3, f4));
        float f5 = fMax - fMin;
        float f6 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f = 0.0f;
            fAbs = 0.0f;
        } else {
            f = fMax == f2 ? ((f3 - f4) / f5) % 6.0f : fMax == f3 ? ((f4 - f2) / f5) + 2.0f : 4.0f + ((f2 - f3) / f5);
            fAbs = f5 / (1.0f - Math.abs((2.0f * f6) - 1.0f));
        }
        float f7 = (f * 60.0f) % 360.0f;
        if (f7 < 0.0f) {
            f7 += 360.0f;
        }
        fArr[0] = f7 >= 0.0f ? Math.min(f7, 360.0f) : 0.0f;
        fArr[1] = fAbs >= 0.0f ? Math.min(fAbs, 1.0f) : 0.0f;
        fArr[2] = f6 >= 0.0f ? Math.min(f6, 1.0f) : 0.0f;
    }

    public static void A09(int i, float[] fArr) {
        A08(Color.red(i), Color.green(i), Color.blue(i), fArr);
    }
}
