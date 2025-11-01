package org.webrtc;

import android.graphics.SurfaceTexture;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;
import p000X.C55140Rav;
import p000X.C55142Rax;
import p000X.InterfaceC56097Rvm;
import p000X.SurfaceHolderC54156QxK;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class EglBase10Impl implements InterfaceC56097Rvm {
    public static final C55142Rax A02 = new C55142Rax();
    public EGLSurface A00;
    public C55142Rax A01;

    private void A00() {
        if (this.A01 == A02) {
            throw AnonymousClass001.A0T("This object has been released");
        }
    }

    private void A01(Object obj) {
        if (!(obj instanceof SurfaceHolder) && !(obj instanceof SurfaceTexture)) {
            throw AnonymousClass001.A0P("Input must be either a SurfaceHolder or SurfaceTexture");
        }
        A00();
        EGLSurface eGLSurface = this.A00;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        C55142Rax c55142Rax = this.A01;
        EGL10 egl10 = c55142Rax.A01;
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(c55142Rax.A04, c55142Rax.A02, obj, new int[]{12344});
        this.A00 = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface != eGLSurface2) {
            return;
        }
        throw AbstractC50865Og0.A0N("Failed to create window surface: 0x", egl10.eglGetError(), egl10.eglGetError());
    }

    public static native long nativeGetCurrentNativeEGLContext();

    @Override // p000X.InterfaceC56097Rvm
    public EglBase$Context AlJ() {
        C55142Rax c55142Rax = this.A01;
        EGL10 egl10 = c55142Rax.A01;
        EGLContext eGLContext = c55142Rax.A03;
        EGLConfig eGLConfig = c55142Rax.A02;
        C55140Rav c55140Rav = new C55140Rav();
        c55140Rav.A00 = egl10;
        c55140Rav.A02 = eGLContext;
        c55140Rav.A01 = eGLConfig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55140Rav;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createDummyPbufferSurface() {
        A00();
        EGLSurface eGLSurface = this.A00;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        C55142Rax c55142Rax = this.A01;
        EGL10 egl10 = c55142Rax.A01;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(c55142Rax.A04, c55142Rax.A02, new int[]{12375, 1, 12374, 1, 12344});
        this.A00 = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != eGLSurface2) {
            return;
        }
        int iEglGetError = egl10.eglGetError();
        String hexString = Integer.toHexString(egl10.eglGetError());
        StringBuilder sbA0n = AnonymousClass001.A0n("Failed to create pixel buffer surface with size ");
        sbA0n.append(1);
        sbA0n.append("x");
        sbA0n.append(1);
        sbA0n.append(": 0x");
        throw new GLException(iEglGetError, AnonymousClass001.A0e(hexString, sbA0n));
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createSurface(Surface surface) {
        A01(new SurfaceHolderC54156QxK(surface, this));
    }

    @Override // p000X.InterfaceC56097Rvm
    public void detachCurrent() {
        EGLSurface eGLSurface;
        C55142Rax c55142Rax = this.A01;
        synchronized (InterfaceC56097Rvm.A00) {
            EGL10 egl10 = c55142Rax.A01;
            EGLDisplay eGLDisplay = c55142Rax.A04;
            eGLSurface = EGL10.EGL_NO_SURFACE;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT)) {
                throw AbstractC50865Og0.A0N("eglDetachCurrent failed: 0x", egl10.eglGetError(), egl10.eglGetError());
            }
        }
        c55142Rax.A00 = eGLSurface;
    }

    @Override // p000X.InterfaceC56097Rvm
    public boolean hasSurface() {
        return this.A00 != EGL10.EGL_NO_SURFACE;
    }

    @Override // p000X.InterfaceC56097Rvm
    public void makeCurrent() {
        A00();
        EGLSurface eGLSurface = this.A00;
        if (eGLSurface == EGL10.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't make current");
        }
        C55142Rax c55142Rax = this.A01;
        EGL10 egl10 = c55142Rax.A01;
        EGLContext eGLContextEglGetCurrentContext = egl10.eglGetCurrentContext();
        EGLContext eGLContext = c55142Rax.A03;
        if (eGLContextEglGetCurrentContext == eGLContext && c55142Rax.A00 == eGLSurface) {
            return;
        }
        synchronized (InterfaceC56097Rvm.A00) {
            if (!egl10.eglMakeCurrent(c55142Rax.A04, eGLSurface, eGLSurface, eGLContext)) {
                throw AbstractC50865Og0.A0N("eglMakeCurrent failed: 0x", egl10.eglGetError(), egl10.eglGetError());
            }
        }
        c55142Rax.A00 = eGLSurface;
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
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            C55142Rax c55142Rax = this.A01;
            c55142Rax.A01.eglDestroySurface(c55142Rax.A04, eGLSurface);
            this.A00 = eGLSurface2;
        }
    }

    @Override // p000X.InterfaceC56097Rvm
    public int surfaceHeight() {
        int[] iArr = new int[1];
        C55142Rax c55142Rax = this.A01;
        c55142Rax.A01.eglQuerySurface(c55142Rax.A04, this.A00, 12374, iArr);
        return AbstractC50863Ofy.A0G(iArr);
    }

    @Override // p000X.InterfaceC56097Rvm
    public int surfaceWidth() {
        int[] iArr = new int[1];
        C55142Rax c55142Rax = this.A01;
        c55142Rax.A01.eglQuerySurface(c55142Rax.A04, this.A00, 12375, iArr);
        return AbstractC50863Ofy.A0G(iArr);
    }

    @Override // p000X.InterfaceC56097Rvm
    public void swapBuffers() {
        A00();
        if (this.A00 == EGL10.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't swap buffers");
        }
        synchronized (InterfaceC56097Rvm.A00) {
            C55142Rax c55142Rax = this.A01;
            c55142Rax.A01.eglSwapBuffers(c55142Rax.A04, this.A00);
        }
    }

    @Override // p000X.InterfaceC56097Rvm
    public void createSurface(SurfaceTexture surfaceTexture) {
        A01(surfaceTexture);
    }
}
