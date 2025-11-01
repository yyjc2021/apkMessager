package p000X;

import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes10.dex */
public final class QX8 {
    public static final TEK A06 = new TEK();
    public WeakReference A00;
    public EGL10 A01;
    public EGLConfig A02;
    public EGLContext A03;
    public EGLDisplay A04;
    public EGLSurface A05;

    public static final void A00(QX8 qx8) {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = qx8.A05;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            return;
        }
        EGL10 egl10 = qx8.A01;
        if (egl10 != null) {
            egl10.eglMakeCurrent(qx8.A04, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
        AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os9 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) qx8.A00.get();
        if (abstractTextureViewSurfaceTextureListenerC51384Os9 != null && abstractTextureViewSurfaceTextureListenerC51384Os9.A04 != null) {
            EGL10 egl102 = qx8.A01;
            EGLDisplay eGLDisplay = qx8.A04;
            EGLSurface eGLSurface3 = qx8.A05;
            if (egl102 != null) {
                egl102.eglDestroySurface(eGLDisplay, eGLSurface3);
            }
        }
        qx8.A05 = null;
    }
}
