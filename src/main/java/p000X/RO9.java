package p000X;

import com.facebook.video.exoserviceclient.FbVpsController;

/* loaded from: classes10.dex */
public final class RO9 implements Runnable {
    public static final String __redex_internal_original_name = "OptimizedPlayerActivityManager$maybeDelayReleaseStoryGrootPlayerOffUIThread$1";
    public final /* synthetic */ C52Q A00;

    public RO9(C52Q c52q) {
        this.A00 = c52q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C115635cD c115635cD;
        C52Q c52q = this.A00;
        if (!c52q.A0E.get() || (c115635cD = ((FbVpsController) C273418w.A0D(c52q.A05)).A0Y) == null) {
            return;
        }
        c115635cD.A0E();
    }
}
