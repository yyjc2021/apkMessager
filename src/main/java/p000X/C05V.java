package p000X;

import java.util.Arrays;

/* renamed from: X.05V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05V {
    public long[] A01 = new long[200];
    public int A00 = 0;

    public void A00(int i, int i2) {
        int i3;
        long j = (i << 33) | ((i2 << 1) & 8589934590L);
        int i4 = this.A00;
        int i5 = 0;
        long[] jArr = this.A01;
        if (i4 == 0) {
            jArr[0] = j;
            i3 = 1;
        } else {
            int iBinarySearch = Arrays.binarySearch(jArr, 0, i4, j);
            if (iBinarySearch >= 0) {
                return;
            }
            int i6 = (iBinarySearch ^ (-1)) - 1;
            if (i6 >= 0) {
                long[] jArr2 = this.A01;
                long j2 = jArr2[i6];
                if ((j2 & 1) == 1) {
                    jArr2[i6] = j;
                    return;
                } else {
                    i5 = i6;
                    if (j2 < j) {
                        i5 = i6 + 1;
                    }
                }
            }
            int i7 = this.A00;
            if (i5 < i7) {
                long[] jArr3 = this.A01;
                if ((jArr3[i5] & 1) == 1) {
                    jArr3[i5] = j;
                    return;
                }
            }
            int i8 = i7 + 1;
            long[] jArrCopyOf = this.A01;
            int length = jArrCopyOf.length;
            if (i8 > length) {
                int i9 = 0;
                for (int i10 = 0; i10 < i7; i10++) {
                    long j3 = jArrCopyOf[i10];
                    if ((j3 & 1) != 1) {
                        if (i10 != i9) {
                            jArrCopyOf[i9] = j3;
                        }
                        i9++;
                    }
                }
                this.A00 = i9;
                if (i9 + 1 <= length) {
                    A00(i, i2);
                    return;
                } else {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9 + 200);
                    this.A01 = jArrCopyOf;
                }
            }
            int i11 = this.A00;
            if (i5 < i11) {
                System.arraycopy(jArrCopyOf, i5, jArrCopyOf, i5 + 1, i11 - i5);
            }
            this.A01[i5] = j;
            i3 = this.A00 + 1;
        }
        this.A00 = i3;
    }

    public boolean A01(int i, int i2) {
        int i3 = this.A00;
        if (i3 == 0) {
            return false;
        }
        int iBinarySearch = Arrays.binarySearch(this.A01, 0, i3, (i << 33) | ((i2 << 1) & 8589934590L));
        if (iBinarySearch < 0) {
            return false;
        }
        long[] jArr = this.A01;
        jArr[iBinarySearch] = jArr[iBinarySearch] | 1;
        return true;
    }
}
