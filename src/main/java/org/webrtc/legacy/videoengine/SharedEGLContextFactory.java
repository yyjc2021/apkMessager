package org.webrtc.legacy.videoengine;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import org.webrtc.Logging;
import org.webrtc.legacy.EglBase;
import org.webrtc.legacy.EglBase10;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class SharedEGLContextFactory {
    public static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    public static final String TAG = "SharedEGLContextFactory";
    public EglBase.Context mSharedContext;
    public final Object mSharedContextLock = AnonymousClass001.A0S();

    public SharedEGLContextFactory(EglBase.Context context) {
        this.mSharedContext = context;
    }

    public static int checkEglError(String str, EGL10 egl10) {
        int i = 12288;
        while (true) {
            int iEglGetError = egl10.eglGetError();
            if (iEglGetError == 12288) {
                return i;
            }
            Logging.m494e(TAG, AbstractC10760Rg.A0k(str, ": EGL error: 0x", Integer.toHexString(iEglGetError)));
            i = iEglGetError;
        }
    }

    public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContextEglCreateContext;
        Logging.m497w(TAG, "creating OpenGL ES 2.0 context");
        checkEglError("Before eglCreateContext", egl10);
        int[] iArr = {12440, 2, 12344};
        synchronized (this.mSharedContextLock) {
            EglBase.Context context = this.mSharedContext;
            eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, context == null ? EGL10.EGL_NO_CONTEXT : ((EglBase10.Context) context).eglContext, iArr);
            int iCheckEglError = checkEglError("After eglCreateContext", egl10);
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if ((eGLContextEglCreateContext == eGLContext || eGLContextEglCreateContext == null) && iCheckEglError == 12294 && this.mSharedContext != null) {
                Logging.m497w(TAG, "Failed creating context. Resetting shared context.");
                this.mSharedContext = null;
                eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
                checkEglError("After eglCreateContext fallback", egl10);
            }
        }
        return eGLContextEglCreateContext;
    }

    public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
        egl10.eglDestroyContext(eGLDisplay, eGLContext);
    }

    public boolean setSharedContext(EglBase.Context context) {
        Logging.m493d(TAG, AnonymousClass001.A0Z(context, "Setting shared context to ", AnonymousClass001.A0k()));
        synchronized (this.mSharedContextLock) {
            if (this.mSharedContext == context) {
                return false;
            }
            this.mSharedContext = context;
            return true;
        }
    }
}
