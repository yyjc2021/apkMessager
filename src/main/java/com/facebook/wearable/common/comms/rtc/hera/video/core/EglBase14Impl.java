package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.view.Surface;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class EglBase14Impl implements EglBase14 {
    public static final EglConnection EGL_NO_CONNECTION = new EglConnection();
    public static final String TAG = "EglBase14Impl";
    public EglConnection eglConnection;
    public EGLSurface eglSurface = EGL14.EGL_NO_SURFACE;

    public class Context implements EglBase14.Context {
        public final EGLContext egl14Context;

        public Context(EGLContext eGLContext) {
            this.egl14Context = eGLContext;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase.Context
        public long getNativeEglContext() {
            return this.egl14Context.getNativeHandle();
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14.Context
        public EGLContext getRawContext() {
            return this.egl14Context;
        }
    }

    public EglBase14Impl(EglConnection eglConnection) {
        this.eglConnection = eglConnection;
        eglConnection.retain();
    }

    private void checkIsNotReleased() {
        if (this.eglConnection == EGL_NO_CONNECTION) {
            throw AnonymousClass001.A0T("This object has been released");
        }
    }

    public static EGLContext createEglContext(EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eGLContextEglCreateContext;
        if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
            throw AnonymousClass001.A0T("Invalid sharedContext");
        }
        int[] iArr = {12440, i, 12344};
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        synchronized (EglBase.lock) {
            eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr, 0);
        }
        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
            return eGLContextEglCreateContext;
        }
        throw AbstractC50864Ofz.A0T("Failed to create EGL context: 0x", EGL14.eglGetError());
    }

    private void createSurfaceInternal(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw AnonymousClass001.A0P("Input must be either a Surface or SurfaceTexture");
        }
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        EglConnection eglConnection = this.eglConnection;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eglConnection.getDisplay(), eglConnection.getConfig(), obj, new int[]{12344}, 0);
        this.eglSurface = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
            throw AbstractC50864Ofz.A0T("Failed to create window surface: 0x", EGL14.eglGetError());
        }
    }

    public static EGLConfig getEglConfig(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
            throw AbstractC50864Ofz.A0T("eglChooseConfig failed: 0x", EGL14.eglGetError());
        }
        if (iArr2[0] <= 0) {
            throw AnonymousClass001.A0T("Unable to find any matching EGL config");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig != null) {
            return eGLConfig;
        }
        throw AnonymousClass001.A0T("eglChooseConfig returned null");
    }

    public static EGLDisplay getEglDisplay() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw AbstractC50864Ofz.A0T("Unable to get EGL14 display: 0x", EGL14.eglGetError());
        }
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArrA1Z, 0, iArrA1Z, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw AbstractC50864Ofz.A0T("Unable to initialize EGL14: 0x", EGL14.eglGetError());
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createPbufferSurface(int i, int i2) {
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        EglConnection eglConnection = this.eglConnection;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eglConnection.getDisplay(), eglConnection.getConfig(), new int[]{12375, i, 12374, i2, 12344}, 0);
        this.eglSurface = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        int iEglGetError = EGL14.eglGetError();
        String hexString = Integer.toHexString(iEglGetError);
        StringBuilder sbA0n = AnonymousClass001.A0n("Failed to create pixel buffer surface with size ");
        sbA0n.append(i);
        sbA0n.append("x");
        sbA0n.append(i2);
        sbA0n.append(": 0x");
        throw new GLException(iEglGetError, AnonymousClass001.A0e(hexString, sbA0n));
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createSurface(SurfaceTexture surfaceTexture) {
        createSurfaceInternal(surfaceTexture);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void detachCurrent() {
        synchronized (EglBase.lock) {
            EGLDisplay display = this.eglConnection.getDisplay();
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            if (!EGL14.eglMakeCurrent(display, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
                throw AbstractC50864Ofz.A0T("eglDetachCurrent failed: 0x", EGL14.eglGetError());
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public Context getEglBaseContext() {
        return new Context(this.eglConnection.getContext());
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public boolean hasSurface() {
        return this.eglSurface != EGL14.EGL_NO_SURFACE;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't make current");
        }
        synchronized (EglBase.lock) {
            EglConnection eglConnection = this.eglConnection;
            EGLDisplay display = eglConnection.getDisplay();
            EGLSurface eGLSurface = this.eglSurface;
            if (!EGL14.eglMakeCurrent(display, eGLSurface, eGLSurface, eglConnection.getContext())) {
                throw AbstractC50864Ofz.A0T("eglMakeCurrent failed: 0x", EGL14.eglGetError());
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void release() {
        EglConnection eglConnection = this.eglConnection;
        EglConnection eglConnection2 = EGL_NO_CONNECTION;
        if (eglConnection == eglConnection2) {
            checkIsNotReleased();
        }
        releaseSurface();
        this.eglConnection.release();
        this.eglConnection = eglConnection2;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void releaseSurface() {
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.eglConnection.getDisplay(), eGLSurface);
            this.eglSurface = EGL14.EGL_NO_SURFACE;
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public int surfaceHeight() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.eglConnection.getDisplay(), this.eglSurface, 12374, iArr, 0);
        return iArr[0];
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public int surfaceWidth() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.eglConnection.getDisplay(), this.eglSurface, 12375, iArr, 0);
        return iArr[0];
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void swapBuffers(long j) {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't swap buffers");
        }
        synchronized (EglBase.lock) {
            EGLExt.eglPresentationTimeANDROID(this.eglConnection.getDisplay(), this.eglSurface, j);
            EGL14.eglSwapBuffers(this.eglConnection.getDisplay(), this.eglSurface);
        }
    }

    public class EglConnection implements EglBase14.EglConnection {
        public final EGLConfig eglConfig;
        public final EGLContext eglContext;
        public final EGLDisplay eglDisplay;
        public final RefCountDelegate refCountDelegate;

        public /* synthetic */ EglConnection(AbstractC03561 abstractC03561) {
            this();
        }

        public static /* synthetic */ void lambda$new$1() {
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14.EglConnection
        public EGLConfig getConfig() {
            return this.eglConfig;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14.EglConnection
        public EGLContext getContext() {
            return this.eglContext;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14.EglConnection
        public EGLDisplay getDisplay() {
            return this.eglDisplay;
        }

        /* renamed from: lambda$new$0$com-facebook-wearable-common-comms-rtc-hera-video-core-EglBase14Impl$EglConnection */
        public /* synthetic */ void m379x32420ca1() {
            synchronized (EglBase.lock) {
                AbstractC50863Ofy.A1G(this.eglDisplay);
                EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.eglDisplay);
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
        public void release() {
            this.refCountDelegate.release();
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
        public void retain() {
            this.refCountDelegate.retain();
        }

        public EglConnection(EGLContext eGLContext, int[] iArr) {
            EGLDisplay eglDisplay = EglBase14Impl.getEglDisplay();
            this.eglDisplay = eglDisplay;
            EGLConfig eglConfig = EglBase14Impl.getEglConfig(eglDisplay, iArr);
            this.eglConfig = eglConfig;
            this.eglContext = EglBase14Impl.createEglContext(eGLContext, eglDisplay, eglConfig, EglBase.CC.getOpenGlesVersionFromConfig(iArr));
            this.refCountDelegate = new RefCountDelegate(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14Impl$EglConnection$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m379x32420ca1();
                }
            });
        }

        public EglConnection() {
            this.eglContext = EGL14.EGL_NO_CONTEXT;
            this.eglDisplay = EGL14.EGL_NO_DISPLAY;
            this.eglConfig = null;
            this.refCountDelegate = new RefCountDelegate(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14Impl$EglConnection$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public EglBase14Impl(EGLContext eGLContext, int[] iArr) {
        this.eglConnection = new EglConnection(eGLContext, iArr);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createSurface(Surface surface) {
        createSurfaceInternal(surface);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) {
            synchronized (EglBase.lock) {
                EGL14.eglSwapBuffers(this.eglConnection.getDisplay(), this.eglSurface);
            }
            return;
        }
        throw AnonymousClass001.A0T("No EGLSurface - can't swap buffers");
    }
}
