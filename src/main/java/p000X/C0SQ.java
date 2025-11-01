package p000X;

import org.tukaani.p133xz.p134lz.LZEncoder;

/* renamed from: X.0SQ */
/* loaded from: classes.dex */
public final class C0SQ extends LZEncoder {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C0S7 A04;
    public C0S6 A05;
    public int[] A06;

    private int A00() {
        int i = this.A07;
        int i2 = super.A02 + 1;
        super.A02 = i2;
        int i3 = super.A03 - i2;
        if (i3 >= i) {
            if (i3 != 0) {
            }
            return i3;
        }
        if (i3 < 4 || !super.A04) {
            super.A00++;
            return 0;
        }
        int i4 = this.A03 + 1;
        this.A03 = i4;
        if (i4 == Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE - this.A01;
            C0S7 c0s7 = this.A04;
            LZEncoder.A04(c0s7.A03, i5);
            LZEncoder.A04(c0s7.A04, i5);
            LZEncoder.A04(c0s7.A05, i5);
            LZEncoder.A04(this.A06, i5);
            this.A03 = i4 - i5;
        }
        int i6 = this.A00 + 1;
        this.A00 = i6;
        if (i6 == this.A01) {
            this.A00 = 0;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x006d, code lost:
    
        r0 = r15.A06;
        r0[r13] = 0;
        r0[r14] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0073, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.A02;
        int i6 = this.A00;
        int i7 = i6 << 1;
        int i8 = i7 + 1;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = this.A03 - i2;
            int i12 = i5 - 1;
            if (i5 == 0 || i11 >= (i3 = this.A01)) {
                break;
            }
            int i13 = i6 - i11;
            if (i11 <= i6) {
                i3 = 0;
            }
            int i14 = (i13 + i3) << 1;
            int iMin = Math.min(i9, i10);
            byte[] bArr = this.A08;
            int i15 = super.A02;
            int i16 = i15 + iMin;
            if (bArr[i16 - i11] == bArr[i16]) {
                do {
                    iMin++;
                    if (iMin == i) {
                        int[] iArr = this.A06;
                        iArr[i7] = iArr[i14];
                        iArr[i8] = iArr[i14 + 1];
                        return;
                    }
                    i4 = i15 + iMin;
                } while (bArr[i4 - i11] == bArr[i4]);
            }
            int i17 = i15 + iMin;
            int i18 = bArr[i17 - i11] & 255;
            int i19 = bArr[i17] & 255;
            int[] iArr2 = this.A06;
            if (i18 < i19) {
                iArr2[i7] = i2;
                i7 = i14 + 1;
                i2 = iArr2[i7];
                i10 = iMin;
            } else {
                iArr2[i8] = i2;
                i2 = iArr2[i14];
                i8 = i14;
                i9 = iMin;
            }
            i5 = i12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0120, code lost:
    
        r1 = r23.A06;
        r1[r21] = 0;
        r1[r12] = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0120 A[EDGE_INSN: B:132:0x0120->B:128:0x0120 BREAK  A[LOOP:1: B:103:0x00a8->B:126:0x0114], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0077 A[ADDED_TO_REGION, LOOP:0: B:90:0x0077->B:93:0x0083, LOOP_START, PHI: r13
      0x0077: PHI (r13v5 int) = (r13v2 int), (r13v6 int) binds: [B:89:0x0075, B:93:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0086  */
    @Override // org.tukaani.p133xz.p134lz.LZEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0S6 A06() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C0S6 c0s6 = this.A05;
        c0s6.A00 = 0;
        int i9 = 0;
        char c = 0;
        int i10 = 273;
        int i11 = this.A07;
        int iA00 = A00();
        if (iA00 >= 273) {
            C0S7 c0s7 = this.A04;
            byte[] bArr = this.A08;
            int i12 = super.A02;
            c0s7.A01(bArr, i12);
            i = this.A03;
            i2 = i - c0s7.A03[c0s7.A00];
            i3 = i - c0s7.A04[c0s7.A01];
            i4 = c0s7.A05[c0s7.A02];
            c0s7.A00(i);
            i5 = this.A01;
            if (i2 < i5 || bArr[i12 - i2] != bArr[i12]) {
                i6 = 0;
            } else {
                i6 = 2;
                c0s6.A02[0] = 2;
                c0s6.A01[0] = i2 - 1;
                c0s6.A00 = 1;
                i9 = 1;
                c = 1;
            }
            if (i2 != i3 && i3 < i5 && bArr[i12 - i3] == bArr[i12]) {
                int[] iArr = c0s6.A01;
                i9++;
                c0s6.A00 = i9;
                iArr[c] = i3 - 1;
                i2 = i3;
                i6 = 3;
            }
            if (i9 > 0) {
                while (i6 < i10) {
                    int i13 = i12 + i6;
                    if (bArr[i13 - i2] != bArr[i13]) {
                        break;
                    }
                    i6++;
                }
                c0s6.A02[i9 - 1] = i6;
                if (i6 >= i11) {
                    A01(i11, i4);
                    return c0s6;
                }
            }
            int i14 = i6 >= 3 ? i6 : 3;
            i7 = this.A02;
            int i15 = this.A00;
            int i16 = (i15 << 1) + 1;
            int i17 = i15 << 1;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                int i20 = i - i4;
                int i21 = i7 - 1;
                if (i7 != 0) {
                    break;
                }
                int i22 = i5;
                if (i20 >= i5) {
                    break;
                }
                int i23 = i15 - i20;
                if (i20 <= i15) {
                    i22 = 0;
                }
                int i24 = (i23 + i22) << 1;
                int iMin = Math.min(i18, i19);
                int i25 = i12 + iMin;
                if (bArr[i25 - i20] == bArr[i25]) {
                    do {
                        iMin++;
                        if (iMin >= i10) {
                            break;
                        }
                        i8 = i12 + iMin;
                    } while (bArr[i8 - i20] == bArr[i8]);
                    if (iMin > i14) {
                        c0s6.A02[i9] = iMin;
                        c0s6.A01[i9] = i20 - 1;
                        i9++;
                        c0s6.A00 = i9;
                        if (iMin >= i11) {
                            int[] iArr2 = this.A06;
                            iArr2[i17] = iArr2[i24];
                            iArr2[i16] = iArr2[i24 + 1];
                            return c0s6;
                        }
                        i14 = iMin;
                    }
                }
                int i26 = i12 + iMin;
                int i27 = bArr[i26 - i20] & 255;
                int i28 = bArr[i26] & 255;
                int[] iArr3 = this.A06;
                if (i27 < i28) {
                    iArr3[i17] = i4;
                    i17 = i24 + 1;
                    i4 = iArr3[i17];
                    i19 = iMin;
                } else {
                    iArr3[i16] = i4;
                    i4 = iArr3[i24];
                    i16 = i24;
                    i18 = iMin;
                }
                i7 = i21;
            }
        } else if (iA00 != 0) {
            i10 = iA00;
            if (i11 > iA00) {
                i11 = iA00;
            }
            C0S7 c0s72 = this.A04;
            byte[] bArr2 = this.A08;
            int i122 = super.A02;
            c0s72.A01(bArr2, i122);
            i = this.A03;
            i2 = i - c0s72.A03[c0s72.A00];
            i3 = i - c0s72.A04[c0s72.A01];
            i4 = c0s72.A05[c0s72.A02];
            c0s72.A00(i);
            i5 = this.A01;
            if (i2 < i5) {
                i6 = 0;
                if (i2 != i3) {
                    int[] iArr4 = c0s6.A01;
                    i9++;
                    c0s6.A00 = i9;
                    iArr4[c] = i3 - 1;
                    i2 = i3;
                    i6 = 3;
                }
                if (i9 > 0) {
                }
                if (i6 >= 3) {
                }
                i7 = this.A02;
                int i152 = this.A00;
                int i162 = (i152 << 1) + 1;
                int i172 = i152 << 1;
                int i182 = 0;
                int i192 = 0;
                while (true) {
                    int i202 = i - i4;
                    int i212 = i7 - 1;
                    if (i7 != 0) {
                    }
                    i7 = i212;
                }
            }
        }
        return c0s6;
    }

    @Override // org.tukaani.p133xz.p134lz.LZEncoder
    public void A07(int i) {
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            int i3 = this.A07;
            int iA00 = A00();
            if (iA00 >= i3) {
                C0S7 c0s7 = this.A04;
                c0s7.A01(this.A08, super.A02);
                int i4 = c0s7.A05[c0s7.A02];
                c0s7.A00(this.A03);
                A01(i3, i4);
            } else if (iA00 != 0) {
                i3 = iA00;
                C0S7 c0s72 = this.A04;
                c0s72.A01(this.A08, super.A02);
                int i42 = c0s72.A05[c0s72.A02];
                c0s72.A00(this.A03);
                A01(i3, i42);
            }
            i = i2;
        }
    }
}
