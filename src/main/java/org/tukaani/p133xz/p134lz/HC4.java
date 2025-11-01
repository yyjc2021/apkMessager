package org.tukaani.p133xz.p134lz;

import p000X.AnonymousClass002;
import p000X.C0S6;
import p000X.C0S7;

/* loaded from: classes.dex */
public final class HC4 extends LZEncoder {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C0S7 A04;
    public C0S6 A05;
    public int[] A06;

    private int A00() {
        int i = super.A02 + 1;
        super.A02 = i;
        int i2 = super.A03 - i;
        if (i2 < 4) {
            super.A00++;
            return 0;
        }
        int i3 = this.A03 + 1;
        this.A03 = i3;
        if (i3 == Integer.MAX_VALUE) {
            int i4 = Integer.MAX_VALUE - this.A01;
            C0S7 c0s7 = this.A04;
            LZEncoder.A04(c0s7.A03, i4);
            LZEncoder.A04(c0s7.A04, i4);
            LZEncoder.A04(c0s7.A05, i4);
            LZEncoder.A04(this.A06, i4);
            this.A03 = i3 - i4;
        }
        int i5 = this.A00 + 1;
        this.A00 = i5;
        if (i5 == this.A01) {
            this.A00 = 0;
        }
        return i2;
    }

    static {
        try {
            Class.forName("org.tukaani.xz.lz.HC4");
        } catch (ClassNotFoundException e) {
            throw AnonymousClass002.A0A(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00e7 A[EDGE_INSN: B:120:0x00e7->B:117:0x00e7 BREAK  A[LOOP:1: B:96:0x00a0->B:116:0x00e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0081 A[ADDED_TO_REGION, LOOP:0: B:85:0x0081->B:88:0x008d, LOOP_START, PHI: r14
      0x0081: PHI (r14v5 int) = (r14v2 int), (r14v6 int) binds: [B:84:0x007f, B:88:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a6  */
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
            int[] iArr = this.A06;
            int i13 = this.A00;
            iArr[i13] = i4;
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
                int[] iArr2 = c0s6.A01;
                i9++;
                c0s6.A00 = i9;
                iArr2[c] = i3 - 1;
                i2 = i3;
                i6 = 3;
            }
            if (i9 > 0) {
                while (i6 < i10) {
                    int i14 = i12 + i6;
                    if (bArr[i14 - i2] != bArr[i14]) {
                        break;
                    }
                    i6++;
                }
                c0s6.A02[i9 - 1] = i6;
                if (i6 >= i11) {
                    return c0s6;
                }
            }
            int i15 = i6 >= 3 ? i6 : 3;
            i7 = this.A02;
            while (true) {
                int i16 = i - i4;
                int i17 = i7 - 1;
                if (i7 != 0) {
                    break;
                }
                int i18 = i5;
                if (i16 >= i5) {
                    break;
                }
                int i19 = i13 - i16;
                if (i16 <= i13) {
                    i18 = 0;
                }
                i4 = iArr[i19 + i18];
                int i20 = i12 + i15;
                if (bArr[i20 - i16] == bArr[i20] && bArr[i12 - i16] == bArr[i12]) {
                    int i21 = 0;
                    do {
                        i21++;
                        if (i21 >= i10) {
                            break;
                        }
                        i8 = i12 + i21;
                    } while (bArr[i8 - i16] == bArr[i8]);
                    if (i21 > i15) {
                        c0s6.A02[i9] = i21;
                        c0s6.A01[i9] = i16 - 1;
                        i9++;
                        c0s6.A00 = i9;
                        if (i21 >= i11) {
                            break;
                        }
                        i15 = i21;
                    } else {
                        continue;
                    }
                }
                i7 = i17;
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
            int[] iArr3 = this.A06;
            int i132 = this.A00;
            iArr3[i132] = i4;
            i5 = this.A01;
            if (i2 < i5) {
                i6 = 0;
                if (i2 != i3) {
                    int[] iArr22 = c0s6.A01;
                    i9++;
                    c0s6.A00 = i9;
                    iArr22[c] = i3 - 1;
                    i2 = i3;
                    i6 = 3;
                }
                if (i9 > 0) {
                }
                if (i6 >= 3) {
                }
                i7 = this.A02;
                while (true) {
                    int i162 = i - i4;
                    int i172 = i7 - 1;
                    if (i7 != 0) {
                    }
                    i7 = i172;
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
            if (A00() != 0) {
                C0S7 c0s7 = this.A04;
                c0s7.A01(this.A08, super.A02);
                this.A06[this.A00] = c0s7.A05[c0s7.A02];
                c0s7.A00(this.A03);
            }
            i = i2;
        }
    }
}
