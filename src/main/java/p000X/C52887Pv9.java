package p000X;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;

/* renamed from: X.Pv9 */
/* loaded from: classes10.dex */
public final class C52887Pv9 {
    public EGLSurface A00;
    public C53776Qat A01;
    public C53777Qau A02;
    public C53909QiR A03;
    public Object A04;
    public float[] A05;
    public int[] A06;

    public int A00() {
        EGLSurface eGLSurface;
        C53776Qat c53776Qat = this.A01;
        if (c53776Qat == null || c53776Qat.A03() || (eGLSurface = this.A00) == EGL14.EGL_NO_SURFACE) {
            return 0;
        }
        EGLDisplay eGLDisplay = c53776Qat.A02;
        int[] iArr = this.A06;
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12374, iArr, 1);
        return iArr[1];
    }

    public void A01() {
        C53776Qat c53776Qat = this.A01;
        if (c53776Qat == null || c53776Qat.A03() || this.A00 == EGL14.EGL_NO_SURFACE) {
            return;
        }
        synchronized (this.A04) {
            C53776Qat c53776Qat2 = this.A01;
            EGLDisplay eGLDisplay = c53776Qat2.A02;
            EGLSurface eGLSurface = this.A00;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, c53776Qat2.A01)) {
                throw AnonymousClass001.A0T("eglMakeCurrent failed");
            }
        }
    }

    public void A02() {
        C53776Qat c53776Qat = this.A01;
        if (c53776Qat != null && !c53776Qat.A03() && this.A00 != EGL14.EGL_NO_SURFACE) {
            synchronized (this.A04) {
                EGL14.eglDestroySurface(this.A01.A02, this.A00);
            }
        }
        C53777Qau c53777Qau = this.A02;
        if (c53777Qau != null) {
            c53777Qau.A01();
        }
        this.A01 = null;
        this.A02 = null;
        this.A00 = EGL14.EGL_NO_SURFACE;
    }

    public void A03() {
        C53776Qat c53776Qat = this.A01;
        if (c53776Qat == null || c53776Qat.A03() || this.A00 == EGL14.EGL_NO_SURFACE) {
            return;
        }
        synchronized (this.A04) {
            EGL14.eglSwapBuffers(this.A01.A02, this.A00);
        }
    }

    public void A04(long j) {
        C53777Qau c53777Qau;
        C53776Qat c53776Qat = this.A01;
        if (c53776Qat == null || c53776Qat.A03() || this.A00 == EGL14.EGL_NO_SURFACE || (c53777Qau = this.A02) == null) {
            return;
        }
        int i = c53777Qau.A0A;
        if (i != 0) {
            if (i != 2) {
                return;
            } else {
                j = this.A03.A02(j);
            }
        }
        synchronized (this.A04) {
            EGLExt.eglPresentationTimeANDROID(this.A01.A02, this.A00, j);
        }
    }
}
