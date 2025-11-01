package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.profilo.provider.qpl.QplEventsProvider;

/* renamed from: X.1aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC32601aJ {
    public static int A00(long j) {
        long j2 = (j >>> 62) & 1;
        long j3 = j >>> 16;
        return j2 == 1 ? ((int) (j3 & KeyPairVersion.UINT32MAX)) & 4095 : (int) (j3 & QplEventsProvider.ACTION_ID_MASK);
    }

    public static long A01(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        return (i4 << 54) | (0 << 62) | ((z2 ? 1L : 0L) << 61) | (z ? 1152921504606846976L : 0L) | (i << 48) | ((i2 & KeyPairVersion.UINT32MAX) << 16) | i3;
    }

    public static long A02(long[][] jArr, long j) {
        long[] jArr2;
        int i = (int) ((j >>> 48) & 63);
        int i2 = i - 1;
        int i3 = (int) (j & QplEventsProvider.ACTION_ID_MASK);
        if (i2 >= 0 && i2 < jArr.length && i3 >= 0 && (jArr2 = jArr[i2]) != null && i3 < jArr2.length) {
            long j2 = jArr2[i3];
            if (j2 == 0 || ((int) ((j2 >>> 48) & 63)) == i) {
                return j2;
            }
        }
        return 0L;
    }
}
