package p000X;

import org.tukaani.p133xz.lzma.LZMAEncoder;
import org.tukaani.p133xz.p134lz.LZEncoder;

/* renamed from: X.0Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10800Rm extends LZMAEncoder {
    public C0S6 A00;

    @Override // org.tukaani.p133xz.lzma.LZMAEncoder
    public int A01() {
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = ((LZMAEncoder) this).A03;
        if (i5 == -1) {
            ((LZMAEncoder) this).A03 = 0;
            i5 = 0;
            this.A00 = ((LZMAEncoder) this).A07.A06();
        }
        ((LZMAEncoder) this).A01 = -1;
        LZEncoder lZEncoder = ((LZMAEncoder) this).A07;
        int iMin = Math.min(lZEncoder.A03 - lZEncoder.A02, 273);
        if (iMin >= 2) {
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            do {
                iArr = ((AbstractC10880Rw) this).A02;
                int iA05 = lZEncoder.A05(iArr[i7], iMin);
                if (iA05 >= 2) {
                    if (iA05 >= ((LZMAEncoder) this).A06) {
                        ((LZMAEncoder) this).A01 = i7;
                        A06(iA05 - 1);
                        return iA05;
                    }
                    if (iA05 > i8) {
                        i9 = i7;
                        i8 = iA05;
                    }
                }
                i7++;
            } while (i7 < 4);
            C0S6 c0s6 = this.A00;
            int i10 = c0s6.A00;
            if (i10 > 0) {
                int[] iArr2 = c0s6.A02;
                int i11 = i10 - 1;
                i = iArr2[i11];
                int[] iArr3 = c0s6.A01;
                i2 = iArr3[i11];
                if (i >= ((LZMAEncoder) this).A06) {
                    ((LZMAEncoder) this).A01 = i2 + 4;
                    i3 = i - 1;
                    A06(i3);
                    return i;
                }
                while (i10 > 1) {
                    int i12 = i10 - 2;
                    if (i != iArr2[i12] + 1 || iArr3[i12] >= (i2 >>> 7)) {
                        break;
                    }
                    i10--;
                    c0s6.A00 = i10;
                    int i13 = i10 - 1;
                    i = iArr2[i13];
                    i2 = iArr3[i13];
                }
                if (i == 2 && i2 >= 128) {
                    i = 1;
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i8 >= 2 && (i8 + 1 >= i || ((i8 + 2 >= i && i2 >= 512) || (i8 + 3 >= i && i2 >= 32768)))) {
                ((LZMAEncoder) this).A01 = i9;
                A06(i8 - 1);
                return i8;
            }
            if (i >= 2 && iMin > 2) {
                ((LZMAEncoder) this).A03 = i5 + 1;
                C0S6 c0s6A06 = lZEncoder.A06();
                this.A00 = c0s6A06;
                int i14 = c0s6A06.A00;
                if (i14 > 0) {
                    int i15 = i14 - 1;
                    int i16 = c0s6A06.A02[i15];
                    int i17 = c0s6A06.A01[i15];
                    if ((i16 >= i && i17 < i2) || ((i16 == (i4 = i + 1) && i2 >= (i17 >>> 7)) || i16 > i4 || (i16 + 1 >= i && i >= 3 && i17 < (i2 >>> 7)))) {
                        return 1;
                    }
                }
                int iMax = Math.max(i - 1, 2);
                while (lZEncoder.A05(iArr[i6], iMax) != iMax) {
                    i6++;
                    if (i6 >= 4) {
                        ((LZMAEncoder) this).A01 = i2 + 4;
                        i3 = i - 2;
                        A06(i3);
                        return i;
                    }
                }
            }
        }
        return 1;
    }
}
