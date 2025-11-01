package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class Qly {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public C53230Q8d A0I;
    public short[] A0J;
    public short[] A0K;
    public short[] A0L;
    public short[] A0M;

    private final int A00(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.A03;
        int i5 = 0;
        int i6 = 255;
        int i7 = 1;
        int i8 = 0;
        if (i2 <= i3) {
            while (true) {
                int iAbs = 0;
                for (int i9 = 0; i9 < i2; i9++) {
                    iAbs = (int) (iAbs + Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]));
                }
                if (iAbs * i5 < i7 * i2) {
                    i5 = i2;
                    i7 = iAbs;
                }
                if (iAbs * i6 > i8 * i2) {
                    i6 = i2;
                    i8 = iAbs;
                }
                if (i2 == i3) {
                    break;
                }
                i2++;
            }
        }
        this.A0A = i7 / i5;
        this.A07 = i8 / i6;
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Qly qly) {
        int iA00;
        int i;
        int i2;
        int i3;
        int iMin;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = qly.A04;
        float f = qly.A02;
        float f2 = qly.A00;
        float f3 = f / f2;
        float f4 = qly.A01 * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            int i9 = qly.A05;
            int i10 = qly.A09;
            if (i9 >= i10) {
                int i11 = 0;
                do {
                    int i12 = qly.A0H;
                    if (i12 > 0) {
                        iMin = (int) Math.min(qly.A09, i12);
                        qly.A02(qly.A0K, i11, iMin);
                        qly.A0H -= iMin;
                    } else {
                        short[] sArr = qly.A0K;
                        int i13 = qly.A06;
                        int i14 = i13 > 4000 ? i13 / ProcessErrorMonitorANRDetector.START_DELAY_MS : 1;
                        int i15 = qly.A03;
                        if (i15 == 1 && i14 == 1) {
                            i = qly.A0B;
                            i2 = qly.A08;
                        } else {
                            qly.A03(sArr, i11, i14);
                            short[] sArr2 = qly.A0J;
                            int i16 = qly.A0B;
                            int i17 = qly.A08;
                            iA00 = qly.A00(sArr2, 0, i16 / i14, i17 / i14);
                            if (i14 != 1) {
                                int i18 = iA00 * i14;
                                int i19 = i14 * 4;
                                i = i18 - i19;
                                i2 = i18 + i19;
                                if (i < i16) {
                                    i = i16;
                                }
                                if (i2 > i17) {
                                    i2 = i17;
                                }
                                if (i15 != 1) {
                                    qly.A03(sArr, i11, 1);
                                    iA00 = qly.A00(sArr2, 0, i, i2);
                                }
                            }
                            i3 = qly.A0A;
                            int i20 = qly.A07;
                            if (i3 != 0 || (iMin = qly.A0G) == 0 || i20 > i3 * 3 || i3 * 2 <= qly.A0F * 3) {
                                iMin = iA00;
                            }
                            qly.A0F = i3;
                            qly.A0G = iA00;
                            int i21 = iMin;
                            if (f3 <= 1.0d) {
                                float f5 = iMin;
                                if (f3 >= 2.0f) {
                                    iMin = (int) (f5 / (f3 - 1.0f));
                                } else {
                                    qly.A0H = (int) ((f5 * (2.0f - f3)) / (f3 - 1.0f));
                                }
                                short[] sArrA04 = A04(qly, qly.A0L, qly.A04, iMin);
                                qly.A0L = sArrA04;
                                int i22 = qly.A03;
                                int i23 = qly.A04;
                                int i24 = i11 + i21;
                                for (int i25 = 0; i25 < i22; i25++) {
                                    int i26 = (i23 * i22) + i25;
                                    int i27 = (i24 * i22) + i25;
                                    int i28 = (i11 * i22) + i25;
                                    for (int i29 = 0; i29 < iMin; i29++) {
                                        sArrA04[i26] = AbstractC50865Og0.A1B(sArr, i28, iMin, i29, i27);
                                        i26 += i22;
                                        i28 += i22;
                                        i27 += i22;
                                    }
                                }
                                qly.A04 = i23 + iMin;
                                iMin = i21 + iMin;
                            } else {
                                float f6 = iMin;
                                if (f3 < 0.5f) {
                                    iMin = (int) ((f6 * f3) / (1.0f - f3));
                                } else {
                                    qly.A0H = (int) ((f6 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
                                }
                                int i30 = i21 + iMin;
                                short[] sArrA042 = A04(qly, qly.A0L, qly.A04, i30);
                                qly.A0L = sArrA042;
                                int i31 = qly.A03;
                                System.arraycopy(sArr, i11 * i31, sArrA042, qly.A04 * i31, i31 * i21);
                                short[] sArr3 = qly.A0L;
                                int i32 = qly.A04;
                                int i33 = i32 + i21;
                                int i34 = i11 + i21;
                                for (int i35 = 0; i35 < i31; i35++) {
                                    int i36 = (i33 * i31) + i35;
                                    int i37 = (i11 * i31) + i35;
                                    int i38 = (i34 * i31) + i35;
                                    for (int i39 = 0; i39 < iMin; i39++) {
                                        sArr3[i36] = AbstractC50865Og0.A1B(sArr, i38, iMin, i39, i37);
                                        i36 += i31;
                                        i38 += i31;
                                        i37 += i31;
                                    }
                                }
                                qly.A04 = i32 + i30;
                            }
                        }
                        iA00 = qly.A00(sArr, i11, i, i2);
                        i3 = qly.A0A;
                        int i202 = qly.A07;
                        if (i3 != 0) {
                            iMin = iA00;
                            qly.A0F = i3;
                            qly.A0G = iA00;
                            int i212 = iMin;
                            if (f3 <= 1.0d) {
                            }
                        }
                    }
                    i11 += iMin;
                } while (i10 + i11 <= i9);
                i4 = qly.A05 - i11;
                short[] sArr4 = qly.A0K;
                int i40 = qly.A03;
                System.arraycopy(sArr4, i11 * i40, sArr4, 0, i40 * i4);
            }
            if (f4 != 1.0f || (i5 = qly.A04) == i8) {
            }
            int i41 = qly.A06;
            int i42 = (int) (i41 / f4);
            while (true) {
                if (i42 <= 16384 && i41 <= 16384) {
                    break;
                }
                i42 /= 2;
                i41 /= 2;
            }
            int i43 = i5 - i8;
            short[] sArrA043 = A04(qly, qly.A0M, qly.A0E, i43);
            qly.A0M = sArrA043;
            short[] sArr5 = qly.A0L;
            int i44 = qly.A03;
            System.arraycopy(sArr5, i8 * i44, sArrA043, qly.A0E * i44, i44 * i43);
            qly.A04 = i8;
            int i45 = qly.A0E + i43;
            qly.A0E = i45;
            int i46 = i45 - 1;
            for (int i47 = 0; i47 < i46; i47++) {
                while (true) {
                    i6 = qly.A0D + 1;
                    int i48 = i6 * i42;
                    i7 = qly.A0C;
                    if (i48 <= i7 * i41) {
                        break;
                    }
                    short[] sArrA044 = A04(qly, qly.A0L, i8, 1);
                    qly.A0L = sArrA044;
                    int i49 = qly.A03;
                    for (int i50 = 0; i50 < i49; i50++) {
                        int i51 = (qly.A04 * i49) + i50;
                        short[] sArr6 = qly.A0M;
                        int i52 = (i49 * i47) + i50;
                        short s = sArr6[i52];
                        short s2 = sArr6[i52 + i49];
                        int i53 = qly.A0C * i41;
                        int i54 = qly.A0D;
                        int i55 = i54 * i42;
                        int i56 = (i54 + 1) * i42;
                        int i57 = i56 - i53;
                        int i58 = i56 - i55;
                        sArrA044[i51] = (short) (((s * i57) + ((i58 - i57) * s2)) / i58);
                    }
                    qly.A0C++;
                    i8 = qly.A04 + 1;
                    qly.A04 = i8;
                }
                qly.A0D = i6;
                if (i6 == i41) {
                    qly.A0D = 0;
                    if (i7 != i42) {
                        throw AnonymousClass001.A0P("Wrong sample rate");
                    }
                    qly.A0C = 0;
                }
            }
            int i59 = qly.A0E;
            int i60 = i59 - 1;
            if (i60 != 0) {
                short[] sArr7 = qly.A0M;
                int i61 = qly.A03;
                System.arraycopy(sArr7, i60 * i61, sArr7, 0, (i59 - i60) * i61);
                qly.A0E -= i60;
                return;
            }
            return;
        }
        i4 = 0;
        qly.A02(qly.A0K, 0, qly.A05);
        qly.A05 = i4;
        if (f4 != 1.0f) {
        }
    }

    private final void A02(short[] sArr, int i, int i2) {
        short[] sArrA04 = A04(this, this.A0L, this.A04, i2);
        this.A0L = sArrA04;
        int i3 = this.A03;
        System.arraycopy(sArr, i * i3, sArrA04, this.A04 * i3, i3 * i2);
        this.A04 += i2;
    }

    private final void A03(short[] sArr, int i, int i2) {
        int i3 = this.A09 / i2;
        int i4 = this.A03;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.A0J[i7] = (short) (i8 / i5);
        }
    }

    public static final short[] A04(Qly qly, short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = qly.A03;
        int i4 = length / i3;
        if (i + i2 <= i4) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
        C24750yX.A0C(sArrCopyOf);
        return sArrCopyOf;
    }

    public final void A05(ShortBuffer shortBuffer) {
        C24750yX.A0G(shortBuffer, 0);
        int iRemaining = shortBuffer.remaining();
        int i = this.A03;
        int iMin = (int) Math.min(iRemaining / i, this.A04);
        shortBuffer.put(this.A0L, 0, i * iMin);
        int i2 = this.A04 - iMin;
        this.A04 = i2;
        short[] sArr = this.A0L;
        System.arraycopy(sArr, iMin * i, sArr, 0, i2 * i);
    }
}
