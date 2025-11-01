package p000X;

import com.facebook.photos.base.debug.DebugImageTracker;

/* loaded from: classes8.dex */
public final class KSY implements Runnable {
    public static final String __redex_internal_original_name = "DebugImageTracker$onAppBackgrounded$1";
    public final /* synthetic */ DebugImageTracker A00;

    public KSY(DebugImageTracker debugImageTracker) {
        this.A00 = debugImageTracker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0SS c0ss = this.A00.A00;
        synchronized (c0ss) {
            C0SS.A01(c0ss, -1);
        }
    }
}
