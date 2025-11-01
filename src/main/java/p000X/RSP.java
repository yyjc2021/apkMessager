package p000X;

import java.util.UUID;

/* loaded from: classes10.dex */
public final class RSP implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$releaseEglSurface$1$1";
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A00;
    public final /* synthetic */ Runnable A01;

    public RSP(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS, Runnable runnable) {
        this.A00 = textureViewSurfaceTextureListenerC54163QxS;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A00;
        UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        InterfaceC56097Rvm interfaceC56097Rvm = textureViewSurfaceTextureListenerC54163QxS.A0Q;
        if (interfaceC56097Rvm != null) {
            interfaceC56097Rvm.detachCurrent();
        }
        InterfaceC56097Rvm interfaceC56097Rvm2 = textureViewSurfaceTextureListenerC54163QxS.A0Q;
        if (interfaceC56097Rvm2 != null) {
            interfaceC56097Rvm2.releaseSurface();
        }
        this.A01.run();
    }
}
