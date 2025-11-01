package p000X;

import android.os.Build;

/* loaded from: classes9.dex */
public abstract class N46 {
    public static int A00(C58563TSr c58563TSr, C46883MUi c46883MUi) {
        int i = c46883MUi.A00;
        return i == 0 ? c58563TSr != null ? 15 : 255 : i;
    }

    public static boolean A01(int i) {
        if (i != 15 && i != 255) {
            if (i == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i == 32783) {
                return Build.VERSION.SDK_INT > 29;
            }
            if (i != 33023 && i != 0) {
                return false;
            }
        }
        return true;
    }
}
