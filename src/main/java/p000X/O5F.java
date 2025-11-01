package p000X;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes9.dex */
public final class O5F implements InterfaceC55834RqZ {
    public static final MF8 A03 = MF8.A00;
    public static final Collection A04 = Arrays.asList(64);
    public static final byte[] A05 = new byte[16];
    public O5I A00;
    public byte[] A01;
    public byte[] A02;

    private byte[] A00(final byte[]... s) {
        byte[] bArrA01;
        O5I o5i = this.A00;
        byte[] bArrAHJ = o5i.AHJ(A05, 16);
        byte[] bArr = s[0];
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArrA012 = NMl.A01(AbstractC47437Mi7.A00(bArrAHJ), o5i.AHJ(bArr, 16));
        byte[] bArr2 = s[1];
        int length = bArr2.length;
        if (length >= 16) {
            int length2 = bArrA012.length;
            if (length < length2) {
                throw AnonymousClass001.A0L("xorEnd requires a.length >= b.length");
            }
            int i = length - length2;
            bArrA01 = Arrays.copyOf(bArr2, length);
            for (int i2 = 0; i2 < length2; i2++) {
                int i3 = i + i2;
                bArrA01[i3] = (byte) (bArrA01[i3] ^ bArrA012[i2]);
            }
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(bArr2, 16);
            bArrCopyOf[length] = -128;
            bArrA01 = NMl.A01(bArrCopyOf, AbstractC47437Mi7.A00(bArrA012));
        }
        return o5i.AHJ(bArrA01, 16);
    }

    @Override // p000X.InterfaceC55834RqZ
    public byte[] ANN(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        int length = ciphertext.length;
        byte[] bArr = this.A02;
        int length2 = bArr.length;
        int i = length2 + 16;
        if (length < i) {
            throw AbstractC44810L6p.A0w("Ciphertext too short.");
        }
        if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
            throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, length2, i);
        byte[] bArr2 = (byte[]) bArrCopyOfRange.clone();
        bArr2[8] = (byte) (bArr2[8] & 127);
        bArr2[12] = (byte) (bArr2[12] & 127);
        cipher.init(2, AbstractC44810L6p.A11(this.A01), new IvParameterSpec(bArr2));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(ciphertext, i, length);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
            bArrDoFinal = new byte[0];
        }
        if (MessageDigest.isEqual(bArrCopyOfRange, A00(associatedData, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    @Override // p000X.InterfaceC55834RqZ
    public byte[] ARC(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext.length > 2147483631) {
            throw AbstractC44810L6p.A0w("plaintext too long");
        }
        Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("AES/CTR/NoPadding");
        byte[] bArrA00 = A00(associatedData, plaintext);
        byte[] bArr = (byte[]) bArrA00.clone();
        bArr[8] = (byte) (bArr[8] & 127);
        bArr[12] = (byte) (bArr[12] & 127);
        cipher.init(1, AbstractC44810L6p.A11(this.A01), new IvParameterSpec(bArr));
        return NMl.A03(this.A02, bArrA00, cipher.doFinal(plaintext));
    }
}
