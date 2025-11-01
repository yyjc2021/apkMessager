package p000X;

import android.util.Log;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class QSc {
    public static void A00(String str) {
        Set set = QBL.A00;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        set.add(str);
    }

    public static void A01(String str, Throwable th) {
        Set set = QBL.A00;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }
}
