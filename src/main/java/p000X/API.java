package p000X;

import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class API implements Runnable {
    public static final String __redex_internal_original_name = "LegacyMediaCaptureSink$getSurfaceTextureHelper$1";
    public final /* synthetic */ C8MW A00;

    public API(C8MW c8mw) {
        this.A00 = c8mw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTextureHelper surfaceTextureHelper = this.A00.A02;
        if (surfaceTextureHelper == null) {
            throw AnonymousClass001.A0O();
        }
        surfaceTextureHelper.returnTextureFrame();
    }
}
