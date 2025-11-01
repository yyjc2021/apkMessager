package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.OKe */
/* loaded from: classes9.dex */
public final class C50283OKe extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() throws InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("ChaCha20-Poly1305");
            ThreadLocal threadLocal = O5A.A03;
            boolean z = false;
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(O5A.A06);
                byte[] bArr = O5A.A05;
                cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                byte[] bArr2 = O5A.A04;
                if (cipher.doFinal(bArr2).length == 0) {
                    cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                    if (cipher.doFinal(bArr2).length == 0) {
                        z = true;
                    }
                }
            } catch (GeneralSecurityException unused) {
            }
            if (z) {
                return cipher;
            }
            return null;
        } catch (GeneralSecurityException unused2) {
            return null;
        }
    }
}
