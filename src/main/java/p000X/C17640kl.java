package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.0kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17640kl implements Serializable {
    public static final C17640kl A00;
    public long leastSignificantBits;
    public long mostSignificantBits;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C17640kl) {
                C17640kl c17640kl = (C17640kl) obj;
                if (this.mostSignificantBits != c17640kl.mostSignificantBits || this.leastSignificantBits != c17640kl.leastSignificantBits) {
                }
            }
            return false;
        }
        return true;
    }

    static {
        C17640kl c17640kl = new C17640kl();
        c17640kl.mostSignificantBits = 0L;
        c17640kl.leastSignificantBits = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c17640kl;
    }

    public static final void A00(long j, byte[] bArr, int i, int i2) {
        int i3 = i + (i2 * 2);
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = AbstractC18850mx.A00[(int) (255 & j)];
            int i6 = i3 - 1;
            bArr[i6] = (byte) i5;
            i3 = i6 - 1;
            bArr[i3] = (byte) (i5 >> 8);
            j >>= 8;
        }
    }

    private final Object writeReplace() {
        long j = this.mostSignificantBits;
        long j2 = this.leastSignificantBits;
        C17510kX c17510kX = new C17510kX();
        c17510kX.mostSignificantBits = j;
        c17510kX.leastSignificantBits = j2;
        return c17510kX;
    }

    public int hashCode() {
        long j = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) (j >> 32)) ^ ((int) j);
    }

    public String toString() {
        byte[] bArr = new byte[36];
        long j = this.leastSignificantBits;
        A00(j, bArr, 24, 6);
        bArr[23] = 45;
        A00(j >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        long j2 = this.mostSignificantBits;
        A00(j2, bArr, 14, 2);
        bArr[13] = 45;
        A00(j2 >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        A00(j2 >>> 32, bArr, 0, 4);
        return new String(bArr, AnonymousClass062.A05);
    }
}
