package p000X;

import java.io.File;

/* renamed from: X.16K, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C16K {
    public static final int A06(String str) {
        int iA04;
        char c = File.separatorChar;
        int iA042 = AbstractC18130li.A04(str, c, 0);
        int i = 1;
        if (iA042 == 0) {
            int length = str.length();
            if (length > 1 && str.charAt(1) == c && (iA04 = AbstractC18130li.A04(str, c, 2)) >= 0) {
                iA042 = AbstractC18130li.A04(str, c, iA04 + 1);
                if (iA042 < 0) {
                    return length;
                }
                return iA042 + 1;
            }
            return i;
        }
        if (iA042 <= 0 || str.charAt(iA042 - 1) != ':') {
            i = 0;
            if (iA042 == -1) {
                C24750yX.A0G(str, 0);
                int length2 = str.length();
                if (length2 > 0 && str.charAt(length2 - 1) == ':') {
                    return length2;
                }
            }
            return i;
        }
        return iA042 + 1;
    }
}
