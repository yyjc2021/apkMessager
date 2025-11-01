package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: classes9.dex */
public final class O5I implements OVY {
    public static final MF8 A03 = MF8.A00;
    public byte[] A00;
    public byte[] A01;
    public final SecretKey A02;

    public O5I(final byte[] key) throws GeneralSecurityException {
        AbstractC53837Qh2.A01(key.length);
        this.A02 = AbstractC44810L6p.A11(key);
        if (!A03.A00()) {
            throw AbstractC44810L6p.A0w("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("AES/ECB/NoPadding");
        cipher.init(1, this.A02);
        byte[] bArrA00 = AbstractC47437Mi7.A00(cipher.doFinal(new byte[16]));
        this.A00 = bArrA00;
        this.A01 = AbstractC47437Mi7.A00(bArrA00);
    }

    @Override // p000X.OVY
    public byte[] AHJ(final byte[] data, int outputLength) {
        byte[] bArrA01;
        if (outputLength > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!A03.A00()) {
            throw AbstractC44810L6p.A0w("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("AES/ECB/NoPadding");
        cipher.init(1, this.A02);
        int length = data.length;
        int iMax = Math.max(1, (int) Math.ceil(length / 16.0d));
        int i = iMax * 16;
        int i2 = iMax - 1;
        int i3 = i2 * 16;
        if (i == length) {
            bArrA01 = NMl.A02(data, this.A00, i3, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(data, i3, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                throw AnonymousClass001.A0L("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            bArrA01 = NMl.A01(bArrCopyOf, this.A01);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i4 = 0; i4 < i2; i4++) {
            bArrDoFinal = cipher.doFinal(NMl.A02(bArrDoFinal, data, 0, i4 * 16, 16));
        }
        return Arrays.copyOf(cipher.doFinal(NMl.A01(bArrA01, bArrDoFinal)), outputLength);
    }
}
