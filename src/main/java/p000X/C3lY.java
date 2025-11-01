package p000X;

import android.app.NotificationChannel;
import android.os.Build;

/* renamed from: X.3lY, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C3lY {
    public static final long[] A00 = {0, 250, 250, 250};
    public static final long[] A04 = {0, 100};
    public static final long[] A03 = {0, 200, 200, 200};
    public static final long[] A01 = {0, 150, 150, 350};
    public static final long[] A02 = {0, 800, 1838};

    public static final int A00(NotificationChannel notificationChannel) {
        int i = notificationChannel.getImportance() != 0 ? 2 : 0;
        if (notificationChannel.getImportance() >= 4) {
            i |= 4;
        }
        if (notificationChannel.getSound() != null && notificationChannel.getImportance() >= 3) {
            i |= 16;
        }
        if (notificationChannel.shouldVibrate() && notificationChannel.getImportance() >= 3) {
            i |= 32;
        }
        return (!notificationChannel.canShowBadge() || notificationChannel.getImportance() == 0) ? i : i | 64;
    }

    public static final String A01(String str) {
        int length;
        int length2;
        if (str == null || (length = str.length()) == 0 || AbstractC18130li.A04(str, '@', 0) < 0) {
            return str;
        }
        String strSubstring = str.substring(0, AbstractC18130li.A04(str, '@', 0));
        C24750yX.A0C(strSubstring);
        if (Build.VERSION.SDK_INT < 30 || length <= (length2 = strSubstring.length() + 1 + 36)) {
            return strSubstring;
        }
        String strSubstring2 = str.substring(length2);
        C24750yX.A0C(strSubstring2);
        return AbstractC10760Rg.A0Z(strSubstring, strSubstring2);
    }

    public static final long[] A02(EnumC78803lN enumC78803lN) {
        if (enumC78803lN == null) {
            return null;
        }
        int iOrdinal = enumC78803lN.ordinal();
        if (iOrdinal == 0) {
            return A00;
        }
        if (iOrdinal == 1) {
            return A04;
        }
        if (iOrdinal == 2) {
            return A03;
        }
        if (iOrdinal == 3) {
            return A01;
        }
        if (iOrdinal == 4) {
            return A02;
        }
        return null;
    }
}
