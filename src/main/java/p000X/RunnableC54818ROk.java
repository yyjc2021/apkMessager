package p000X;

/* renamed from: X.ROk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54818ROk implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$eglExceptionCallback$1";
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A00;

    public RunnableC54818ROk(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS) {
        this.A00 = textureViewSurfaceTextureListenerC54163QxS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A00;
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
            textureViewSurfaceTextureListenerC54163QxS.A0R = null;
        }
    }
}
