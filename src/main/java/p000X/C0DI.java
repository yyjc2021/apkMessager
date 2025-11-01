package p000X;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0DI, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DI {
    public static final byte[] A00 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        try {
            Charset charsetForName = Charset.forName("utf-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = str.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            return A04(bytes, "MD5");
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final String A01(String str) {
        C24750yX.A0G(str, 0);
        try {
            Charset charsetForName = Charset.forName("utf-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = str.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            return A04(bytes, "SHA-1");
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final String A02(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        StringBuilder sbA0l = AnonymousClass001.A0l(bArr.length);
        for (byte b : bArr) {
            int i = b & 255;
            byte[] bArr2 = A00;
            sbA0l.append((char) (bArr2[i >>> 4] & 65535));
            sbA0l.append((char) (bArr2[i & 15] & 65535));
        }
        return C24750yX.A03(sbA0l);
    }

    public static final String A03(byte[] bArr) throws NoSuchAlgorithmException {
        C24750yX.A0G(bArr, 0);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr, 0, bArr.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            C24750yX.A0C(strEncodeToString);
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final String A04(byte[] bArr, String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr, 0, bArr.length);
            byte[] bArrDigest = messageDigest.digest();
            C24750yX.A0F(bArrDigest);
            return A02(bArrDigest);
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        } catch (NoSuchAlgorithmException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }
}
