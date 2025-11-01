package p000X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;

/* renamed from: X.8Fs, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Fs {
    public EGLConfig A00;
    public EGLContext A01;
    public EGLDisplay A02;

    public C8Fs() {
        this.A02 = EGL14.EGL_NO_DISPLAY;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        this.A01 = eGLContext;
        this.A00 = null;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.A02 = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw AnonymousClass001.A0T(AnonymousClass000.A00(265));
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.A02 = null;
            throw AnonymousClass001.A0T(AnonymousClass000.A00(266));
        }
        EGLContext eGLContextEglCreateContext = this.A01;
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(this.A02, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 24, 12352, 4, 12344, 0, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig != null) {
                    eGLContextEglCreateContext = EGL14.eglCreateContext(this.A02, eGLConfig, eGLContext, new int[]{12440, 2, 12344}, 0);
                    int iEglGetError = EGL14.eglGetError();
                    if (iEglGetError != 12288) {
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("eglCreateContext", ": EGL error: 0x", Integer.toHexString(iEglGetError)));
                    }
                    this.A00 = eGLConfig;
                    this.A01 = eGLContextEglCreateContext;
                }
            } else {
                Log.w("MsqrdEglCore", AbstractC10760Rg.A0i("unable to find RGB8888 / ", " EGLConfig", 2));
            }
            throw AnonymousClass001.A0T("Unable to find a suitable EGLConfig");
        }
        EGL14.eglQueryContext(this.A02, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public void A00() {
        EGLDisplay eGLDisplay = this.A02;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.A02, this.A01);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.A02);
        }
        this.A02 = EGL14.EGL_NO_DISPLAY;
        this.A01 = EGL14.EGL_NO_CONTEXT;
        this.A00 = null;
    }

    public void finalize() {
        int iA03 = C0DX.A03(255195248);
        try {
            if (this.A02 != EGL14.EGL_NO_DISPLAY) {
                Log.w("MsqrdEglCore", "WARNING: EglCore was not explicitly released -- state may be leaked");
                A00();
            }
            C0DX.A09(-2142516294, iA03);
        } catch (Throwable th) {
            C0DX.A09(-1350532420, iA03);
            throw th;
        }
    }
}
