package p000X;

/* loaded from: classes10.dex */
public final class RRC implements Runnable {
    public static final String __redex_internal_original_name = "CameraFragment$setCameraPreviewVisibility$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51408Osg A01;

    public RRC(C51408Osg c51408Osg, int i) {
        this.A01 = c51408Osg;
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
