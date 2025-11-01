package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;

/* renamed from: X.QaP */
/* loaded from: classes10.dex */
public final class C53756QaP {
    public final int A00;
    public final float[] A01 = AbstractC50863Ofy.A1Y();
    public final C53776Qat A02;
    public final Object A03;
    public volatile int A04;
    public volatile int A05;
    public volatile long A06;
    public volatile C53777Qau A07;
    public volatile boolean A08;
    public volatile boolean A09;

    public C53756QaP(C53776Qat c53776Qat, Object obj) {
        this.A02 = c53776Qat;
        this.A03 = obj;
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        A00("glGenTextures");
        int i = iArr[0];
        GLES20.glBindTexture(36197, i);
        A00(AbstractC10760Rg.A0V("glBindTexture ", i));
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        A00("glTexParameter");
        this.A00 = i;
    }

    public static void A00(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String strA0k = AbstractC10760Rg.A0k(str, ": glError 0x", Integer.toHexString(iGlGetError));
        Log.e("EglSurfaceInput", strA0k);
        throw AnonymousClass001.A0T(strA0k);
    }

    public void A01() {
        C53777Qau c53777Qau = this.A07;
        this.A07 = null;
        if (c53777Qau != null) {
            synchronized (c53777Qau) {
                try {
                    SurfaceTexture surfaceTexture = c53777Qau.A0C;
                    if (surfaceTexture != null) {
                        this.A02.A01();
                        synchronized (this.A03) {
                            surfaceTexture.detachFromGLContext();
                        }
                        if (this.A08) {
                            surfaceTexture.setOnFrameAvailableListener(null);
                        }
                    }
                } catch (RuntimeException unused) {
                }
            }
            this.A08 = false;
        }
    }

    public void A02(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, C53777Qau c53777Qau) {
        SurfaceTexture surfaceTexture;
        if (c53777Qau != this.A07) {
            A01();
            synchronized (c53777Qau) {
                try {
                    surfaceTexture = c53777Qau.A0C;
                } catch (RuntimeException unused) {
                }
                if (surfaceTexture == null) {
                    return;
                }
                if (onFrameAvailableListener != null) {
                    this.A02.A01();
                    surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener);
                    synchronized (this.A03) {
                        surfaceTexture.updateTexImage();
                    }
                }
                this.A07 = c53777Qau;
                this.A08 = AnonymousClass001.A1S(onFrameAvailableListener);
            }
        }
    }

    public boolean A03(SurfaceTexture surfaceTexture) {
        long timestamp;
        C53777Qau c53777Qau = this.A07;
        if (c53777Qau != null) {
            if (surfaceTexture == null) {
                surfaceTexture = c53777Qau.A0C;
            }
            if (c53777Qau.A0C == surfaceTexture) {
                try {
                    this.A02.A01();
                    synchronized (this.A03) {
                        try {
                            synchronized (c53777Qau) {
                                SurfaceTexture surfaceTexture2 = c53777Qau.A0C;
                                if (surfaceTexture2 != null) {
                                    surfaceTexture2.updateTexImage();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (c53777Qau) {
                        try {
                            SurfaceTexture surfaceTexture3 = c53777Qau.A0C;
                            timestamp = surfaceTexture3 != null ? surfaceTexture3.getTimestamp() : 0L;
                        } finally {
                        }
                    }
                    this.A06 = timestamp;
                    this.A05 = c53777Qau.A0B;
                    this.A04 = c53777Qau.A06;
                    this.A09 = c53777Qau.A0F;
                    float[] fArr = this.A01;
                    synchronized (c53777Qau) {
                        try {
                            SurfaceTexture surfaceTexture4 = c53777Qau.A0C;
                            if (surfaceTexture4 != null) {
                                surfaceTexture4.getTransformMatrix(fArr);
                            } else {
                                Matrix.setIdentityM(fArr, 0);
                            }
                            c53777Qau.A03(fArr);
                        } finally {
                        }
                    }
                    return true;
                } catch (RuntimeException unused) {
                    return false;
                }
            }
        }
        return false;
    }
}
