package p000X;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
public final class L9I {
    public final byte[] A00(String str, String str2, boolean z) throws Throwable {
        byte[] bArr;
        byte[] bArrA00;
        byte[] bArrDecode;
        byte[] bArr2 = null;
        if (str == null) {
            return null;
        }
        try {
            bArrA00 = z ? AbstractC44921LCo.A00(str) : Base64.decode(str, 0);
            bArrDecode = Base64.decode(str2, 0);
        } catch (Throwable th) {
            th = th;
            bArr = null;
        }
        try {
            bArr2 = new byte[12];
            SecretKeySpec secretKeySpecA11 = AbstractC44810L6p.A11(bArrDecode);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA00);
            byteBufferWrap.get(bArr2);
            byte[] bArr3 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr3);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpecA11, new GCMParameterSpec(128, bArr2));
            byte[] bArrDoFinal = cipher.doFinal(bArr3);
            if (bArrDoFinal == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            if (bArrDecode != null) {
                Arrays.fill(bArrDecode, (byte) 0);
            }
            Arrays.fill(bArr2, (byte) 0);
            return bArrDoFinal;
        } catch (Throwable th2) {
            th = th2;
            bArr = bArr2;
            bArr2 = bArrDecode;
            if (bArr2 != null) {
                Arrays.fill(bArr2, (byte) 0);
            }
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
            throw th;
        }
    }
}
