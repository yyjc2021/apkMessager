package p000X;

import java.security.GeneralSecurityException;

/* loaded from: classes9.dex */
public abstract class NMl {
    public static byte[] A00(Object obj, Object obj2) {
        return A03((byte[]) obj, (byte[]) obj2);
    }

    public static final byte[] A01(final byte[] x, final byte[] y) {
        int length = x.length;
        if (length == y.length) {
            return A02(x, y, 0, 0, length);
        }
        throw AnonymousClass001.A0L("The lengths of x and y should match.");
    }

    public static final byte[] A02(final byte[] x, byte[] offsetX, final int y, int offsetY, int len) {
        if (x.length - len < y || offsetX.length - len < offsetY) {
            throw AnonymousClass001.A0L("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr = new byte[len];
        for (int i = 0; i < len; i++) {
            bArr[i] = (byte) (x[i + y] ^ offsetX[i + offsetY]);
        }
        return bArr;
    }

    public static byte[] A03(byte[]... chunks) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr : chunks) {
            if (length > Integer.MAX_VALUE - bArr.length) {
                throw AbstractC44810L6p.A0w("exceeded size limit");
            }
            length += bArr.length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (byte[] bArr3 : chunks) {
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        return bArr2;
    }
}
