package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.Comparator;

/* renamed from: X.JdU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41180JdU {
    public static final Comparator A00 = new HZX(4);

    public static boolean A00(L02 l02) {
        char cCharAt;
        int iBGX = l02.BGX();
        try {
            if (iBGX == 56) {
                cCharAt = l02.BGC(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, "relative").charAt(0);
            } else {
                if (iBGX != 57) {
                    return false;
                }
                cCharAt = l02.BGC(96, "relative").charAt(0);
            }
        } catch (Exception unused) {
        }
        return 'a' == cCharAt;
    }
}
