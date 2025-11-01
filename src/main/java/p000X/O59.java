package p000X;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: classes9.dex */
public final class O59 implements InterfaceC55833RqY {
    public static final MF8 A02 = MF8.A01;
    public SecretKey A00;
    public byte[] A01;

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext == null) {
            throw AnonymousClass001.A0R("ciphertext is null");
        }
        int length = ciphertext.length;
        byte[] bArr = this.A01;
        int length2 = bArr.length;
        int i = length2 + 12;
        if (length < i + 16) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
            throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr2 = new byte[12];
        System.arraycopy(ciphertext, length2, bArr2, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecA00 = NBD.A00(bArr2);
        Cipher cipher = (Cipher) NBD.A00.get();
        AbstractC44815L6u.A1P(this.A00, algorithmParameterSpecA00, cipher, associatedData, 2);
        return cipher.doFinal(ciphertext, i, (length - length2) - 12);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw AnonymousClass001.A0R("plaintext is null");
        }
        byte[] bArrA00 = NBE.A00(12);
        AlgorithmParameterSpec algorithmParameterSpecA00 = NBD.A00(bArrA00);
        Cipher cipher = (Cipher) NBD.A00.get();
        AbstractC44815L6u.A1P(this.A00, algorithmParameterSpecA00, cipher, associatedData, 1);
        int length = plaintext.length;
        int outputSize = cipher.getOutputSize(length);
        byte[] bArr = this.A01;
        int length2 = bArr.length;
        if (outputSize > (Integer.MAX_VALUE - length2) - 12) {
            throw AbstractC44810L6p.A0w("plaintext too long");
        }
        int i = length2 + 12;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i + outputSize);
        System.arraycopy(bArrA00, 0, bArrCopyOf, length2, 12);
        if (cipher.doFinal(plaintext, 0, length, bArrCopyOf, i) == outputSize) {
            return bArrCopyOf;
        }
        throw AbstractC44810L6p.A0w("not enough data written");
    }
}
