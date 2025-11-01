package p000X;

import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class APP implements Runnable {
    public static final String __redex_internal_original_name = "RsysScreenShareViewCoordMediaCaptureSink$surfaceTextureReleaseCallback$2$1";
    public final /* synthetic */ AHX A00;

    public APP(AHX ahx) {
        this.A00 = ahx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((SurfaceTextureHelper) this.A00.A03.getValue()).returnTextureFrame();
    }
}
