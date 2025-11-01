package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.view.Surface;
import org.webrtc.EglBase$Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Raz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55143Raz implements InterfaceC56097Rvm {
    public static final C55141Raw A02 = new C55141Raw();
    public EGLSurface A00 = EGL14.EGL_NO_SURFACE;
    public C55141Raw A01;

    public C55143Raz(EGLContext eGLContext, int[] iArr) {
        this.A01 = new C55141Raw(eGLContext, iArr);
    }

    private void A00() {
        if (this.A01 == A02) {
            throw AnonymousClass001.A0T("This object has been released");
        }
    }

    private void A01(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw AnonymousClass001.A0P("Input must be either a Surface or SurfaceTexture");
        }
        A00();
        if (this.A00 != EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        C55141Raw c55141Raw = this.A01;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c55141Raw.A03, c55141Raw.A01, obj, new int[]{12344}, 0);
        this.A00 = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        throw AbstractC50865Og0.A0N("Failed to create window surface: 0x", EGL14.eglGetError(), EGL14.eglGetError());
    }

    @Override // p000X.InterfaceC56097Rvm
    public /* bridge */ /* synthetic */ EglBase$Context AlJ() {
        EGLContext eGLContext = this.A01.A02;
        C55139Rau c55139Rau = new C55139Rau();
        c55139Rau.A00 = eGLContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55139Rau;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createDummyPbufferSurface() {
        A00();
        if (this.A00 != EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        C55141Raw c55141Raw = this.A01;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(c55141Raw.A03, c55141Raw.A01, new int[]{12375, 1, 12374, 1, 12344}, 0);
        this.A00 = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        int iEglGetError = EGL14.eglGetError();
        String hexString = Integer.toHexString(EGL14.eglGetError());
        StringBuilder sbA0n = AnonymousClass001.A0n("Failed to create pixel buffer surface with size ");
        sbA0n.append(1);
        sbA0n.append("x");
        sbA0n.append(1);
        sbA0n.append(": 0x");
        throw new GLException(iEglGetError, AnonymousClass001.A0e(hexString, sbA0n));
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createSurface(SurfaceTexture surfaceTexture) {
        A01(surfaceTexture);
    }

    @Override // p000X.InterfaceC56097Rvm
    public void detachCurrent() {
        C55141Raw c55141Raw = this.A01;
        synchronized (InterfaceC56097Rvm.A00) {
            EGLDisplay eGLDisplay = c55141Raw.A03;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
                throw AbstractC50865Og0.A0N("eglDetachCurrent failed: 0x", EGL14.eglGetError(), EGL14.eglGetError());
            }
        }
        c55141Raw.A00 = EGL14.EGL_NO_SURFACE;
    }

    @Override // p000X.InterfaceC56097Rvm
    public boolean hasSurface() {
        return this.A00 != EGL14.EGL_NO_SURFACE;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void makeCurrent() {
        A00();
        EGLSurface eGLSurface = this.A00;
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't make current");
        }
        C55141Raw c55141Raw = this.A01;
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLContext eGLContext = c55141Raw.A02;
        if (eGLContextEglGetCurrentContext == eGLContext && c55141Raw.A00 == eGLSurface) {
            return;
        }
        synchronized (InterfaceC56097Rvm.A00) {
            if (!EGL14.eglMakeCurrent(c55141Raw.A03, eGLSurface, eGLSurface, eGLContext)) {
                throw AbstractC50865Og0.A0N("eglMakeCurrent failed: 0x", EGL14.eglGetError(), EGL14.eglGetError());
            }
        }
        c55141Raw.A00 = eGLSurface;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void release() {
        A00();
        releaseSurface();
        this.A01.release();
        this.A01 = A02;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void releaseSurface() {
        EGLSurface eGLSurface = this.A00;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.A01.A03, eGLSurface);
            this.A00 = EGL14.EGL_NO_SURFACE;
        }
    }

    @Override // p000X.InterfaceC56097Rvm
    public int surfaceHeight() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.A01.A03, this.A00, 12374, iArr, 0);
        return iArr[0];
    }

    @Override // p000X.InterfaceC56097Rvm
    public int surfaceWidth() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.A01.A03, this.A00, 12375, iArr, 0);
        return iArr[0];
    }

    @Override // p000X.InterfaceC56097Rvm
    public void swapBuffers() {
        A00();
        if (this.A00 == EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't swap buffers");
        }
        synchronized (InterfaceC56097Rvm.A00) {
            EGL14.eglSwapBuffers(this.A01.A03, this.A00);
        }
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createSurface(Surface surface) {
        A01(surface);
    }
}
