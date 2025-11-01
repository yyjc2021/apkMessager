package p000X;

/* loaded from: classes10.dex */
public final class RRD implements Runnable {
    public static final String __redex_internal_original_name = "ExperimentalCameraFragment$setCameraPreviewVisibility$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51409Osh A01;

    public RRD(C51409Osh c51409Osh, int i) {
        this.A01 = c51409Osh;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A01.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.setVisibility(this.A00);
    }
}
