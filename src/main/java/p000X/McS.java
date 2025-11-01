package p000X;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes9.dex */
public abstract class McS {
    public static final void A00(Handler handler, Runnable runnable) {
        if (C24750yX.areEqual(handler != null ? handler.getLooper() : null, Looper.getMainLooper()) || handler == null) {
            runnable.run();
        } else {
            handler.postAtFrontOfQueue(runnable);
        }
    }
}
