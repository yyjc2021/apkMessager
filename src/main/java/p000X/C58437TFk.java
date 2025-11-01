package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Arrays;

/* renamed from: X.TFk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58437TFk {
    public int A00;
    public long[] A01 = new long[192];
    public long[] A02 = new long[192];

    public final void A00(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, int i6) {
        int i7 = i & 67108863;
        long[] jArr = this.A01;
        int i8 = this.A00;
        this.A00 = i8 + 3;
        int length = jArr.length;
        int i9 = i8 + 3;
        if (length <= i9) {
            int iMax = Math.max(length * 2, i9);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            C24750yX.A0C(jArrCopyOf);
            this.A01 = jArrCopyOf;
            long[] jArrCopyOf2 = Arrays.copyOf(this.A02, iMax);
            C24750yX.A0C(jArrCopyOf2);
            this.A02 = jArrCopyOf2;
        }
        long[] jArr2 = this.A01;
        jArr2[i8] = (i2 << 32) | (i3 & KeyPairVersion.UINT32MAX);
        jArr2[i8 + 1] = AbstractC56225RyY.A0P(i4, i5);
        int i10 = i6 & 67108863;
        jArr2[i8 + 2] = ((z2 ? 1L : 0L) << 63) | ((z ? 1L : 0L) << 62) | (1 << 61) | (Math.min(0, 511) << 52) | (i10 << 26) | ((i7 & 67108863) << 0);
        if (i6 >= 0) {
            for (int i11 = i8 - 3; i11 >= 0; i11 -= 3) {
                int i12 = i11 + 2;
                long j = jArr2[i12];
                if ((((int) j) & 67108863) == i10) {
                    jArr2[i12] = ((-2301339409586323457L) & j) | (Math.min(i8 - i11, 511) << 52);
                    return;
                }
            }
        }
    }

    public final void A01(C08Q c08q, int i) {
        int i2 = i & 67108863;
        long[] jArr = this.A01;
        int i3 = this.A00;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 67108863) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                c08q.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }
}
