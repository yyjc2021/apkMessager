package p000X;

import android.opengl.GLES20;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RSO implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$release$1$1";
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A00;
    public final /* synthetic */ CountDownLatch A01;

    public RSO(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS, CountDownLatch countDownLatch) {
        this.A00 = textureViewSurfaceTextureListenerC54163QxS;
        this.A01 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = InterfaceC56097Rvm.A00;
        C24750yX.A0D(obj);
        synchronized (obj) {
            GLES20.glUseProgram(0);
        }
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A00;
        UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        InterfaceC55926RsZ interfaceC55926RsZ = textureViewSurfaceTextureListenerC54163QxS.A0T;
        if (interfaceC55926RsZ != null) {
            interfaceC55926RsZ.release();
        }
        textureViewSurfaceTextureListenerC54163QxS.A0T = null;
        textureViewSurfaceTextureListenerC54163QxS.A0W.A02();
        textureViewSurfaceTextureListenerC54163QxS.A0S.A00();
        TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "eglBase detach and release.");
        InterfaceC56097Rvm interfaceC56097Rvm = textureViewSurfaceTextureListenerC54163QxS.A0Q;
        if (interfaceC56097Rvm != null) {
            interfaceC56097Rvm.detachCurrent();
        }
        InterfaceC56097Rvm interfaceC56097Rvm2 = textureViewSurfaceTextureListenerC54163QxS.A0Q;
        if (interfaceC56097Rvm2 != null) {
            interfaceC56097Rvm2.release();
        }
        textureViewSurfaceTextureListenerC54163QxS.A0Q = null;
        textureViewSurfaceTextureListenerC54163QxS.A0O.clear();
        textureViewSurfaceTextureListenerC54163QxS.A0N.clear();
        this.A01.countDown();
    }
}
