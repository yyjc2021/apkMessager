package p000X;

import com.google.common.base.Preconditions;
import java.math.RoundingMode;

/* renamed from: X.7aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157647aN {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r3 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if ((r3 * r3) > 2.0d) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        return r5 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(RoundingMode x, double mode) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (mode > 0.0d) {
            z = Math.getExponent(mode) <= 1023;
        }
        Preconditions.checkArgument(z, "x must be positive and finite");
        int exponent = Math.getExponent(mode);
        if (exponent < -1022) {
            return A00(x, mode * 4.503599627370496E15d) - 52;
        }
        switch (C7WM.A00[x.ordinal()]) {
            case 1:
                if (!A01(mode)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                return exponent;
            case 2:
                return exponent;
            case 3:
                z2 = !A01(mode);
                break;
            case 4:
                if (exponent < 0) {
                    z3 = true;
                }
                z2 = z3 & (!A01(mode));
                break;
            case 5:
                if (exponent >= 0) {
                }
                z2 = z3 & (!A01(mode));
                break;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(mode) & 4503599627370495L) | 4607182418800017408L);
                break;
            default:
                throw new AssertionError();
        }
    }

    public static boolean A01(double x) {
        if (x <= 0.0d || Math.getExponent(x) > 1023) {
            return false;
        }
        long jA00 = AbstractC156477Vh.A00(x);
        return (jA00 & (jA00 - 1)) == 0;
    }
}
