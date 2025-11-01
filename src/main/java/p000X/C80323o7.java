package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.WeakHashMap;

/* renamed from: X.3o7 */
/* loaded from: classes3.dex */
public final class C80323o7 {
    public final synchronized C80313o6 A00(Looper looper) {
        C80313o6 c80313o6;
        WeakHashMap weakHashMap = C80313o6.A05;
        c80313o6 = (C80313o6) weakHashMap.get(looper);
        if (c80313o6 == null) {
            c80313o6 = new C80313o6(new Handler(looper));
            weakHashMap.put(looper, c80313o6);
        }
        return c80313o6;
    }
}
