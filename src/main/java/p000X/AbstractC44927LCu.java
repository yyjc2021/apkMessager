package p000X;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.LCu */
/* loaded from: classes9.dex */
public abstract class AbstractC44927LCu {
    public static final String A00(String str, String str2, String str3, long j) throws NoSuchAlgorithmException {
        try {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0Z = AbstractC10760Rg.A0Z(str, str2);
            C24750yX.A0G(strA0Z, 0);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            C24750yX.A0C(messageDigest);
            byte[] bArrDigest = messageDigest.digest(AbstractC44813L6s.A1Z("UTF-8", strA0Z));
            C24750yX.A0C(bArrDigest);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString((b & 255) | 256);
                C24750yX.A0C(hexString);
                String strSubstring = hexString.substring(1, 3);
                C24750yX.A0C(strSubstring);
                stringBuffer.append(strSubstring);
            }
            sbA0k.append(C24750yX.A03(stringBuffer));
            sbA0k.append('-');
            sbA0k.append(0L);
            sbA0k.append('-');
            sbA0k.append(j);
            sbA0k.append('-');
            sbA0k.append(str3);
            sbA0k.append("");
            return sbA0k.toString();
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
