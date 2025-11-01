package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.QhB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53844QhB {
    public static long A00;
    public static boolean A01;
    public static final Object A02 = AnonymousClass001.A0S();
    public static final Object A03 = AnonymousClass001.A0S();

    public static long A00(byte[] bArr, int i) {
        long jA01 = A01(bArr, i);
        long jA012 = A01(bArr, i + 4);
        if (jA01 == 0 && jA012 == 0) {
            return 0L;
        }
        return ((jA01 - 2208988800L) * 1000) + ((jA012 * 1000) / 4294967296L);
    }

    public static long A01(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & StringTreeSet.OFFSET_BASE_ENCODING) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & StringTreeSet.OFFSET_BASE_ENCODING) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & StringTreeSet.OFFSET_BASE_ENCODING) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & StringTreeSet.OFFSET_BASE_ENCODING) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }
}
