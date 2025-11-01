package p000X;

import java.security.NoSuchAlgorithmException;

/* renamed from: X.Q8e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53231Q8e {
    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        try {
            str = AbstractC54086QoK.A04(str);
        } catch (NoSuchAlgorithmException unused) {
        }
        int length = str.length();
        if (length > 12) {
            length = 12;
        }
        return C24750yX.A05(str, 0, length);
    }
}
