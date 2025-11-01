package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class TYO implements U7H {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public TYO(float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
        if (Float.isNaN(f) || Float.isNaN(0.0f) || Float.isNaN(f2) || Float.isNaN(1.0f)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ");
            sbA0k.append(f);
            sbA0k.append(", ");
            sbA0k.append(0.0f);
            sbA0k.append(", ");
            sbA0k.append(f2);
            sbA0k.append(", ");
            sbA0k.append(1.0f);
            throw AnonymousClass001.A0L(AnonymousClass001.A0g(sbA0k, '.'));
        }
        float[] fArr = new float[5];
        float f3 = (0.0f - 0.0f) * 3.0f;
        float f4 = (1.0f - 0.0f) * 3.0f;
        float f5 = (1.0f - 1.0f) * 3.0f;
        double d = f3;
        double d2 = f4;
        double d3 = f5;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        int iA00 = 0;
        if (d5 != 0.0d) {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iA002 = A00(fArr, (float) ((-(d6 + d7)) / d5), 0);
            iA00 = iA002 + A00(fArr, (float) ((d6 - d7) / d5), iA002);
            if (iA00 > 1) {
                float f6 = fArr[0];
                float f7 = fArr[1];
                if (f6 > f7) {
                    fArr[0] = f7;
                    fArr[1] = f6;
                } else if (f6 == f7) {
                    iA00--;
                }
            }
        } else if (d2 != d3) {
            iA00 = A00(fArr, (float) ((d4 - d3) / (d4 - (d3 * 2.0d))), 0);
        }
        float f8 = (f4 - f3) * 2.0f;
        int iA003 = iA00 + A00(fArr, (-f8) / (((f5 - f4) * 2.0f) - f8), iA00);
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i = 0; i < iA003; i++) {
            float f9 = fArr[i];
            float f10 = (((((((1.0f + ((0.0f - 1.0f) * 3.0f)) - 0.0f) * f9) + (((1.0f - (2.0f * 0.0f)) + 0.0f) * 3.0f)) * f9) + f3) * f9) + 0.0f;
            fMin = Math.min(fMin, f10);
            fMax = Math.max(fMax, f10);
        }
        long jA0H = (AbstractC56224RyX.A0H(fMax) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(fMin) << 32);
        this.A03 = AbstractC36439HSu.A01(jA0H);
        this.A02 = AbstractC56224RyX.A04(jA0H, KeyPairVersion.UINT32MAX);
    }

    public static final int A00(float[] fArr, float f, int i) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = f;
            if (f > 1.0f) {
                f2 = 1.0f;
            }
        }
        if (AbstractC165607oQ.A01(f2, f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4 A[PHI: r18
      0x00c4: PHI (r18v1 float) = (r18v0 float), (r18v2 float) binds: [B:15:0x0074, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ec  */
    @Override // p000X.U7H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float DFW(float f) {
        double dA00;
        float f2;
        float f3;
        double d;
        float f4 = f;
        if (f > 0.0f && f < 1.0f) {
            float fMax = Math.max(f4, 1.1920929E-7f);
            float f5 = this.A00;
            float f6 = f5 - fMax;
            float f7 = this.A01;
            double d2 = 0.0f - fMax;
            double d3 = ((d2 - (f6 * 2.0d)) + (f7 - fMax)) * 3.0d;
            double d4 = (f6 - r2) * 3.0d;
            double d5 = (-r2) + ((f6 - r15) * 3.0d) + (1.0f - fMax);
            float f8 = 0.0f;
            float f9 = Float.NaN;
            if (Math.abs(d5 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d3 - 0.0d) < 1.0E-7d) {
                    if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
                        d = (-d2) / d4;
                    }
                    if (Float.isNaN(f9)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("The cubic curve with parameters (");
                        sbA0k.append(f5);
                        sbA0k.append(", ");
                        sbA0k.append(0.0f);
                        sbA0k.append(", ");
                        sbA0k.append(f7);
                        sbA0k.append(", ");
                        sbA0k.append(1.0f);
                        sbA0k.append(") has no solution at ");
                        sbA0k.append(f4);
                        throw AnonymousClass001.A0L(sbA0k.toString());
                    }
                    f4 = ((((((0.0f - 1.0f) + 0.33333334f) * f9) + (1.0f - (2.0f * 0.0f))) * f9) + 0.0f) * 3.0f * f9;
                    float f10 = this.A03;
                    float f11 = this.A02;
                    if (f4 < f10) {
                        f4 = f10;
                    }
                    if (f4 > f11) {
                        return f11;
                    }
                } else {
                    double dSqrt = Math.sqrt((d4 * d4) - ((4.0d * d3) * d2));
                    double d6 = d3 * 2.0d;
                    float f12 = (float) ((dSqrt - d4) / d6);
                    f2 = 0.0f;
                    if (f12 >= 0.0f) {
                        f2 = f12;
                        if (f12 > 1.0f) {
                            f2 = 1.0f;
                        }
                    }
                    if (AbstractC165607oQ.A01(f2, f12) > 1.05E-6f) {
                        f2 = Float.NaN;
                    }
                    if (Float.isNaN(f2)) {
                        d = ((-d4) - dSqrt) / d6;
                    }
                    f9 = f2;
                    if (Float.isNaN(f9)) {
                    }
                }
                f3 = (float) d;
                if (f3 >= 0.0f) {
                    f8 = f3;
                    float f13 = f3 <= 1.0f ? f8 : 1.0f;
                    if (AbstractC165607oQ.A01(f13, f3) <= 1.05E-6f) {
                        f9 = f13;
                    }
                    if (Float.isNaN(f9)) {
                    }
                }
            } else {
                double d7 = d3 / d5;
                double d8 = d4 / d5;
                double d9 = ((d8 * 3.0d) - (d7 * d7)) / 9.0d;
                double d10 = (((((2.0d * d7) * d7) * d7) - ((9.0d * d7) * d8)) + ((d2 / d5) * 27.0d)) / 54.0d;
                double d11 = d9 * d9 * d9;
                double d12 = (d10 * d10) + d11;
                double d13 = d7 / 3.0d;
                if (d12 < 0.0d) {
                    double dSqrt2 = Math.sqrt(-d11);
                    double d14 = (-d10) / dSqrt2;
                    if (d14 < -1.0d) {
                        d14 = -1.0d;
                    } else if (d14 > 1.0d) {
                        d14 = 1.0d;
                    }
                    double dAcos = Math.acos(d14);
                    double dA002 = AbstractC57433SnC.A00((float) dSqrt2) * 2.0f;
                    float fCos = (float) ((dA002 * Math.cos(dAcos / 3.0d)) - d13);
                    float f14 = 0.0f;
                    if (fCos >= 0.0f) {
                        f14 = fCos;
                        if (fCos > 1.0f) {
                            f14 = 1.0f;
                        }
                    }
                    if (AbstractC165607oQ.A01(f14, fCos) > 1.05E-6f) {
                        f14 = Float.NaN;
                    }
                    if (Float.isNaN(f14)) {
                        float fCos2 = (float) ((dA002 * Math.cos((6.283185307179586d + dAcos) / 3.0d)) - d13);
                        f14 = 0.0f;
                        if (fCos2 >= 0.0f) {
                            f14 = fCos2;
                            if (fCos2 > 1.0f) {
                                f14 = 1.0f;
                            }
                        }
                        if (AbstractC165607oQ.A01(f14, fCos2) > 1.05E-6f) {
                            f14 = Float.NaN;
                        }
                        if (Float.isNaN(f14)) {
                            dA00 = dA002 * Math.cos((dAcos + 12.566370614359172d) / 3.0d);
                        }
                    }
                    f9 = f14;
                    if (Float.isNaN(f9)) {
                    }
                } else if (d12 == 0.0d) {
                    float f15 = -AbstractC57433SnC.A00((float) d10);
                    float f16 = (float) d13;
                    float f17 = (2.0f * f15) - f16;
                    f2 = 0.0f;
                    if (f17 >= 0.0f) {
                        f2 = f17;
                        if (f17 > 1.0f) {
                            f2 = 1.0f;
                        }
                    }
                    if (AbstractC165607oQ.A01(f2, f17) > 1.05E-6f) {
                        f2 = Float.NaN;
                    }
                    if (Float.isNaN(f2)) {
                        f3 = (-f15) - f16;
                        if (f3 >= 0.0f) {
                        }
                    }
                    f9 = f2;
                    if (Float.isNaN(f9)) {
                    }
                } else {
                    double dSqrt3 = Math.sqrt(d12);
                    dA00 = AbstractC57433SnC.A00((float) ((-d10) + dSqrt3)) - AbstractC57433SnC.A00((float) (d10 + dSqrt3));
                }
                d = dA00 - d13;
                f3 = (float) d;
                if (f3 >= 0.0f) {
                }
            }
        }
        return f4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TYO)) {
            return false;
        }
        TYO tyo = (TYO) obj;
        return this.A00 == tyo.A00 && this.A01 == tyo.A01;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), 0.0f), this.A01), 1.0f);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CubicBezierEasing(a=");
        sbA0k.append(this.A00);
        sbA0k.append(", b=");
        sbA0k.append(0.0f);
        sbA0k.append(", c=");
        sbA0k.append(this.A01);
        sbA0k.append(", d=");
        sbA0k.append(1.0f);
        return C18P.A0o(sbA0k);
    }
}
