package p000X;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
public final class NDQ {
    public static final MF8 A03 = MF8.A01;
    public static final ThreadLocal A04 = new C50287OKi();
    public int A00;
    public int A01;
    public SecretKeySpec A02;

    public static void A00(NDQ ndq, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, int i3, boolean z) throws GeneralSecurityException {
        Cipher cipher = (Cipher) A04.get();
        byte[] bArr4 = new byte[ndq.A00];
        System.arraycopy(bArr3, 0, bArr4, 0, ndq.A01);
        cipher.init(z ? 1 : 2, ndq.A02, new IvParameterSpec(bArr4));
        if (cipher.doFinal(bArr, i, i2, bArr2, i3) != i2) {
            throw AbstractC44810L6p.A0w("stored output's length does not match input's length");
        }
    }
}
