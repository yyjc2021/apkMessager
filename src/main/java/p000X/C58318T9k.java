package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.T9k, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58318T9k {
    public final C57280SkE[][] A00;

    public C58318T9k(float[] fArr, int[] iArr, float[][] fArr2) {
        boolean z;
        float f;
        int i;
        float f2;
        int length = fArr.length - 1;
        C57280SkE[][] c57280SkEArr = new C57280SkE[length][];
        char c = 1;
        char c2 = 1;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                c2 = 3;
            } else if (i3 == 1) {
                c = 1;
                c2 = 1;
            } else if (i3 == 2) {
                c = 2;
                c2 = 2;
            } else if (i3 == 3) {
                c = c == 1 ? (char) 2 : (char) 1;
                c2 = c;
            } else if (i3 == 4) {
                c2 = 4;
            } else if (i3 == 5) {
                c2 = 5;
            }
            float[] fArr3 = fArr2[i2];
            int i4 = i2 + 1;
            float[] fArr4 = fArr2[i4];
            float f3 = fArr[i2];
            float f4 = fArr[i4];
            int length2 = fArr3.length;
            int i5 = (length2 / 2) + (length2 % 2);
            C57280SkE[] c57280SkEArr2 = new C57280SkE[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = i6 * 2;
                float f5 = fArr3[i7];
                int i8 = i7 + 1;
                float f6 = fArr3[i8];
                float f7 = fArr4[i7];
                float f8 = fArr4[i8];
                C57280SkE c57280SkE = new C57280SkE();
                c57280SkE.A07 = f3;
                c57280SkE.A08 = f4;
                c57280SkE.A0C = f5;
                c57280SkE.A0E = f6;
                c57280SkE.A0D = f7;
                c57280SkE.A0F = f8;
                float f9 = f7 - f5;
                float f10 = f8 - f6;
                boolean z2 = true;
                if (c2 == 1 || (c2 == 4 ? f10 > 0.0f : !(c2 != 5 || f10 >= 0.0f))) {
                    z = true;
                    f = -1.0f;
                } else {
                    z = false;
                    f = 1.0f;
                }
                c57280SkE.A0B = f;
                float f11 = 1.0f / (f4 - f3);
                c57280SkE.A06 = f11;
                float[] fArr5 = new float[101];
                c57280SkE.A0H = fArr5;
                if (c2 == 3 || Math.abs(f9) < 0.001f || Math.abs(f10) < 0.001f) {
                    float fHypot = (float) Math.hypot(f10, f9);
                    c57280SkE.A00 = fHypot;
                    c57280SkE.A01 = fHypot * f11;
                    c57280SkE.A04 = f9 * f11;
                    c57280SkE.A05 = f10 * f11;
                    c57280SkE.A02 = Float.NaN;
                    c57280SkE.A03 = Float.NaN;
                } else {
                    c57280SkE.A02 = f9 * f;
                    c57280SkE.A03 = f10 * (-f);
                    c57280SkE.A04 = z ? f7 : f5;
                    c57280SkE.A05 = z ? f6 : f8;
                    float f12 = f6 - f8;
                    float[] fArr6 = AbstractC57740SuO.A00;
                    float f13 = f12;
                    int i9 = 1;
                    float fHypot2 = 0.0f;
                    float f14 = 0.0f;
                    while (true) {
                        double radians = (float) Math.toRadians((i9 * 90.0d) / 90.0d);
                        float fSin = ((float) Math.sin(radians)) * f9;
                        float fCos = ((float) Math.cos(radians)) * f12;
                        fHypot2 += (float) Math.hypot(fSin - f14, fCos - f13);
                        fArr6[i9] = fHypot2;
                        if (i9 == 90) {
                            break;
                        }
                        i9++;
                        f13 = fCos;
                        f14 = fSin;
                    }
                    c57280SkE.A00 = fHypot2;
                    int i10 = 1;
                    do {
                        fArr6[i10] = fArr6[i10] / fHypot2;
                        i = i10;
                        i10++;
                    } while (i != 90);
                    int i11 = 0;
                    do {
                        float f15 = i11 / 100.0f;
                        int iBinarySearch = Arrays.binarySearch(fArr6, 0, 91, f15);
                        if (iBinarySearch >= 0) {
                            f2 = iBinarySearch;
                        } else if (iBinarySearch == -1) {
                            fArr5[i11] = 0.0f;
                            i11++;
                        } else {
                            int i12 = -iBinarySearch;
                            int i13 = i12 - 2;
                            float f16 = fArr6[i13];
                            f2 = i13 + ((f15 - f16) / (fArr6[i12 - 1] - f16));
                        }
                        fArr5[i11] = f2 / 90.0f;
                        i11++;
                    } while (i11 < 101);
                    c57280SkE.A01 = c57280SkE.A00 * f11;
                    z2 = false;
                }
                c57280SkE.A0G = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c57280SkEArr2[i6] = c57280SkE;
            }
            c57280SkEArr[i2] = c57280SkEArr2;
        }
        this.A00 = c57280SkEArr;
    }
}
