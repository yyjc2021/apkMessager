package p000X;

import java.nio.charset.Charset;
import java.security.SecureRandom;

/* renamed from: X.Qjz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53963Qjz {
    public static final Charset A00 = Charset.forName("UTF-8");

    public static int A00() {
        int i;
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        do {
            secureRandom.nextBytes(bArr);
            i = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        } while (i == 0);
        return i;
    }

    public static final QRP A01(String s) {
        int length = s.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new C55170Rbj(AbstractC10760Rg.A0M("Not a printable ASCII character: ", cCharAt));
            }
            bArr[i] = (byte) cCharAt;
        }
        return QRP.A00(bArr);
    }

    public static boolean A02(byte[] prefix, byte[] complete) {
        int length = complete.length;
        int length2 = prefix.length;
        if (length < length2) {
            return false;
        }
        for (int i = 0; i < length2; i++) {
            if (complete[i] != prefix[i]) {
                return false;
            }
        }
        return true;
    }
}
