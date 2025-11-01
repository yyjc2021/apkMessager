package p000X;

import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes10.dex */
public final class QX7 {
    public static final TEJ A06 = new TEJ();
    public WeakReference A00;
    public EGL10 A01;
    public EGLConfig A02;
    public EGLContext A03;
    public EGLDisplay A04;
    public EGLSurface A05;

    public static final void A00(QX7 qx7) {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = qx7.A05;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            return;
        }
        EGL10 egl10 = qx7.A01;
        if (egl10 != null) {
            egl10.eglMakeCurrent(qx7.A04, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
        AbstractC51382Os7 abstractC51382Os7 = (AbstractC51382Os7) qx7.A00.get();
        if (abstractC51382Os7 != null && abstractC51382Os7.A04 != null) {
            EGL10 egl102 = qx7.A01;
            EGLDisplay eGLDisplay = qx7.A04;
            EGLSurface eGLSurface3 = qx7.A05;
            if (egl102 != null) {
                egl102.eglDestroySurface(eGLDisplay, eGLSurface3);
            }
        }
        qx7.A05 = null;
    }
}
