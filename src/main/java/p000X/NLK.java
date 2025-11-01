package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* loaded from: classes9.dex */
public abstract class NLK {
    public int[] A00;
    public final int A01;

    public NLK(final byte[] key, int initialCounter) throws InvalidKeyException {
        if (key.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.A00 = AbstractC48733NOg.A03(key);
        this.A01 = initialCounter;
    }

    public static void A00(NLK nlk, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i = nlk instanceof ME6 ? 24 : 12;
        if (length != i) {
            throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0V("The nonce length (in bytes) must be ", i));
        }
        int iRemaining = byteBuffer2.remaining();
        int i2 = (iRemaining / 64) + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBufferA02 = nlk.A02(bArr, nlk.A01 + i3);
            int i4 = 64;
            if (i3 == i2 - 1) {
                i4 = iRemaining % 64;
            }
            A01(byteBuffer, byteBuffer2, byteBufferA02, i4);
        }
    }

    public static final void A01(ByteBuffer output, ByteBuffer x, ByteBuffer y, int len) {
        if (len < 0 || x.remaining() < len || y.remaining() < len || output.remaining() < len) {
            throw AnonymousClass001.A0L("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i = 0; i < len; i++) {
            output.put((byte) (x.get() ^ y.get()));
        }
    }

    public ByteBuffer A02(final byte[] nonce, int counter) {
        int i;
        int[] iArr;
        int[] iArrA03 = AbstractC48733NOg.A03(nonce);
        if (this instanceof ME6) {
            int length = iArrA03.length;
            if (length != 6) {
                throw C18O.A0T("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", AnonymousClass001.A1Z(length * 32));
            }
            i = 16;
            iArr = new int[16];
            AbstractC48733NOg.A02(iArr, AbstractC48733NOg.A04(this.A00, iArrA03));
            iArr[12] = counter;
            iArr[13] = 0;
            iArr[14] = iArrA03[4];
            iArr[15] = iArrA03[5];
        } else {
            int length2 = iArrA03.length;
            if (length2 != 3) {
                throw C18O.A0T("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", AnonymousClass001.A1Z(length2 * 32));
            }
            i = 16;
            iArr = new int[16];
            AbstractC48733NOg.A02(iArr, this.A00);
            iArr[12] = counter;
            System.arraycopy(iArrA03, 0, iArr, 13, length2);
        }
        int[] iArr2 = (int[]) iArr.clone();
        AbstractC48733NOg.A00(iArr2);
        int i2 = 0;
        do {
            iArr[i2] = iArr[i2] + iArr2[i2];
            i2++;
        } while (i2 < i);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr, 0, i);
        return byteBufferOrder;
    }
}
