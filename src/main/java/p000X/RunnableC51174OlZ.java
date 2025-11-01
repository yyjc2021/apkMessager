package p000X;

import com.facebook.video.exoserviceclient.FbVpsController;

/* renamed from: X.OlZ */
/* loaded from: classes10.dex */
public final class RunnableC51174OlZ implements Runnable {
    public static final String __redex_internal_original_name = "OptimizedPlayerActivityManager$maybeReleaseStoryGrootPlayerOffUIThread$1";
    public final /* synthetic */ C52Q A00;

    public RunnableC51174OlZ(C52Q c52q) {
        this.A00 = c52q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C115635cD c115635cD = ((FbVpsController) C273418w.A0D(this.A00.A05)).A0Y;
        if (c115635cD != null) {
            c115635cD.A0E();
        }
    }
}
