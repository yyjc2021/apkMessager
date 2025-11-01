package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.4KQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4KQ {
    public static final long A00(int i, int i2) {
        return (i2 & KeyPairVersion.UINT32MAX) | ((i << 32) & (-4294967296L));
    }

    public static final long A01(long j, long j2, long j3) {
        if (j2 > 0) {
            long j4 = j - j2;
            if (0 <= j4 && j4 < 2001) {
                return j2;
            }
        }
        if (j3 <= 0) {
            return -1L;
        }
        long j5 = j - j3;
        if (0 > j5 || j5 >= 2001) {
            return -1L;
        }
        return j3;
    }
}
