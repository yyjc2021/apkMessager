package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.2L7, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2L7 {
    public static long A00(byte[] bytes) {
        int length = bytes.length;
        Preconditions.checkArgument(C18O.A1U(length, 8), "array too small: %s < %s", length, 8);
        byte b = bytes[0];
        return ((bytes[1] & 255) << 48) | ((b & 255) << 56) | ((bytes[2] & 255) << 40) | ((bytes[3] & 255) << 32) | ((bytes[4] & 255) << 24) | ((bytes[5] & 255) << 16) | ((bytes[6] & 255) << 8) | (bytes[7] & 255);
    }

    public static Long A01(String str) {
        byte b;
        if (str == null) {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
        if (!str.isEmpty()) {
            int i = str.charAt(0) == '-' ? 1 : 0;
            int length = str.length();
            if (i != length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                byte[] bArr = C2L8.A00;
                if (cCharAt < '\u0080') {
                    byte[] bArr2 = C2L8.A00;
                    byte b2 = bArr[cCharAt];
                    if (b2 >= 0 && b2 < 10) {
                        long j = -b2;
                        while (true) {
                            if (i2 < length) {
                                int i3 = i2 + 1;
                                char cCharAt2 = str.charAt(i2);
                                if (cCharAt2 < '\u0080' && (b = bArr2[cCharAt2]) >= 0 && b < 10 && j >= -922337203685477580L) {
                                    long j2 = j * 10;
                                    if (j2 < b - Long.MIN_VALUE) {
                                        break;
                                    }
                                    j = j2 - b;
                                    i2 = i3;
                                } else {
                                    break;
                                }
                            } else {
                                if (i != 0) {
                                    return Long.valueOf(j);
                                }
                                if (j != Long.MIN_VALUE) {
                                    return Long.valueOf(-j);
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] A02(long value) {
        byte[] bArr = new byte[8];
        int i = 7;
        do {
            bArr[i] = (byte) (255 & value);
            value >>= 8;
            i--;
        } while (i >= 0);
        return bArr;
    }
}
