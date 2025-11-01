package p000X;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: X.QpR */
/* loaded from: classes10.dex */
public final class C54108QpR implements SurfaceTexture.OnFrameAvailableListener {
    public float A00;
    public int A01;
    public int A02;
    public RectF A03;
    public SurfaceTexture A04;
    public Surface A05;
    public InterfaceC55907Rs9 A06;
    public C4KU A07;
    public C52599Pq6 A08;
    public C53499QKi A09;
    public Object A0A;
    public ByteBuffer A0B;
    public List A0C;
    public EGL10 A0D;
    public EGLContext A0E;
    public EGLDisplay A0F;
    public EGLSurface A0G;
    public boolean A0H;

    public final void A00() {
        EGLDisplay eGLDisplay = this.A0F;
        EGLSurface eGLSurface = this.A0G;
        EGLContext eGLContext = this.A0E;
        if (eGLDisplay != null && eGLSurface != null && eGLContext != null && !this.A0D.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext)) {
            throw AnonymousClass001.A0T("eglMakeCurrent failed");
        }
    }

    public final void A01() {
        C53499QKi c53499QKi = this.A09;
        if (c53499QKi != null) {
            QPw qPw = c53499QKi.A02;
            if (qPw != null) {
                AbstractC50864Ofz.A1J(qPw.A00);
                c53499QKi.A02 = null;
            }
            List list = c53499QKi.A04;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22245AiP) it.next()).CYe();
                }
            }
        }
        EGLDisplay eGLDisplay = this.A0F;
        if (eGLDisplay != null && eGLDisplay != EGL10.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = this.A0G;
            if (eGLSurface != null) {
                this.A0D.eglDestroySurface(eGLDisplay, eGLSurface);
            }
            EGLContext eGLContext = this.A0E;
            if (eGLContext != null) {
                this.A0D.eglDestroyContext(eGLDisplay, eGLContext);
            }
            EGL10 egl10 = this.A0D;
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
            egl10.eglTerminate(eGLDisplay);
        }
        this.A0F = EGL10.EGL_NO_DISPLAY;
        this.A0E = EGL10.EGL_NO_CONTEXT;
        this.A0G = EGL10.EGL_NO_SURFACE;
        Surface surface = this.A05;
        if (surface != null) {
            surface.release();
        }
        this.A09 = null;
        this.A05 = null;
        this.A04 = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Object obj = this.A0A;
        synchronized (obj) {
            if (this.A0H) {
                throw AnonymousClass001.A0T("mFrameAvailable already set, frame could be dropped");
            }
            this.A0H = true;
            obj.notifyAll();
        }
    }
}
