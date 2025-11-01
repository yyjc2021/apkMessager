package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import java.util.List;

/* renamed from: X.QpV */
/* loaded from: classes10.dex */
public final class C54110QpV implements SurfaceTexture.OnFrameAvailableListener {
    public final C8F9 A00;
    public final Qlt A01;
    public final C53776Qat A02;
    public final C53756QaP A03;
    public final C53909QiR A04;
    public final Object A05;

    public C54110QpV(Object obj) {
        this.A05 = obj;
        C53776Qat c53776Qat = new C53776Qat(obj);
        this.A02 = c53776Qat;
        this.A00 = AbstractC50863Ofy.A0U();
        c53776Qat.A01();
        this.A01 = new Qlt();
        this.A03 = new C53756QaP(c53776Qat, obj);
        this.A04 = new C53909QiR();
    }

    public synchronized void A00() {
        if (!this.A02.A03()) {
            this.A03.A01();
        }
    }

    public synchronized void A01() {
        SurfaceTexture surfaceTexture;
        C53776Qat c53776Qat = this.A02;
        if (!c53776Qat.A03()) {
            C53756QaP c53756QaP = this.A03;
            C53777Qau c53777Qau = c53756QaP.A07;
            c53756QaP.A07 = null;
            if (c53777Qau != null) {
                synchronized (c53777Qau) {
                    if (c53756QaP.A08 && (surfaceTexture = c53777Qau.A0C) != null) {
                        surfaceTexture.setOnFrameAvailableListener(null);
                    }
                    c53777Qau.A01();
                    c53756QaP.A08 = false;
                }
            }
            C8F9 c8f9 = this.A00;
            List list = c8f9.A00;
            c8f9.A00();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((C52887Pv9) list.get(i)).A02();
            }
            Qlt qlt = this.A01;
            QKV qkv = qlt.A00;
            if (qkv != null) {
                GLES20.glDeleteProgram(qkv.A00);
                qkv.A00 = -1;
                qlt.A00 = null;
            }
            c53776Qat.A02();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0096  */
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        int i;
        int i2;
        float[] fArr;
        int i3;
        int iA00;
        Qlt qlt;
        int i4;
        int i5;
        EGLSurface eGLSurface;
        C53776Qat c53776Qat = this.A02;
        if (!c53776Qat.A03()) {
            C53756QaP c53756QaP = this.A03;
            if (c53756QaP.A03(surfaceTexture) && !c53776Qat.A03()) {
                List list = this.A00.A00;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    C52887Pv9 c52887Pv9 = (C52887Pv9) list.get(i6);
                    C53777Qau c53777Qau = c52887Pv9.A02;
                    if (c53777Qau != null) {
                        synchronized (c53777Qau) {
                            if (c53777Qau.A04(this.A04.A02(c53756QaP.A06), c53756QaP.A06)) {
                                try {
                                    c52887Pv9.A01();
                                    i = c53756QaP.A05;
                                    i2 = c53756QaP.A04;
                                    fArr = c53756QaP.A01;
                                    C53776Qat c53776Qat2 = c52887Pv9.A01;
                                    if (c53776Qat2 == null || c53776Qat2.A03() || (eGLSurface = c52887Pv9.A00) == EGL14.EGL_NO_SURFACE) {
                                        i3 = 0;
                                    } else {
                                        EGLDisplay eGLDisplay = c53776Qat2.A02;
                                        int[] iArr = c52887Pv9.A06;
                                        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0);
                                        i3 = iArr[0];
                                    }
                                    iA00 = c52887Pv9.A00();
                                    float[] fArr2 = c52887Pv9.A05;
                                    int length = fArr2.length;
                                    if (16 == length) {
                                        int i7 = 0;
                                        do {
                                            fArr2[i7] = fArr[i7];
                                            i7++;
                                        } while (i7 < length);
                                        C53777Qau c53777Qau2 = c52887Pv9.A02;
                                        if (c53777Qau2 != null) {
                                            c53777Qau2.A03(fArr2);
                                        }
                                        fArr = fArr2;
                                    }
                                    qlt = this.A01;
                                    i4 = c53756QaP.A00;
                                    i5 = c53777Qau.A09;
                                } catch (RuntimeException unused) {
                                } catch (Throwable th) {
                                    c53776Qat.A01();
                                    throw th;
                                }
                                if (c53756QaP.A09) {
                                    boolean z = c53777Qau.A0E;
                                    qlt.A03(fArr, i4, i, i2, i3, iA00, i5, z);
                                    c52887Pv9.A04(c53756QaP.A06);
                                    c52887Pv9.A03();
                                    c53776Qat.A01();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C54110QpV() {
        this(AnonymousClass001.A0S());
    }
}
