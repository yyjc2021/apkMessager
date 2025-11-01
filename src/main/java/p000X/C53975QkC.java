package p000X;

/* renamed from: X.QkC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53975QkC {
    private final float A00(double d, float f) {
        if (f < 0.5d) {
            return f * ((float) Math.pow((float) (r4 * 2.0d), d - 1.0d));
        }
        double dPow = Math.pow(2.0d, d - 1.0d);
        return (float) ((A01(d, f) * dPow) - (dPow - 1.0d));
    }

    private final float A01(double d, float f) {
        return (float) (1.0d - ((float) Math.pow(1.0f - f, d)));
    }

    public static final float A02(float f) {
        float f2;
        float f3;
        if (f < 1.0f / 2.75f) {
            return 7.5625f * f * f;
        }
        if (f < 2.0f / 2.75f) {
            f2 = (f - (1.5f / 2.75f)) * 7.5625f * f;
            f3 = 0.75f;
        } else if (f < 2.5f / 2.75f) {
            f2 = (f - (2.25f / 2.75f)) * 7.5625f * f;
            f3 = 0.9375f;
        } else {
            f2 = (f - (2.625f / 2.75f)) * 7.5625f * f;
            f3 = 0.984375f;
        }
        return f3 + f2;
    }

    public final float A03(Integer num, float f) {
        double dSqrt;
        double dPow;
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                dSqrt = 1.0d - Math.cos((f * 3.141592653589793d) / 2.0d);
                return (float) dSqrt;
            case 1:
            case 28:
                dSqrt = Math.pow(f, 2.0d);
                return (float) dSqrt;
            case 2:
                dSqrt = Math.pow(f, 3.0d);
                return (float) dSqrt;
            case 3:
                dSqrt = Math.pow(f, 4.0d);
                return (float) dSqrt;
            case 4:
                dSqrt = Math.pow(f, 5.0d);
                return (float) dSqrt;
            case 5:
                if (f == 0.0f) {
                    return 0.0f;
                }
                dSqrt = Math.pow(2.0d, (f * 10.0d) - 10.0d);
                return (float) dSqrt;
            case 6:
                dSqrt = 1.0d - Math.sqrt(1.0d - (f * f));
                return (float) dSqrt;
            case 7:
                return 1.0f - A02(1.0f - f);
            case 8:
                dSqrt = Math.sin((f * 3.141592653589793d) / 2.0d);
                return (float) dSqrt;
            case 9:
            case 29:
                return A01(2.0d, f);
            case 10:
                return A01(3.0d, f);
            case 11:
                return A01(4.0d, f);
            case 12:
                return A01(5.0d, f);
            case 13:
                if (f == 1.0f) {
                    return 1.0f;
                }
                dSqrt = 1.0d - Math.pow(2.0d, f * (-10.0d));
                return (float) dSqrt;
            case 14:
                double d = f - 1.0d;
                dSqrt = Math.sqrt(1.0d - (d * d));
                return (float) dSqrt;
            case 15:
                return A02(f);
            case 16:
                dSqrt = (-(Math.cos(f * 3.141592653589793d) - 1.0d)) / 2.0d;
                return (float) dSqrt;
            case 17:
            case 30:
                return A00(2.0d, f);
            case 18:
                return A00(3.0d, f);
            case 19:
                return A00(4.0d, f);
            case 20:
                return A00(5.0d, f);
            case 21:
                if (f == 0.0f) {
                    return 0.0f;
                }
                if (f == 1.0f) {
                    return 1.0f;
                }
                dPow = f < 0.5f ? Math.pow(2.0d, (f * 20.0d) - 10.0d) : 2.0d - Math.pow(2.0d, (f * (-20.0d)) + 10.0d);
                dSqrt = dPow / 2.0d;
                return (float) dSqrt;
            case 22:
                double d2 = f;
                if (d2 < 0.5d) {
                    double d3 = d2 * 2.0d;
                    dPow = 1.0d - Math.sqrt(1.0d - (d3 * d3));
                } else {
                    double d4 = (d2 * (-2.0d)) + 2.0d;
                    dPow = 1.0d + Math.sqrt(1.0d - (d4 * d4));
                }
                dSqrt = dPow / 2.0d;
                return (float) dSqrt;
            case 23:
                float f2 = f * 2.0f;
                return (f < 0.5f ? 1.0f - A02(1.0f - f2) : 1.0f + A02(f2 - 1.0f)) / 2.0f;
            case 24:
                return f;
            case 25:
            default:
                return 0.0f;
            case 26:
                double d5 = f;
                if (d5 > 0.5d) {
                    d5 = 1.0d - d5;
                }
                dSqrt = d5 * 2.0d;
                return (float) dSqrt;
            case 27:
                double d6 = f;
                if (d6 < 0.25d) {
                    dSqrt = 0.0d;
                } else {
                    dSqrt = 1.0d * (d6 < 0.5d ? 0.33d : d6 < 0.75d ? 0.66d : 1.0d);
                }
                return (float) dSqrt;
        }
    }
}
