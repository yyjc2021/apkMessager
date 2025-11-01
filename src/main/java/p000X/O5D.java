package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
public final class O5D implements InterfaceC55833RqY {
    public static final MF8 A02 = MF8.A00;
    public byte[] A00;
    public byte[] A01;

    public static SecretKeySpec A00(O5D o5d, byte[] bArr) {
        int[] iArrA04 = AbstractC48733NOg.A04(AbstractC48733NOg.A03(o5d.A00), AbstractC48733NOg.A03(bArr));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArrA04.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrA04);
        return new SecretKeySpec(byteBufferOrder.array(), "ChaCha20");
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext == null) {
            throw AnonymousClass001.A0R("ciphertext is null");
        }
        int length = ciphertext.length;
        byte[] bArr = this.A01;
        int length2 = bArr.length;
        int i = length2 + 24;
        if (length < i + 16) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
            throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr2 = new byte[24];
        System.arraycopy(ciphertext, length2, bArr2, 0, 24);
        SecretKeySpec secretKeySpecA00 = A00(this, bArr2);
        byte[] bArr3 = new byte[12];
        System.arraycopy(bArr2, 16, bArr3, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        Cipher cipher = (Cipher) O5A.A03.get();
        AbstractC44815L6u.A1P(secretKeySpecA00, ivParameterSpec, cipher, associatedData, 2);
        return cipher.doFinal(ciphertext, i, (length - length2) - 24);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw AnonymousClass001.A0R("plaintext is null");
        }
        byte[] bArrA00 = NBE.A00(24);
        SecretKeySpec secretKeySpecA00 = A00(this, bArrA00);
        byte[] bArr = new byte[12];
        System.arraycopy(bArrA00, 16, bArr, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        Cipher cipher = (Cipher) O5A.A03.get();
        AbstractC44815L6u.A1P(secretKeySpecA00, ivParameterSpec, cipher, associatedData, 1);
        int length = plaintext.length;
        int outputSize = cipher.getOutputSize(length);
        byte[] bArr2 = this.A01;
        int length2 = bArr2.length;
        if (outputSize > (Integer.MAX_VALUE - length2) - 24) {
            throw AbstractC44810L6p.A0w("plaintext too long");
        }
        int i = length2 + 24;
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, i + outputSize);
        System.arraycopy(bArrA00, 0, bArrCopyOf, length2, 24);
        if (cipher.doFinal(plaintext, 0, length, bArrCopyOf, i) == outputSize) {
            return bArrCopyOf;
        }
        throw AbstractC44810L6p.A0w("not enough data written");
    }
}
