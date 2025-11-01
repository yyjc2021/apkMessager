package p000X;

import android.app.ActivityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class RLW implements Runnable {
    public static final String __redex_internal_original_name = "BleScannerFailsafeImpl$onPause$1";
    public final /* synthetic */ QWt A00;

    public RLW(QWt qWt) {
        this.A00 = qWt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayListA0v;
        QWt qWt = this.A00;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance != 100) {
            synchronized (qWt) {
                List list = qWt.A01;
                arrayListA0v = AnonymousClass001.A0v(list);
                list.clear();
            }
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                C53564QOg c53564QOg = (C53564QOg) AbstractC36438HSt.A0t(it);
                if (c53564QOg != null) {
                    c53564QOg.A01();
                }
            }
        }
    }
}
