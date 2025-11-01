package p000X;

import androidx.media3.common.util.Util;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes10.dex */
public final class QOX {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C52798PtY A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public QOX(C52798PtY c52798PtY, int[] iArr, int[] iArr2, long[] jArr, long[] jArr2, int i, long j) {
        int length = iArr.length;
        int length2 = jArr2.length;
        AbstractC116205dI.A05(AnonymousClass001.A1P(length, length2));
        int length3 = jArr.length;
        AbstractC116205dI.A05(AnonymousClass001.A1P(length3, length2));
        int length4 = iArr2.length;
        AbstractC116205dI.A05(length4 == length2);
        this.A03 = c52798PtY;
        this.A06 = jArr;
        this.A05 = iArr;
        this.A00 = i;
        this.A07 = jArr2;
        this.A04 = iArr2;
        this.A02 = j;
        this.A01 = length3;
        if (length4 > 0) {
            int i2 = length4 - 1;
            iArr2[i2] = iArr2[i2] | Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
        }
    }

    public int A00(long j) {
        long[] jArr = this.A07;
        for (int iA06 = Util.A06(jArr, j, true); iA06 < jArr.length; iA06++) {
            if ((this.A04[iA06] & 1) != 0) {
                return iA06;
            }
        }
        return -1;
    }
}
