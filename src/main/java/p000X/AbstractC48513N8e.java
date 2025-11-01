package p000X;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.N8e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48513N8e {
    public static final char[] A00 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String A00(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return null;
        }
        messageDigest.update(str.getBytes());
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sbA0l = AnonymousClass001.A0l(bArrDigest.length * 2);
        for (byte b : bArrDigest) {
            char[] cArr = A00;
            sbA0l.append(cArr[(b & 240) >> 4]);
            sbA0l.append(cArr[b & 15]);
        }
        return sbA0l.toString();
    }
}
