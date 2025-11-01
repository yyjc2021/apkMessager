package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* loaded from: classes9.dex */
public final class O5B implements InterfaceC55833RqY {
    public SecretKey A00;
    public byte[] A01;
    public static final byte[] A06 = AbstractC53617QTc.A01("7a806c");
    public static final byte[] A03 = AbstractC53617QTc.A01("46bb91c3c5");
    public static final byte[] A04 = AbstractC53617QTc.A01("36864200e0eaf5284d884a0e77d31646");
    public static final byte[] A05 = AbstractC53617QTc.A01("bae8e37fc83441b16034566b");
    public static final byte[] A07 = AbstractC53617QTc.A01("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    public static final ThreadLocal A02 = new C50285OKg();

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.A01;
        int length = bArr.length;
        if (length != 0) {
            if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
                throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
            }
            ciphertext = Arrays.copyOfRange(ciphertext, length, ciphertext.length);
        }
        Cipher cipher = (Cipher) A02.get();
        if (cipher == null) {
            throw AbstractC44810L6p.A0w("AES GCM SIV cipher is not available or is invalid.");
        }
        int length2 = ciphertext.length;
        if (length2 < 28) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        AbstractC44815L6u.A1P(this.A00, new GCMParameterSpec(128, ciphertext, 0, 12), cipher, associatedData, 2);
        return cipher.doFinal(ciphertext, 12, length2 - 12);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        Cipher cipher = (Cipher) A02.get();
        if (cipher == null) {
            throw AbstractC44810L6p.A0w("AES GCM SIV cipher is not available or is invalid.");
        }
        int length = plaintext.length;
        if (length > 2147483619) {
            throw AbstractC44810L6p.A0w("plaintext too long");
        }
        byte[] bArr = new byte[length + 12 + 16];
        byte[] bArrA00 = NBE.A00(12);
        System.arraycopy(bArrA00, 0, bArr, 0, 12);
        AbstractC44815L6u.A1P(this.A00, new GCMParameterSpec(128, bArrA00, 0, bArrA00.length), cipher, associatedData, 1);
        int iDoFinal = cipher.doFinal(plaintext, 0, length, bArr, 12);
        if (iDoFinal != length + 16) {
            throw AbstractC44810L6p.A0w(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", AbstractC44813L6s.A1b(16, iDoFinal - length)));
        }
        byte[] bArr2 = this.A01;
        return bArr2.length == 0 ? bArr : NMl.A00(bArr2, bArr);
    }
}
