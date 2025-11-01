package p000X;

import android.graphics.SurfaceTexture;

/* loaded from: classes10.dex */
public final class ROG implements Runnable {
    public static final String __redex_internal_original_name = "GrootReuseTextureViewListenerImpl$onSurfaceTextureAvailable$1$1";
    public final /* synthetic */ SurfaceTexture A00;

    public ROG(SurfaceTexture surfaceTexture) {
        this.A00 = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.release();
    }
}
