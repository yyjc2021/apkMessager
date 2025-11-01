package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import java.util.Arrays;

/* renamed from: X.Qmd */
/* loaded from: classes10.dex */
public final class C54032Qmd {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    public C54032Qmd(float f, float f2, int i, int i2, int i3) {
        this.A0H = i;
        this.A0G = i2;
        this.A0F = f;
        this.A0D = f2;
        this.A0E = i / i3;
        this.A0K = i / 400;
        int i4 = i / 65;
        this.A0I = i4;
        int i5 = i4 * 2;
        this.A0J = i5;
        this.A0L = new short[i5];
        int i6 = i5 * i2;
        this.A0A = new short[i6];
        this.A0B = new short[i6];
        this.A0C = new short[i6];
    }

    private int A00(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.A0G;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iA0D = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iA0D += AbstractC36435HSq.A0D(sArr[i4 + i9], sArr[i4 + i2 + i9]);
            }
            if (iA0D * i7 < i6 * i2) {
                i7 = i2;
                i6 = iA0D;
            }
            if (iA0D * i5 > i8 * i2) {
                i5 = i2;
                i8 = iA0D;
            }
            i2++;
        }
        this.A02 = i6 / i7;
        this.A01 = i8 / i5;
        return i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C54032Qmd c54032Qmd) {
        int iA00;
        int i;
        int i2;
        int i3;
        int iMin;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = c54032Qmd.A05;
        float f = c54032Qmd.A0F;
        float f2 = c54032Qmd.A0D;
        float f3 = f / f2;
        float f4 = c54032Qmd.A0E * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            int i10 = c54032Qmd.A00;
            int i11 = c54032Qmd.A0J;
            if (i10 >= i11) {
                int i12 = 0;
                do {
                    int i13 = c54032Qmd.A09;
                    if (i13 > 0) {
                        iMin = Math.min(i11, i13);
                        c54032Qmd.A02(c54032Qmd.A0A, i12, iMin);
                        c54032Qmd.A09 -= iMin;
                    } else {
                        short[] sArr = c54032Qmd.A0A;
                        int i14 = c54032Qmd.A0H;
                        int i15 = i14 > 4000 ? i14 / ProcessErrorMonitorANRDetector.START_DELAY_MS : 1;
                        int i16 = c54032Qmd.A0G;
                        if (i16 == 1 && i15 == 1) {
                            i = c54032Qmd.A0K;
                            i2 = c54032Qmd.A0I;
                        } else {
                            c54032Qmd.A03(sArr, i12, i15);
                            short[] sArr2 = c54032Qmd.A0L;
                            int i17 = c54032Qmd.A0K;
                            int i18 = c54032Qmd.A0I;
                            iA00 = c54032Qmd.A00(sArr2, 0, i17 / i15, i18 / i15);
                            if (i15 != 1) {
                                int i19 = iA00 * i15;
                                int i20 = i15 * 4;
                                i = i19 - i20;
                                i2 = i19 + i20;
                                if (i < i17) {
                                    i = i17;
                                }
                                if (i2 > i18) {
                                    i2 = i18;
                                }
                                if (i16 != 1) {
                                    c54032Qmd.A03(sArr, i12, 1);
                                    iA00 = c54032Qmd.A00(sArr2, 0, i, i2);
                                }
                            }
                            i3 = c54032Qmd.A02;
                            int i21 = c54032Qmd.A01;
                            if (i3 != 0 || (iMin = c54032Qmd.A08) == 0 || i21 > i3 * 3 || i3 * 2 <= c54032Qmd.A07 * 3) {
                                iMin = iA00;
                            }
                            c54032Qmd.A07 = i3;
                            c54032Qmd.A08 = iA00;
                            int i22 = iMin;
                            if (d <= 1.0d) {
                                float f5 = iMin;
                                if (f3 >= 2.0f) {
                                    iMin = (int) (f5 / (f3 - 1.0f));
                                } else {
                                    c54032Qmd.A09 = (int) ((f5 * (2.0f - f3)) / (f3 - 1.0f));
                                }
                                short[] sArrA04 = A04(c54032Qmd, c54032Qmd.A0B, c54032Qmd.A05, iMin);
                                c54032Qmd.A0B = sArrA04;
                                int i23 = c54032Qmd.A05;
                                int i24 = i12 + i22;
                                for (int i25 = 0; i25 < i16; i25++) {
                                    int i26 = (i23 * i16) + i25;
                                    int i27 = (i24 * i16) + i25;
                                    int i28 = (i12 * i16) + i25;
                                    for (int i29 = 0; i29 < iMin; i29++) {
                                        sArrA04[i26] = AbstractC50865Og0.A1B(sArr, i28, iMin, i29, i27);
                                        i26 += i16;
                                        i28 += i16;
                                        i27 += i16;
                                    }
                                }
                                c54032Qmd.A05 = i23 + iMin;
                                iMin = i22 + iMin;
                            } else {
                                float f6 = iMin;
                                if (f3 < 0.5f) {
                                    iMin = (int) ((f6 * f3) / (1.0f - f3));
                                } else {
                                    c54032Qmd.A09 = (int) ((f6 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
                                }
                                int i30 = i22 + iMin;
                                short[] sArrA042 = A04(c54032Qmd, c54032Qmd.A0B, c54032Qmd.A05, i30);
                                c54032Qmd.A0B = sArrA042;
                                System.arraycopy(sArr, i12 * i16, sArrA042, c54032Qmd.A05 * i16, i16 * i22);
                                short[] sArr3 = c54032Qmd.A0B;
                                int i31 = c54032Qmd.A05;
                                int i32 = i31 + i22;
                                int i33 = i12 + i22;
                                for (int i34 = 0; i34 < i16; i34++) {
                                    int i35 = (i32 * i16) + i34;
                                    int i36 = (i12 * i16) + i34;
                                    int i37 = (i33 * i16) + i34;
                                    for (int i38 = 0; i38 < iMin; i38++) {
                                        sArr3[i35] = AbstractC50865Og0.A1B(sArr, i37, iMin, i38, i36);
                                        i35 += i16;
                                        i37 += i16;
                                        i36 += i16;
                                    }
                                }
                                c54032Qmd.A05 = i31 + i30;
                            }
                        }
                        iA00 = c54032Qmd.A00(sArr, i12, i, i2);
                        i3 = c54032Qmd.A02;
                        int i212 = c54032Qmd.A01;
                        if (i3 != 0) {
                            iMin = iA00;
                            c54032Qmd.A07 = i3;
                            c54032Qmd.A08 = iA00;
                            int i222 = iMin;
                            if (d <= 1.0d) {
                            }
                        }
                    }
                    i12 += iMin;
                } while (i11 + i12 <= i10);
                i4 = c54032Qmd.A00 - i12;
                short[] sArr4 = c54032Qmd.A0A;
                int i39 = c54032Qmd.A0G;
                System.arraycopy(sArr4, i12 * i39, sArr4, 0, i39 * i4);
            }
            if (f4 != 1.0f || (i5 = c54032Qmd.A05) == i9) {
            }
            int i40 = c54032Qmd.A0H;
            int i41 = (int) (i40 / f4);
            while (true) {
                if (i41 <= 16384 && i40 <= 16384) {
                    break;
                }
                i41 /= 2;
                i40 /= 2;
            }
            int i42 = i5 - i9;
            short[] sArrA043 = A04(c54032Qmd, c54032Qmd.A0C, c54032Qmd.A06, i42);
            c54032Qmd.A0C = sArrA043;
            short[] sArr5 = c54032Qmd.A0B;
            int i43 = c54032Qmd.A0G;
            System.arraycopy(sArr5, i9 * i43, sArrA043, c54032Qmd.A06 * i43, i43 * i42);
            c54032Qmd.A05 = i9;
            c54032Qmd.A06 += i42;
            int i44 = 0;
            while (true) {
                i6 = c54032Qmd.A06;
                if (i44 >= i6 - 1) {
                    break;
                }
                while (true) {
                    i7 = c54032Qmd.A04 + 1;
                    int i45 = i7 * i41;
                    i8 = c54032Qmd.A03;
                    if (i45 <= i8 * i40) {
                        break;
                    }
                    short[] sArrA044 = A04(c54032Qmd, c54032Qmd.A0B, i9, 1);
                    c54032Qmd.A0B = sArrA044;
                    for (int i46 = 0; i46 < i43; i46++) {
                        int i47 = (c54032Qmd.A05 * i43) + i46;
                        short[] sArr6 = c54032Qmd.A0C;
                        int i48 = (i43 * i44) + i46;
                        short s = sArr6[i48];
                        short s2 = sArr6[i48 + i43];
                        int i49 = c54032Qmd.A03 * i40;
                        int i50 = c54032Qmd.A04;
                        int i51 = i50 * i41;
                        int i52 = (i50 + 1) * i41;
                        int i53 = i52 - i49;
                        int i54 = i52 - i51;
                        sArrA044[i47] = (short) (((s * i53) + ((i54 - i53) * s2)) / i54);
                    }
                    c54032Qmd.A03++;
                    i9 = c54032Qmd.A05 + 1;
                    c54032Qmd.A05 = i9;
                }
                c54032Qmd.A04 = i7;
                if (i7 == i40) {
                    c54032Qmd.A04 = 0;
                    AbstractC116205dI.A06(i8 == i41);
                    c54032Qmd.A03 = 0;
                }
                i44++;
            }
            int i55 = i6 - 1;
            if (i55 != 0) {
                short[] sArr7 = c54032Qmd.A0C;
                System.arraycopy(sArr7, i55 * i43, sArr7, 0, (i6 - i55) * i43);
                c54032Qmd.A06 -= i55;
                return;
            }
            return;
        }
        i4 = 0;
        c54032Qmd.A02(c54032Qmd.A0A, 0, c54032Qmd.A00);
        c54032Qmd.A00 = i4;
        if (f4 != 1.0f) {
        }
    }

    private void A02(short[] sArr, int i, int i2) {
        short[] sArrA04 = A04(this, this.A0B, this.A05, i2);
        this.A0B = sArrA04;
        int i3 = this.A0G;
        System.arraycopy(sArr, i * i3, sArrA04, this.A05 * i3, i3 * i2);
        this.A05 += i2;
    }

    private void A03(short[] sArr, int i, int i2) {
        int i3 = this.A0J / i2;
        int i4 = this.A0G;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.A0L[i7] = (short) (i8 / i5);
        }
    }

    public static short[] A04(C54032Qmd c54032Qmd, short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = c54032Qmd.A0G;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }
}
