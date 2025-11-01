package p000X;

import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.OjA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51048OjA {
    public C8DN A01;
    public final C8DN A02;
    public EGLSurface A00 = EGL14.EGL_NO_SURFACE;
    public final int[] A05 = new int[1];
    public final int[] A04 = new int[1];
    public final AtomicBoolean A03 = new AtomicBoolean();

    public AbstractC51048OjA(C8DN c8dn) {
        this.A01 = c8dn;
        this.A02 = c8dn;
    }

    public int A00() {
        C8DN c8dn = this.A01;
        EGLSurface eGLSurface = this.A00;
        int[] iArr = this.A04;
        EGL14.eglQuerySurface(c8dn.A04, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public int A01() {
        C8DN c8dn = this.A01;
        EGLSurface eGLSurface = this.A00;
        int[] iArr = this.A05;
        EGL14.eglQuerySurface(c8dn.A04, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    public void A02() {
        AtomicBoolean atomicBoolean = this.A03;
        if (atomicBoolean.compareAndSet(false, true)) {
            EGLSurface eGLSurface = this.A00;
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.A01.A04, eGLSurface);
            }
            this.A00 = EGL14.EGL_NO_SURFACE;
            atomicBoolean.set(false);
        }
    }

    public void A03() {
        C8DN c8dn = this.A01;
        EGLSurface eGLSurface = this.A00;
        Object obj = c8dn.A07;
        if (obj == null) {
            EGL14.eglSwapBuffers(c8dn.A04, eGLSurface);
        } else {
            synchronized (obj) {
                EGL14.eglSwapBuffers(c8dn.A04, eGLSurface);
            }
        }
    }

    public void A04(long j) {
        C8DN c8dn = this.A01;
        EGLExt.eglPresentationTimeANDROID(c8dn.A04, this.A00, j);
    }

    public boolean A05() {
        boolean zA07;
        C8DN c8dn = this.A01;
        EGLSurface eGLSurface = this.A00;
        Object obj = c8dn.A07;
        if (obj == null) {
            return C8DN.A07(eGLSurface, eGLSurface, c8dn);
        }
        synchronized (obj) {
            zA07 = C8DN.A07(eGLSurface, eGLSurface, c8dn);
        }
        return zA07;
    }
}
