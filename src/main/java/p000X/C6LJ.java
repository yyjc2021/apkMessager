package p000X;

import android.util.Pair;

/* renamed from: X.6LJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LJ extends C6LD {
    public final C6LI A00;
    public final boolean A01;
    public final boolean A02;

    public C6LJ(S0Q s0q, C6LI c6li, boolean z, boolean z2) {
        super(null, s0q, c6li);
        this.A01 = z;
        this.A02 = z2;
        this.A00 = c6li;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C6LD
    public Pair A06(C6LA c6la, C133446Ov c133446Ov, String str, int[] iArr, int[][][] iArr2) throws Ot0 {
        if (this.A02) {
            for (int i = 0; i < c133446Ov.A00; i++) {
                if (c133446Ov.A03[i] == 2) {
                    int[][] iArr3 = iArr2[i];
                    if (iArr3.length == 1) {
                        int[] iArr4 = iArr3[0];
                        if (iArr4.length == 1 && (iArr4[0] & 7) == 3) {
                            C6M2[] c6m2Arr = c133446Ov.A04;
                            C6M2 c6m2 = c6m2Arr[i];
                            throw Ot0.A00((c6m2.A01 <= 0 || ((C6M3) c6m2.A02.get(0)).A01 <= 0) ? null : ((C6M3) c6m2Arr[i].A02.get(0)).A04[0], c133446Ov.A05[i], AnonymousClass001.A0P("The video track is not supported by the renderers"), 2, 3, 4004, false);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (this.A01) {
            int i2 = 0;
            int iMax = 0;
            while (true) {
                int i3 = c133446Ov.A00;
                if (i2 < i3) {
                    if (c133446Ov.A03[i2] == 2) {
                        int[][] iArr5 = c133446Ov.A06[i2];
                        int length = iArr5.length;
                        int i4 = 0;
                        int iMax2 = 0;
                        while (true) {
                            if (i4 >= length) {
                                break;
                            }
                            for (int i5 : iArr5[i4]) {
                                int i6 = i5 & 7;
                                int i7 = 1;
                                if (i6 != 0 && i6 != 1 && i6 != 2) {
                                    if (i6 == 3) {
                                        i7 = 2;
                                    } else {
                                        if (i6 != 4) {
                                            throw new IllegalStateException();
                                        }
                                        iMax2 = 3;
                                    }
                                }
                                iMax2 = Math.max(iMax2, i7);
                            }
                            i4++;
                        }
                        iMax = Math.max(iMax, iMax2);
                    }
                    i2++;
                } else if (iMax == 2) {
                    for (int i8 = 0; i8 < i3; i8++) {
                        if (c133446Ov.A03[i8] == 2) {
                            for (int i9 = 0; i9 < iArr2[i8].length; i9++) {
                                int i10 = 0;
                                while (true) {
                                    int[] iArr6 = iArr2[i8][i9];
                                    if (i10 < iArr6.length) {
                                        if ((iArr6[i10] & 7) == 3) {
                                            int[] iArr7 = iArr2[i8][i9];
                                            int i11 = iArr7[i10] & (-8);
                                            iArr7[i10] = i11;
                                            iArr7[i10] = i11 | 4;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return super.A06(c6la, c133446Ov, str, iArr, iArr2);
    }
}
