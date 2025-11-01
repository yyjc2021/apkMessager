package p000X;

import android.view.Surface;

/* renamed from: X.RRv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54896RRv implements Runnable {
    public static final String __redex_internal_original_name = "GrootBaseSurfaceViewListenerImpl$surfaceDestroyed$surfaceReleaseRunnable$1";
    public final /* synthetic */ Surface A00;
    public final /* synthetic */ SurfaceHolderCallbackC54152QxE A01;

    public RunnableC54896RRv(Surface surface, SurfaceHolderCallbackC54152QxE surfaceHolderCallbackC54152QxE) {
        this.A00 = surface;
        this.A01 = surfaceHolderCallbackC54152QxE;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Surface surface = this.A00;
        if (surface.isValid()) {
            new C50888OgQ(surface, 41).invoke();
        }
    }
}
