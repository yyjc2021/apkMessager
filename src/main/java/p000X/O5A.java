package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes9.dex */
public final class O5A implements InterfaceC55833RqY {
    public SecretKey A00;
    public byte[] A01;
    public static final MF8 A02 = MF8.A00;
    public static final byte[] A05 = AbstractC53617QTc.A01("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
    public static final byte[] A06 = AbstractC53617QTc.A01("070000004041424344454647");
    public static final byte[] A04 = AbstractC53617QTc.A01("a0784d7a4716f3feb4f64e7f4b39bf04");
    public static final ThreadLocal A03 = new C50283OKe();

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
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = (Cipher) A03.get();
        AbstractC44815L6u.A1P(this.A00, ivParameterSpec, cipher, associatedData, 2);
        return cipher.doFinal(ciphertext, i, (length - length2) - 12);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw AnonymousClass001.A0R("plaintext is null");
        }
        byte[] bArrA00 = NBE.A00(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA00);
        Cipher cipher = (Cipher) A03.get();
        AbstractC44815L6u.A1P(this.A00, ivParameterSpec, cipher, associatedData, 1);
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
