package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.facebook.videolite.transcoder.resizer.DummySurface;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.Oro, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerThreadC51368Oro extends HandlerThread implements Handler.Callback {
    public static final String __redex_internal_original_name = "DummySurface$DummySurfaceThread";
    public Handler A00;
    public DummySurface A01;
    public RWV A02;
    public Error A03;
    public RuntimeException A04;

    public HandlerThreadC51368Oro() {
        super("DummySurface");
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        RWV rwv;
        RWV rwv2;
        C24750yX.A0G(message, 0);
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    rwv = this.A02;
                } catch (Error e) {
                    this.A03 = e;
                } catch (RuntimeException e2) {
                    this.A04 = e2;
                }
                if (rwv != null) {
                    EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                    if (eGLDisplayEglGetDisplay == null) {
                        throw new C55167Rbg("eglGetDisplay failed");
                    }
                    int[] iArrA1Z = AbstractC36435HSq.A1Z();
                    if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArrA1Z, 0, iArrA1Z, 1)) {
                        throw new C55167Rbg("eglInitialize failed");
                    }
                    rwv.A02 = eGLDisplayEglGetDisplay;
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    int[] iArr = new int[1];
                    boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, RWV.A06, 0, eGLConfigArr, 0, 1, iArr, 0);
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    if (!zEglChooseConfig || iArr[0] <= 0 || eGLConfig == null) {
                        throw new C55167Rbg(C18N.A0x(Locale.ROOT, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Arrays.copyOf(new Object[]{Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfig}, 3)));
                    }
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(rwv.A02, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    if (eGLContextEglCreateContext == null) {
                        throw new C55167Rbg("eglCreateContext failed");
                    }
                    rwv.A01 = eGLContextEglCreateContext;
                    EGLDisplay eGLDisplay = rwv.A02;
                    EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
                    if (eGLSurfaceEglCreatePbufferSurface == null) {
                        throw new C55167Rbg("eglCreatePbufferSurface failed");
                    }
                    if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                        throw new C55167Rbg("eglMakeCurrent failed");
                    }
                    rwv.A03 = eGLSurfaceEglCreatePbufferSurface;
                    int[] iArr2 = rwv.A05;
                    GLES20.glGenTextures(1, iArr2, 0);
                    int i2 = 0;
                    while (true) {
                        int iGlGetError = GLES20.glGetError();
                        if (iGlGetError == 0) {
                            break;
                        }
                        i2 = iGlGetError;
                    }
                    if (i2 != 0) {
                        throw AbstractC10760Rg.A06("glError ", GLU.gluErrorString(i2));
                    }
                    SurfaceTexture surfaceTexture = new SurfaceTexture(iArr2[0]);
                    rwv.A00 = surfaceTexture;
                    surfaceTexture.setOnFrameAvailableListener(rwv);
                    RWV rwv3 = this.A02;
                    if (rwv3 != null) {
                        SurfaceTexture surfaceTexture2 = rwv3.A00;
                        if (surfaceTexture2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        this.A01 = new DummySurface(surfaceTexture2, this);
                        synchronized (this) {
                            notify();
                        }
                    }
                }
                C24750yX.A0O("eglSurfaceTexture");
                throw C0RU.createAndThrow();
            }
            if (i == 2) {
                try {
                    rwv2 = this.A02;
                } catch (Throwable unused) {
                }
                if (rwv2 == null) {
                    C24750yX.A0O("eglSurfaceTexture");
                    throw C0RU.createAndThrow();
                }
                rwv2.A04.removeCallbacks(rwv2);
                try {
                    SurfaceTexture surfaceTexture3 = rwv2.A00;
                    if (surfaceTexture3 != null) {
                        surfaceTexture3.release();
                        GLES20.glDeleteTextures(1, rwv2.A05, 0);
                    }
                    EGLDisplay eGLDisplay2 = rwv2.A02;
                    if (eGLDisplay2 != null && !eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY)) {
                        AbstractC50863Ofy.A1G(rwv2.A02);
                    }
                    EGLSurface eGLSurface = rwv2.A03;
                    if (eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
                        EGL14.eglDestroySurface(rwv2.A02, rwv2.A03);
                    }
                    EGLContext eGLContext = rwv2.A01;
                    if (eGLContext != null) {
                        EGL14.eglDestroyContext(rwv2.A02, eGLContext);
                    }
                    EGL14.eglReleaseThread();
                    EGLDisplay eGLDisplay3 = rwv2.A02;
                    if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                        EGL14.eglTerminate(rwv2.A02);
                    }
                    rwv2.A02 = null;
                    rwv2.A01 = null;
                    rwv2.A03 = null;
                    rwv2.A00 = null;
                    quit();
                    return true;
                } catch (Throwable th) {
                    EGLDisplay eGLDisplay4 = rwv2.A02;
                    if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                        AbstractC50863Ofy.A1G(rwv2.A02);
                    }
                    EGLSurface eGLSurface2 = rwv2.A03;
                    if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                        EGL14.eglDestroySurface(rwv2.A02, rwv2.A03);
                    }
                    EGLContext eGLContext2 = rwv2.A01;
                    if (eGLContext2 != null) {
                        EGL14.eglDestroyContext(rwv2.A02, eGLContext2);
                    }
                    EGL14.eglReleaseThread();
                    EGLDisplay eGLDisplay5 = rwv2.A02;
                    if (eGLDisplay5 != null && !eGLDisplay5.equals(EGL14.EGL_NO_DISPLAY)) {
                        EGL14.eglTerminate(rwv2.A02);
                    }
                    rwv2.A02 = null;
                    rwv2.A01 = null;
                    rwv2.A03 = null;
                    rwv2.A00 = null;
                    throw th;
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
