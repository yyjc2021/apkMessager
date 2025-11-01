package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* renamed from: X.RTz */
/* loaded from: classes10.dex */
public final class RunnableC54946RTz implements Runnable {
    public static final String __redex_internal_original_name = "GrootBaseTextureViewListenerImpl$onSurfaceTextureDestroyed$surfaceReleaseRunnable$1";
    public final /* synthetic */ SurfaceTexture A00;
    public final /* synthetic */ Surface A01;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC50995OiF A02;

    public RunnableC54946RTz(SurfaceTexture surfaceTexture, Surface surface, TextureViewSurfaceTextureListenerC50995OiF textureViewSurfaceTextureListenerC50995OiF) {
        this.A01 = surface;
        this.A02 = textureViewSurfaceTextureListenerC50995OiF;
        this.A00 = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Surface surface = this.A01;
        if (surface != null) {
            this.A02.A06.CYj(surface);
            if (surface.isValid()) {
                surface.release();
            }
        }
        InterfaceC55969RtS interfaceC55969RtS = this.A02.A06;
        SurfaceTexture surfaceTexture = this.A00;
        interfaceC55969RtS.CYo(surfaceTexture);
        surfaceTexture.release();
    }
}
