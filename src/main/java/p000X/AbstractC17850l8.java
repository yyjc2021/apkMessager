package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.0l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17850l8 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r6
      0x001e: PHI (r6v1 int) = (r6v0 int), (r6v4 int) binds: [B:5:0x0014, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0SZ A01(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int length = str.length();
        if (length != 0) {
            int i6 = 0;
            char cCharAt = str.charAt(0);
            int i7 = 0;
            if (C24750yX.A00(cCharAt, 48) < 0) {
                i7 = 1;
                if (length != 1 && cCharAt == '+') {
                    int i8 = 119304647;
                    while (i7 < length) {
                        int iDigit = Character.digit((int) str.charAt(i7), i);
                        if (iDigit >= 0 && ((i2 = i6 ^ Integer.MIN_VALUE) == (i3 = i8 ^ Integer.MIN_VALUE) || i2 < i3 || (i8 == 119304647 && ((i4 = i6 ^ Integer.MIN_VALUE) == (i5 = (i8 = (int) (KeyPairVersion.UINT32MAX / (i & KeyPairVersion.UINT32MAX))) ^ Integer.MIN_VALUE) || i4 < i5)))) {
                            int i9 = i6 * i;
                            int i10 = iDigit + i9;
                            int i11 = i10 ^ Integer.MIN_VALUE;
                            int i12 = i9 ^ Integer.MIN_VALUE;
                            if (i11 != i12 && i11 < i12) {
                                return null;
                            }
                            i7++;
                            i6 = i10;
                        }
                    }
                    return new C0SZ(i6);
                }
            }
        }
        return null;
    }

    public static final String A00(int i) {
        return AbstractC14570dp.A01(i & KeyPairVersion.UINT32MAX, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r7
      0x0022: PHI (r7v1 int) = (r7v0 int), (r7v4 int) binds: [B:5:0x0018, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[LOOP:0: B:12:0x0030->B:27:0x007e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0021 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0U4 A02(String str) {
        long j;
        long j2;
        int length = str.length();
        if (length != 0) {
            int i = 0;
            char cCharAt = str.charAt(0);
            if (C24750yX.A00(cCharAt, 48) < 0) {
                i = 1;
                if (length != 1 && cCharAt == '+') {
                    long j3 = 0;
                    long j4 = 512409557603043100L;
                    while (i < length) {
                        int iDigit = Character.digit((int) str.charAt(i), 10);
                        if (iDigit >= 0) {
                            if ((j3 ^ Long.MIN_VALUE) <= (j4 ^ Long.MIN_VALUE)) {
                                j = j3 * 10;
                                j2 = (iDigit & KeyPairVersion.UINT32MAX) + j;
                                if ((j2 ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
                                    i++;
                                    j3 = j2;
                                }
                            } else if (j4 == 512409557603043100L) {
                                long j5 = (((-1) >>> 1) / 10) << 1;
                                j4 = j5 + ((((-1) - (j5 * 10)) ^ Long.MIN_VALUE) < -9223372036854775798L ? 0 : 1);
                                if ((j3 ^ Long.MIN_VALUE) > (j4 ^ Long.MIN_VALUE)) {
                                    return null;
                                }
                                j = j3 * 10;
                                j2 = (iDigit & KeyPairVersion.UINT32MAX) + j;
                                if ((j2 ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
                                }
                            }
                        }
                    }
                    return new C0U4(j3);
                }
            }
        }
        return null;
    }
}
