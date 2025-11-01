package p000X;

import android.view.SurfaceHolder;

/* loaded from: classes10.dex */
public final class ROE implements Runnable {
    public static final String __redex_internal_original_name = "GrootControlSurfaceViewListenerImpl$surfaceCreated$1";
    public final /* synthetic */ SurfaceHolder A00;

    public ROE(SurfaceHolder surfaceHolder) {
        this.A00 = surfaceHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.getSurface().release();
    }
}
