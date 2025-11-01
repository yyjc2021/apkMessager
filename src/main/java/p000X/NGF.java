package p000X;

/* loaded from: classes9.dex */
public abstract class NGF {
    public static final char[] A00 = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        if (!(obj instanceof NGF)) {
            return false;
        }
        byte[] bArr = ((MC5) this).zza;
        int length = bArr.length;
        int i = length * 8;
        byte[] bArr2 = ((MC5) ((NGF) obj)).zza;
        int length2 = bArr2.length;
        if (i != length2 * 8 || length != length2) {
            return false;
        }
        boolean zA1P = true;
        for (int i2 = 0; i2 < length; i2++) {
            zA1P &= AnonymousClass001.A1P(bArr[i2], bArr2[i2]);
        }
        return zA1P;
    }

    public final int hashCode() {
        byte[] bArr = ((MC5) this).zza;
        int length = bArr.length;
        if (length * 8 < 32) {
            int i = bArr[0] & 255;
            for (int i2 = 1; i2 < length; i2++) {
                i |= (bArr[i2] & 255) << (i2 * 8);
            }
            return i;
        }
        if (length < 4) {
            throw AnonymousClass001.A0P(AbstractC47423Mht.A00(C18M.A00(750), AnonymousClass001.A1Z(length)));
        }
        int i3 = bArr[0] & 255;
        int i4 = bArr[1] & 255;
        int i5 = bArr[2] & 255;
        return ((bArr[3] & 255) << 24) | i3 | (i4 << 8) | (i5 << 16);
    }

    public final String toString() {
        byte[] bArr = ((MC5) this).zza;
        int length = bArr.length;
        StringBuilder sbA0l = AnonymousClass001.A0l(length + length);
        for (byte b : bArr) {
            char[] cArr = A00;
            sbA0l.append(cArr[(b >> 4) & 15]);
            sbA0l.append(cArr[b & 15]);
        }
        return sbA0l.toString();
    }
}
