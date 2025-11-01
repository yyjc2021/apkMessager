package p000X;

import android.util.Log;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.Tsg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59573Tsg implements Runnable {
    public static final String __redex_internal_original_name = "zza";
    public /* synthetic */ C58541TMm A00;

    @Override // java.lang.Runnable
    public final void run() {
        C58541TMm c58541TMm = this.A00;
        synchronized (c58541TMm.A06) {
            if (c58541TMm.A02()) {
                Log.e("WakeLock", String.valueOf(c58541TMm.A07).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                Set set = c58541TMm.A09;
                if (!set.isEmpty()) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(set);
                    set.clear();
                    if (arrayListA0v.size() > 0) {
                        arrayListA0v.get(0);
                        throw null;
                    }
                }
                if (c58541TMm.A02()) {
                    c58541TMm.A00 = 1;
                    C58541TMm.A00(c58541TMm);
                }
            }
        }
    }
}
