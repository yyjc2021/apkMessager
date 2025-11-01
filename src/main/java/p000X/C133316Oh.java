package p000X;

import androidx.media3.common.util.Util;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.6Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133316Oh {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C133296Of A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public C133316Oh(C133296Of c133296Of, int[] iArr, int[] iArr2, long[] jArr, long[] jArr2, int i, long j) {
        int length;
        int length2;
        int length3 = iArr.length;
        int length4 = jArr2.length;
        if (length3 != length4 || (length = jArr.length) != length4 || (length2 = iArr2.length) != length4) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A03 = c133296Of;
        this.A06 = jArr;
        this.A05 = iArr;
        this.A00 = i;
        this.A07 = jArr2;
        this.A04 = iArr2;
        this.A02 = j;
        this.A01 = length;
        if (length2 > 0) {
            int i2 = length2 - 1;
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
