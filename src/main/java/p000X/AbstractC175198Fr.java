package p000X;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES10;
import android.opengl.GLES20;
import android.os.Build;
import android.util.Log;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.8Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC175198Fr {
    public static Map A01;
    public static final List A02 = Arrays.asList("SM-N770F", "SM-A515F");
    public static Optional A00 = Absent.INSTANCE;

    public static Map A00() {
        boolean z;
        boolean z2;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = null;
        C8Fs c8Fs = null;
        if (A02.contains(Build.MODEL)) {
            return AnonymousClass001.A0w();
        }
        if (A01 == null) {
            A01 = new HashMap();
            try {
                if (((EGL10) EGLContext.getEGL()).eglGetCurrentContext().equals(EGL10.EGL_NO_CONTEXT)) {
                    c8Fs = new C8Fs();
                    eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(c8Fs.A02, c8Fs.A00, new int[]{12375, 1, 12374, 1, 12344}, 0);
                    int iEglGetError = EGL14.eglGetError();
                    if (iEglGetError != 12288) {
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("eglCreatePbufferSurface", ": EGL error: 0x", Integer.toHexString(iEglGetError)));
                    }
                    if (eGLSurfaceEglCreatePbufferSurface == null) {
                        throw AnonymousClass001.A0T(AbstractC50862Ofx.A00(45));
                    }
                    if (!EGL14.eglMakeCurrent(c8Fs.A02, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, c8Fs.A01)) {
                        throw AnonymousClass001.A0T("eglMakeCurrent failed");
                    }
                    z = true;
                } else {
                    z = false;
                }
                int[] iArr = new int[1];
                GLES20.glGetIntegerv(34466, iArr, 0);
                int[] iArr2 = new int[iArr[0]];
                GLES20.glGetIntegerv(34467, iArr2, 0);
                int i = 0;
                while (true) {
                    if (i >= iArr2.length) {
                        z2 = false;
                        break;
                    }
                    if (iArr2[i] == 37496) {
                        z2 = true;
                        break;
                    }
                    i++;
                }
                if (z2) {
                    A01.put("etc2_compression", true);
                }
                if (GLES10.glGetString(7939).contains("GL_IMG_texture_compression_pvrtc")) {
                    C18N.A1O("pvr_compression", true, A01);
                }
                if (z) {
                    EGLDisplay eGLDisplay = c8Fs.A02;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
                        throw AnonymousClass001.A0T("eglMakeCurrent failed");
                    }
                    EGL14.eglDestroySurface(c8Fs.A02, eGLSurfaceEglCreatePbufferSurface);
                    c8Fs.A00();
                }
            } catch (Throwable th) {
                Log.e("SDKInfo", "Error while checking for capabilities", th);
            }
        }
        return A01;
    }
}
