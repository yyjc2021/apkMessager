package p000X;

import java.math.RoundingMode;

/* renamed from: X.1Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC29171Hy {
    public static int A00(int a, int b) {
        long j = a + b;
        int i = (int) j;
        AbstractC69143En.A00(AnonymousClass001.A1O((j > i ? 1 : (j == i ? 0 : -1))), "checkedAdd", a, b);
        return i;
    }

    public static int A01(RoundingMode x, int mode) {
        if (mode <= 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0G(mode, "x", " (", ") must be > 0"));
        }
        switch (C1IP.A00[x.ordinal()]) {
            case 1:
                if (((mode - 1) & mode) != 0) {
                    throw new ArithmeticException(AbstractC93724aA.A00(94));
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(mode - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(mode);
                return (31 - iNumberOfLeadingZeros) + ((((((-1257966797) >>> iNumberOfLeadingZeros) - mode) ^ (-1)) ^ (-1)) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(mode);
    }

    public static int A02(RoundingMode p, int q, int mode) {
        if (mode == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i = q / mode;
        int i2 = q - (mode * i);
        if (i2 == 0) {
            return i;
        }
        int i3 = ((q ^ mode) >> 31) | 1;
        switch (C1IP.A00[p.ordinal()]) {
            case 1:
                throw new ArithmeticException(AbstractC93724aA.A00(94));
            case 2:
                return i;
            case 3:
                if (i3 >= 0) {
                    return i;
                }
                break;
            case 4:
                break;
            case 5:
                if (i3 <= 0) {
                    return i;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i2);
                int iAbs2 = iAbs - (Math.abs(mode) - iAbs);
                if (iAbs2 == 0 || iAbs2 <= 0) {
                    return i;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i + i3;
    }
}
