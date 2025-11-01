package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class RSN implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$EglSurfaceCreation";
    public Object A00;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A01;

    public RSN(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS) {
        this.A01 = textureViewSurfaceTextureListenerC54163QxS;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        Object obj = this.A00;
        if (obj != null) {
            TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A01;
            UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
            InterfaceC56097Rvm interfaceC56097Rvm = textureViewSurfaceTextureListenerC54163QxS.A0Q;
            if (interfaceC56097Rvm != null && !interfaceC56097Rvm.hasSurface()) {
                if (obj instanceof Surface) {
                    interfaceC56097Rvm.createSurface((Surface) obj);
                } else {
                    if (!(obj instanceof SurfaceTexture)) {
                        throw C18P.A0d(obj, "Invalid surface: ", AnonymousClass001.A0k());
                    }
                    interfaceC56097Rvm.createSurface((SurfaceTexture) obj);
                }
                interfaceC56097Rvm.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }
    }
}
