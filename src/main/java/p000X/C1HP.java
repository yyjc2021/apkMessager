package p000X;

import android.content.SharedPreferences;

/* renamed from: X.1HP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HP {
    public static C1HM A00;

    public static final synchronized boolean A00(int i) {
        boolean z;
        SharedPreferences sharedPreferences;
        String str;
        C1HM c1hm = A00;
        z = false;
        if (c1hm != null && (sharedPreferences = c1hm.A00) != null) {
            switch (i) {
                case 0:
                case 1:
                case 3:
                case 4:
                case 5:
                case 9:
                case 10:
                case 15:
                case 16:
                    str = "messenger_proxy_first_round";
                    break;
                case 2:
                case 6:
                case 8:
                case 12:
                case 21:
                    str = "messenger_proxy_second_round";
                    break;
            }
            if (sharedPreferences.getBoolean(str, false)) {
                z = true;
            }
        }
        return z;
    }
}
