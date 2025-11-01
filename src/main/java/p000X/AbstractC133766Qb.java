package p000X;

import android.graphics.Path;

/* renamed from: X.6Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC133766Qb {
    public static float A00(C7QW c7qw, float f, float f2, float f3, float f4) {
        float f5 = f2 - f;
        float f6 = (f3 - f) / f5;
        byte b = c7qw.A00;
        if (b == 0) {
            C158687cO c158687cO = c7qw.A01;
            C158687cO c158687cO2 = c7qw.A02;
            if (c158687cO != null && c158687cO2 != null) {
                float f7 = c158687cO.A00;
                float f8 = f7 * 3.0f;
                float f9 = ((c158687cO2.A00 - f7) * 3.0f) - f8;
                float f10 = (1.0f - f8) - f9;
                float f11 = c158687cO.A01;
                float f12 = f11 * 3.0f;
                float f13 = ((c158687cO2.A01 - f11) * 3.0f) - f12;
                float f14 = (1.0f - f12) - f13;
                float fMin = Math.min(0.005f, 1.0f / ((f5 * f4) * 200.0f));
                int i = 0;
                float f15 = f6;
                do {
                    float f16 = (((((f10 * f15) + f9) * f15) + f8) * f15) - f6;
                    if (Math.abs(f16) < fMin) {
                        break;
                    }
                    float f17 = (((f10 * 3.0f * f15) + (2.0f * f9)) * f15) + f8;
                    if (Math.abs(f17) < 1.0E-6d) {
                        break;
                    }
                    f15 -= f16 / f17;
                    i++;
                } while (i < 8);
                float f18 = 0.0f;
                if (f6 < 0.0f) {
                    f15 = 0.0f;
                } else {
                    f15 = 1.0f;
                    if (f6 <= 1.0f) {
                        float f19 = f6;
                        do {
                            float f20 = ((((f10 * f19) + f9) * f19) + f8) * f19;
                            if (Math.abs(f20 - f6) < fMin) {
                                break;
                            }
                            if (f6 > f20) {
                                f18 = f19;
                            } else {
                                f15 = f19;
                            }
                            f19 = ((f15 - f18) * 0.5f) + f18;
                        } while (f18 < f15);
                        f15 = f19;
                    }
                }
                return ((((f14 * f15) + f13) * f15) + f12) * f15;
            }
        } else if (b == 1) {
            return f6;
        }
        return 0.0f;
    }

    public static int A01(Path path, C158697cP c158697cP, float f, float f2, int i, int i2) {
        byte[] bArr = c158697cP.A02;
        float[] fArr = c158697cP.A03;
        byte b = bArr[i];
        if (b == 4) {
            path.close();
            return i2;
        }
        int i3 = i2 + 1;
        float f3 = fArr[i2] * f;
        int i4 = i3 + 1;
        float f4 = fArr[i3] * f2;
        if (b == 0) {
            path.moveTo(f3, f4);
        } else {
            if (b == 1) {
                path.lineTo(f3, f4);
                return i4;
            }
            if (b == 2) {
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                path.quadTo(fArr[i4] * f, fArr[i5] * f2, f3, f4);
                return i6;
            }
            if (b == 3) {
                int i7 = i4 + 1;
                float f5 = fArr[i4] * f;
                int i8 = i7 + 1;
                float f6 = fArr[i7] * f2;
                int i9 = i8 + 1;
                int i10 = i9 + 1;
                path.cubicTo(f5, f6, fArr[i8] * f, fArr[i9] * f2, f3, f4);
                return i10;
            }
        }
        return i4;
    }

    public static int A02(float[] fArr, float f, int i) {
        int i2 = 0;
        if (0 == i) {
            return 0;
        }
        int i3 = i - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            float f2 = fArr[i4];
            if (f2 >= f) {
                if (f2 <= f) {
                    int iFloatToIntBits = Float.floatToIntBits(f2);
                    int iFloatToIntBits2 = Float.floatToIntBits(f);
                    if (iFloatToIntBits == iFloatToIntBits2) {
                        return i4;
                    }
                    if (iFloatToIntBits < iFloatToIntBits2) {
                    }
                }
                i3 = i4 - 1;
            }
            i2 = i4 + 1;
        }
        return -(i2 + 1);
    }

    public static Path A03(Path path, C7JD c7jd, C158697cP c158697cP, C158697cP c158697cP2, float f, float f2, float f3, float f4) {
        if (c158697cP == null || path == null || path.isEmpty()) {
            C158697cP c158697cP3 = (C158697cP) AbstractC133756Qa.A00(c158697cP, c158697cP2, c7jd, f, f2);
            if (c158697cP3 == null) {
                return null;
            }
            if (path == null) {
                path = new Path();
            } else if (!path.isEmpty()) {
                path.reset();
            }
            int iA01 = 0;
            for (int i = 0; i < c158697cP3.A00; i++) {
                iA01 = A01(path, c158697cP3, f3, f4, i, iA01);
            }
        }
        return path;
    }
}
