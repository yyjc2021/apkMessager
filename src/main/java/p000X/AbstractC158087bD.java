package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.7bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158087bD {
    public static final byte[] A00;
    public static final byte[] A01;
    public static final byte[] A02;
    public static final byte[] A03;
    public static final byte[] A04;

    static {
        Charset charset = StandardCharsets.UTF_8;
        C24750yX.A0D(charset);
        A03 = AbstractC93744aC.A1Z("KEM", charset);
        A01 = AbstractC93744aC.A1Z("HPKE", charset);
        A02 = AbstractC93744aC.A1Z("HPKE-v1", charset);
        A00 = AbstractC93744aC.A1Z("eae_prk", charset);
        A04 = AbstractC93744aC.A1Z("shared_secret", charset);
    }

    public static final byte[] A00(int i) {
        int i2 = 2;
        if (i < 0) {
            throw new InvalidParameterException("x must be non-negative in I2OSP");
        }
        if (i > Math.pow(256.0d, 2.0d)) {
            throw new InvalidParameterException("xlen bytes is not enough to represent x");
        }
        byte[] bArr = new byte[2];
        while (true) {
            i2--;
            if (-1 >= i2) {
                return bArr;
            }
            bArr[i2] = (byte) (i & 255);
            i >>= 8;
        }
    }

    public static final byte[] A01(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, int i) throws IllegalStateException, NoSuchAlgorithmException, IOException, InvalidKeyException {
        C24750yX.A0G(bArr2, 2);
        byte[] bArrA03 = A03(A00(i), A02, bArr3, bArr, bArr2);
        C06D.A01(i, 0, 8160, "outLenBytes");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKey);
        byte[] bArrDoFinal = new byte[0];
        int iCeil = (int) Math.ceil(i / 32.0d);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        int i2 = 0;
        while (i2 < iCeil) {
            mac.update(bArrDoFinal);
            mac.update(bArrA03);
            i2++;
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int iMin = (int) Math.min(i, bArrDoFinal.length);
            byteBufferAllocate.put(bArrDoFinal, 0, iMin);
            i -= iMin;
        }
        byte[] bArrArray = byteBufferAllocate.array();
        C24750yX.A0C(bArrArray);
        return bArrArray;
    }

    public static final byte[] A02(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws IllegalStateException, NoSuchAlgorithmException, IOException, InvalidKeyException {
        byte[] bArrA03 = A03(A02, bArr4, bArr2, bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKeySpec);
        byte[] bArrDoFinal = mac.doFinal(bArrA03);
        C24750yX.A0C(bArrDoFinal);
        return bArrDoFinal;
    }

    public static final byte[] A03(byte[]... bArr) throws IOException {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        for (byte[] bArr3 : bArr) {
            byteArrayOutputStream.write(bArr3);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }
}
