package p000X;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.TNs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58553TNs {
    public static HashSet A00(Object... objArr) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (Object obj : objArr) {
            hashSetA0x.add(obj);
        }
        return hashSetA0x;
    }

    public static boolean A01(char c, char c2, char c3) {
        if ("samsung".equals(Build.MANUFACTURER)) {
            String str = Build.FINGERPRINT;
            int iIndexOf = str.indexOf(":user/");
            if (iIndexOf == -1) {
                iIndexOf = str.indexOf(":userdebug/");
            }
            if (iIndexOf == -1) {
                iIndexOf = str.indexOf(":eng/");
            }
            if (iIndexOf >= 3) {
                char cCharAt = str.charAt(iIndexOf - 3);
                char cCharAt2 = str.charAt(iIndexOf - 2);
                char cCharAt3 = str.charAt(iIndexOf - 1);
                if (cCharAt > c || (cCharAt == c && (cCharAt2 > c2 || (cCharAt2 == c2 && cCharAt3 >= c3)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean A02(Set set) {
        return set.contains(C58532TMb.A03) || set.contains(C58532TMb.A04);
    }
}
