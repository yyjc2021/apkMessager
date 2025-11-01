package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
public final class O5E implements InterfaceC55833RqY {
    public int A00;
    public SecretKeySpec A01;
    public byte[] A02;
    public byte[] A03;
    public byte[] A04;
    public static final MF8 A05 = MF8.A00;
    public static final ThreadLocal A07 = new C50288OKj();
    public static final ThreadLocal A06 = new C50289OKk();

    private byte[] A00(Cipher ecb, byte[] tag, final int data, int offset, int length) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrCopyOf;
        byte[] bArr;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) data;
        if (length == 0) {
            byte[] bArr3 = this.A02;
            bArr = new byte[16];
            int i = 0;
            do {
                bArr[i] = (byte) (bArr2[i] ^ bArr3[i]);
                i++;
            } while (i < 16);
        } else {
            byte[] bArrDoFinal = ecb.doFinal(bArr2);
            int i2 = 0;
            while (length - i2 > 16) {
                int i3 = 0;
                do {
                    bArrDoFinal[i3] = (byte) (bArrDoFinal[i3] ^ tag[(offset + i2) + i3]);
                    i3++;
                } while (i3 < 16);
                bArrDoFinal = ecb.doFinal(bArrDoFinal);
                i2 += 16;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(tag, i2 + offset, offset + length);
            int length2 = bArrCopyOfRange.length;
            if (length2 == 16) {
                byte[] bArr4 = this.A02;
                bArrCopyOf = new byte[length2];
                int i4 = 0;
                do {
                    bArrCopyOf[i4] = (byte) (bArrCopyOfRange[i4] ^ bArr4[i4]);
                    i4++;
                } while (i4 < length2);
            } else {
                bArrCopyOf = Arrays.copyOf(this.A04, 16);
                for (int i5 = 0; i5 < length2; i5++) {
                    bArrCopyOf[i5] = (byte) (bArrCopyOf[i5] ^ bArrCopyOfRange[i5]);
                }
                bArrCopyOf[length2] = (byte) (bArrCopyOf[length2] ^ 128);
            }
            int length3 = bArrDoFinal.length;
            bArr = new byte[length3];
            for (int i6 = 0; i6 < length3; i6++) {
                bArr[i6] = (byte) (bArrDoFinal[i6] ^ bArrCopyOf[i6]);
            }
        }
        return ecb.doFinal(bArr);
    }

    public static byte[] A01(final byte[] block) {
        int i;
        byte[] bArr = new byte[16];
        int i2 = 0;
        do {
            i = i2 + 1;
            bArr[i2] = (byte) (((block[i2] << 1) ^ ((block[i] & 255) >>> 7)) & 255);
            i2 = i;
        } while (i < 15);
        bArr[15] = (byte) (((block[0] >> 7) & 135) ^ (block[15] << 1));
        return bArr;
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrCopyOfRange = ciphertext;
        byte[] bArr = associatedData;
        byte[] bArr2 = this.A03;
        int length = bArr2.length;
        if (length != 0) {
            if (!AbstractC53963Qjz.A02(bArr2, bArrCopyOfRange)) {
                throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
            }
            bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, length, bArrCopyOfRange.length);
        }
        int length2 = bArrCopyOfRange.length;
        int i = this.A00;
        int i2 = (length2 - i) - 16;
        if (i2 < 0) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        Cipher cipher = (Cipher) A07.get();
        SecretKeySpec secretKeySpec = this.A01;
        cipher.init(1, secretKeySpec);
        byte[] bArrA00 = A00(cipher, bArrCopyOfRange, 0, 0, i);
        int i3 = 0;
        if (associatedData == null) {
            bArr = new byte[0];
        }
        byte[] bArrA002 = A00(cipher, bArr, 1, 0, bArr.length);
        byte[] bArrA003 = A00(cipher, bArrCopyOfRange, 2, i, i2);
        int i4 = length2 - 16;
        byte b = 0;
        do {
            b = (byte) (b | (((bArrCopyOfRange[i4 + i3] ^ bArrA002[i3]) ^ bArrA00[i3]) ^ bArrA003[i3]));
            i3++;
        } while (i3 < 16);
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) A06.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrA00));
        return cipher2.doFinal(bArrCopyOfRange, i, i2);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = associatedData;
        int length = plaintext.length;
        int i = this.A00;
        if (length > (Integer.MAX_VALUE - i) - 16) {
            throw AbstractC44810L6p.A0w("plaintext too long");
        }
        int i2 = length + i;
        byte[] bArr2 = new byte[i2 + 16];
        byte[] bArrA00 = NBE.A00(i);
        int i3 = 0;
        System.arraycopy(bArrA00, 0, bArr2, 0, i);
        Cipher cipher = (Cipher) A07.get();
        SecretKeySpec secretKeySpec = this.A01;
        cipher.init(1, secretKeySpec);
        byte[] bArrA002 = A00(cipher, bArrA00, 0, 0, bArrA00.length);
        if (associatedData == null) {
            bArr = new byte[0];
        }
        byte[] bArrA003 = A00(cipher, bArr, 1, 0, bArr.length);
        Cipher cipher2 = (Cipher) A06.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrA002));
        cipher2.doFinal(plaintext, 0, length, bArr2, i);
        byte[] bArrA004 = A00(cipher, bArr2, 2, i, length);
        do {
            bArr2[i2 + i3] = (byte) ((bArrA003[i3] ^ bArrA002[i3]) ^ bArrA004[i3]);
            i3++;
        } while (i3 < 16);
        byte[] bArr3 = this.A03;
        return bArr3.length == 0 ? bArr2 : NMl.A00(bArr3, bArr2);
    }
}
