package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* renamed from: X.OKg */
/* loaded from: classes9.dex */
public final class C50285OKg extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() throws InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = (Cipher) C48616NCk.A01.A00.Ato("AES/GCM-SIV/NoPadding");
            boolean zIsEqual = false;
            try {
                byte[] bArr = O5B.A05;
                cipher.init(2, AbstractC44810L6p.A11(O5B.A04), new GCMParameterSpec(128, bArr, 0, bArr.length));
                cipher.updateAAD(O5B.A03);
                byte[] bArr2 = O5B.A07;
                zIsEqual = MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), O5B.A06);
            } catch (GeneralSecurityException unused) {
            }
            if (zIsEqual) {
                return cipher;
            }
            return null;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
