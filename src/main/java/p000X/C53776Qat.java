package p000X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;
import android.view.Surface;
import org.webrtc.legacy.opengl.EglCore;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qat */
/* loaded from: classes10.dex */
public final class C53776Qat {
    public static final Object A05 = AnonymousClass001.A0S();
    public static final int[] A06 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12610, 1, 12344};
    public EGLConfig A00;
    public EGLContext A01;
    public EGLDisplay A02;
    public EGLSurface A03;
    public final Object A04;

    public C53776Qat(Object obj) {
        EGLConfig eGLConfig;
        this.A04 = obj;
        synchronized (obj) {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.A02 = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw AnonymousClass001.A0T("unable to get EGL14 display");
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                this.A02 = EGL14.EGL_NO_DISPLAY;
                throw AnonymousClass001.A0T("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(this.A02, A06, 0, eGLConfigArr, 0, 1, new int[1], 0) || (eGLConfig = eGLConfigArr[0]) == null) {
                throw AnonymousClass001.A0T(AbstractC165597oP.A00(392));
            }
            this.A00 = eGLConfig;
            this.A01 = EGL14.eglCreateContext(this.A02, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError != 12288 || this.A01 == null) {
                throw AbstractC50865Og0.A0q("eglCreateContext: EGL error: 0x", iEglGetError);
            }
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.A02, this.A00, new int[]{12375, 1, 12374, 1, 12344}, 0);
            this.A03 = eGLSurfaceEglCreatePbufferSurface;
            if (eGLSurfaceEglCreatePbufferSurface == null || EGL14.eglGetError() != 12288) {
                this.A03 = EGL14.EGL_NO_SURFACE;
            }
        }
    }

    public C52887Pv9 A00(C53777Qau c53777Qau) {
        try {
            if (c53777Qau.A00() != null && !A03()) {
                Object obj = this.A04;
                C52887Pv9 c52887Pv9 = new C52887Pv9();
                c52887Pv9.A00 = EGL14.EGL_NO_SURFACE;
                c52887Pv9.A04 = obj;
                c52887Pv9.A01 = this;
                c52887Pv9.A02 = c53777Qau;
                c52887Pv9.A05 = AbstractC50863Ofy.A1Y();
                c52887Pv9.A06 = AbstractC36435HSq.A1Z();
                c52887Pv9.A03 = new C53909QiR();
                if (this.A00 != null) {
                    int[] iArr = {12344};
                    Surface surfaceA00 = c53777Qau.A00();
                    if (surfaceA00 != null) {
                        synchronized (obj) {
                            C53776Qat c53776Qat = c52887Pv9.A01;
                            c52887Pv9.A00 = EGL14.eglCreateWindowSurface(c53776Qat.A02, c53776Qat.A00, surfaceA00, iArr, 0);
                        }
                    }
                    if (c52887Pv9.A00 == null || EGL14.eglGetError() != 12288) {
                        c52887Pv9.A00 = EGL14.EGL_NO_SURFACE;
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52887Pv9;
            }
        } catch (RuntimeException unused) {
        }
        return null;
    }

    public void A01() {
        synchronized (this.A04) {
            EGLDisplay eGLDisplay = this.A02;
            EGLSurface eGLSurface = this.A03;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.A01)) {
                throw AnonymousClass001.A0T("eglMakeCurrent failed");
            }
        }
    }

    public void A02() {
        if (this.A02 != EGL14.EGL_NO_DISPLAY) {
            synchronized (this.A04) {
                EGLSurface eGLSurface = this.A03;
                if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                    EGL14.eglDestroySurface(this.A02, eGLSurface);
                }
                AbstractC50863Ofy.A1G(this.A02);
                EGL14.eglDestroyContext(this.A02, this.A01);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(this.A02);
            }
        }
        this.A02 = EGL14.EGL_NO_DISPLAY;
        this.A01 = EGL14.EGL_NO_CONTEXT;
        this.A00 = null;
        this.A03 = EGL14.EGL_NO_SURFACE;
    }

    public boolean A03() {
        return this.A02 == EGL14.EGL_NO_DISPLAY;
    }

    public void finalize() {
        int iA03 = C0DX.A03(756216457);
        try {
            if (this.A02 != EGL14.EGL_NO_DISPLAY) {
                Log.w(EglCore.TAG, "WARNING: EglCore14 was not explicitly released -- state may be leaked");
                A02();
            }
            C0DX.A09(1004452702, iA03);
        } catch (Throwable th) {
            C0DX.A09(1278263605, iA03);
            throw th;
        }
    }
}
