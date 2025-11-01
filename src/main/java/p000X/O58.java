package p000X;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class O58 implements InterfaceC55833RqY {
    public int A00;
    public OVX A01;
    public NDQ A02;
    public byte[] A03;

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = associatedData;
        int length = ciphertext.length;
        int i = this.A00;
        byte[] bArr2 = this.A03;
        int length2 = bArr2.length;
        if (length < i + length2) {
            throw AbstractC44810L6p.A0w("Decryption failed (ciphertext too short).");
        }
        if (!AbstractC53963Qjz.A02(bArr2, ciphertext)) {
            throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
        }
        int i2 = length - i;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, length2, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(ciphertext, i2, length);
        if (associatedData == null) {
            bArr = new byte[0];
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(bArr.length * 8);
        if (!MessageDigest.isEqual(((O5G) this.A01).AHM(NMl.A03(bArr, bArrCopyOfRange, Arrays.copyOf(byteBufferAllocate.array(), 8))), bArrCopyOfRange2)) {
            throw AbstractC44810L6p.A0w("invalid MAC");
        }
        NDQ ndq = this.A02;
        int length3 = bArrCopyOfRange.length;
        int i3 = ndq.A01;
        if (length3 < i3) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        byte[] bArr3 = new byte[i3];
        System.arraycopy(bArrCopyOfRange, 0, bArr3, 0, i3);
        int i4 = length3 - i3;
        byte[] bArr4 = new byte[i4];
        NDQ.A00(ndq, bArrCopyOfRange, bArr4, bArr3, i3, i4, 0, false);
        return bArr4;
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        NDQ ndq = this.A02;
        int length = plaintext.length;
        int i = ndq.A01;
        int i2 = Integer.MAX_VALUE - i;
        if (length > i2) {
            throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0V("plaintext length can not exceed ", i2));
        }
        byte[] bArr = new byte[length + i];
        byte[] bArrA00 = NBE.A00(i);
        System.arraycopy(bArrA00, 0, bArr, 0, i);
        NDQ.A00(ndq, plaintext, bArr, bArrA00, 0, length, i, true);
        if (associatedData == null) {
            associatedData = new byte[0];
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(associatedData.length * 8);
        return NMl.A03(this.A03, bArr, this.A01.AHM(NMl.A03(associatedData, bArr, Arrays.copyOf(byteBufferAllocate.array(), 8))));
    }
}
