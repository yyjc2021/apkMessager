package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class QZk {
    public C52887Pv9 A00;
    public C52887Pv9 A01;
    public final SurfaceTexture.OnFrameAvailableListener A02 = new C51049OjB(this, 3);
    public final C53776Qat A03;
    public final C53756QaP A04;
    public final Qlt A05;
    public final C53909QiR A06;

    public QZk() {
        Object obj = C53776Qat.A05;
        C53776Qat c53776Qat = new C53776Qat(obj);
        this.A03 = c53776Qat;
        c53776Qat.A01();
        this.A05 = new Qlt();
        this.A04 = new C53756QaP(c53776Qat, obj);
        this.A06 = new C53909QiR();
    }

    public static void A00(QZk qZk, C52887Pv9 c52887Pv9) {
        C53777Qau c53777Qau;
        C53776Qat c53776Qat;
        int i;
        EGLSurface eGLSurface;
        if (c52887Pv9 == null || (c53777Qau = c52887Pv9.A02) == null) {
            return;
        }
        synchronized (c53777Qau) {
            C53909QiR c53909QiR = qZk.A06;
            C53756QaP c53756QaP = qZk.A04;
            long jA02 = c53909QiR.A02(c53756QaP.A06);
            if (c53777Qau.A04(jA02, c53756QaP.A06)) {
                try {
                    c52887Pv9.A01();
                    Qlt qlt = qZk.A05;
                    int i2 = c53756QaP.A00;
                    float[] fArr = c53756QaP.A01;
                    int i3 = c53756QaP.A05;
                    int i4 = c53756QaP.A04;
                    C53776Qat c53776Qat2 = c52887Pv9.A01;
                    if (c53776Qat2 == null || c53776Qat2.A03() || (eGLSurface = c52887Pv9.A00) == EGL14.EGL_NO_SURFACE) {
                        i = 0;
                    } else {
                        EGLDisplay eGLDisplay = c53776Qat2.A02;
                        int[] iArr = c52887Pv9.A06;
                        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0);
                        i = iArr[0];
                    }
                    qlt.A03(fArr, i2, i3, i4, i, c52887Pv9.A00(), 0, false);
                    c52887Pv9.A04(jA02);
                    c52887Pv9.A03();
                    c53776Qat = qZk.A03;
                } catch (RuntimeException unused) {
                    c53776Qat = qZk.A03;
                } catch (Throwable th) {
                    qZk.A03.A01();
                    throw th;
                }
                c53776Qat.A01();
            }
        }
    }

    public synchronized void A01() {
        C53776Qat c53776Qat = this.A03;
        if (!c53776Qat.A03()) {
            C53756QaP c53756QaP = this.A04;
            C53777Qau c53777Qau = c53756QaP.A07;
            if (c53777Qau != null) {
                c53756QaP.A01();
                c53777Qau.A01();
            }
            C52887Pv9 c52887Pv9 = this.A01;
            if (c52887Pv9 != null) {
                c52887Pv9.A02();
            }
            this.A01 = null;
            C52887Pv9 c52887Pv92 = this.A00;
            if (c52887Pv92 != null) {
                c52887Pv92.A02();
            }
            this.A00 = null;
            Qlt qlt = this.A05;
            QKV qkv = qlt.A00;
            if (qkv != null) {
                GLES20.glDeleteProgram(qkv.A00);
                qkv.A00 = -1;
                qlt.A00 = null;
            }
            c53776Qat.A02();
        }
    }

    public synchronized void A02(Surface surface) {
        C53776Qat c53776Qat = this.A03;
        if (!c53776Qat.A03()) {
            C52887Pv9 c52887Pv9 = this.A00;
            if (c52887Pv9 != null) {
                c52887Pv9.A02();
            }
            this.A00 = null;
            if (surface != null) {
                this.A00 = c53776Qat.A00(new C53777Qau(surface, false));
            }
        }
    }
}
