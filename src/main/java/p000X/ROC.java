package p000X;

import android.view.Surface;

/* loaded from: classes10.dex */
public final class ROC implements Runnable {
    public static final String __redex_internal_original_name = "GrootControlSurfaceViewControllerImpl$releaseWarmSurface$1";
    public final /* synthetic */ C54524R9l A00;

    public ROC(C54524R9l c54524R9l) {
        this.A00 = c54524R9l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54524R9l c54524R9l = this.A00;
        Surface surface = c54524R9l.A08;
        if (surface != null) {
            surface.release();
        }
        c54524R9l.A08 = null;
    }
}
