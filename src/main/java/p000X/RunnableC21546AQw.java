package p000X;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;

/* renamed from: X.AQw */
/* loaded from: classes5.dex */
public final class RunnableC21546AQw implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$GrootPlayerListenerImpl$maybePreventExcessiveLooping$1";
    public final /* synthetic */ C167327sI A00;

    public RunnableC21546AQw(C167327sI c167327sI) {
        this.A00 = c167327sI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        ViewGroup viewGroup = this.A00.A04;
        Activity activity = (Activity) AnonymousClass039.A00(viewGroup != null ? viewGroup.getContext() : null, Activity.class);
        if (activity == null || activity.isDestroyed() || activity.isFinishing() || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(128);
    }
}
