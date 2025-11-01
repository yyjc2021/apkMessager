package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class EglBase10Impl implements EglBase10 {
    public static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    public static final EglConnection EGL_NO_CONNECTION = new EglConnection();
    public static final String TAG = "EglBase10Impl";
    public EglConnection eglConnection;
    public EGLSurface eglSurface = EGL10.EGL_NO_SURFACE;

    public class Context implements EglBase10.Context {
        public final EGL10 egl;
        public final EGLContext eglContext;
        public final EGLConfig eglContextConfig;

        public Context(EGL10 egl10, EGLContext eGLContext, EGLConfig eGLConfig) {
            this.egl = egl10;
            this.eglContext = eGLContext;
            this.eglContextConfig = eGLConfig;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase.Context
        public long getNativeEglContext() {
            EGLContext eGLContextEglGetCurrentContext = this.egl.eglGetCurrentContext();
            EGLDisplay eGLDisplayEglGetCurrentDisplay = this.egl.eglGetCurrentDisplay();
            EGLSurface eGLSurfaceEglGetCurrentSurface = this.egl.eglGetCurrentSurface(12377);
            EGLSurface eGLSurfaceEglGetCurrentSurface2 = this.egl.eglGetCurrentSurface(12378);
            if (eGLDisplayEglGetCurrentDisplay == EGL10.EGL_NO_DISPLAY) {
                eGLDisplayEglGetCurrentDisplay = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            }
            EGLSurface eGLSurfaceEglCreatePbufferSurface = null;
            try {
                if (eGLContextEglGetCurrentContext != this.eglContext) {
                    eGLSurfaceEglCreatePbufferSurface = this.egl.eglCreatePbufferSurface(eGLDisplayEglGetCurrentDisplay, this.eglContextConfig, new int[]{12375, 1, 12374, 1, 12344});
                    if (!this.egl.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.eglContext)) {
                        int iEglGetError = this.egl.eglGetError();
                        throw new GLException(iEglGetError, AbstractC10760Rg.A0V("Failed to make temporary EGL surface active: ", iEglGetError));
                    }
                }
                return EglBase10Impl.nativeGetCurrentNativeEGLContext();
            } finally {
                if (0 != 0) {
                    this.egl.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                    this.egl.eglDestroySurface(eGLDisplayEglGetCurrentDisplay, null);
                }
            }
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10.Context
        public EGLContext getRawContext() {
            return this.eglContext;
        }
    }

    public EglBase10Impl(EglConnection eglConnection) {
        this.eglConnection = eglConnection;
        eglConnection.retain();
    }

    private void checkIsNotReleased() {
        if (this.eglConnection == EGL_NO_CONNECTION) {
            throw AnonymousClass001.A0T("This object has been released");
        }
    }

    public static EGLContext createEglContext(EGL10 egl10, EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eGLContextEglCreateContext;
        if (eGLContext != null && eGLContext == EGL10.EGL_NO_CONTEXT) {
            throw AnonymousClass001.A0T("Invalid sharedContext");
        }
        int[] iArr = {12440, i, 12344};
        if (eGLContext == null) {
            eGLContext = EGL10.EGL_NO_CONTEXT;
        }
        synchronized (EglBase.lock) {
            eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }
        if (eGLContextEglCreateContext != EGL10.EGL_NO_CONTEXT) {
            return eGLContextEglCreateContext;
        }
        throw AbstractC50864Ofz.A0T("Failed to create EGL context: 0x", egl10.eglGetError());
    }

    private void createSurfaceInternal(Object obj) {
        if (!(obj instanceof SurfaceHolder) && !(obj instanceof SurfaceTexture)) {
            throw AnonymousClass001.A0P("Input must be either a SurfaceHolder or SurfaceTexture");
        }
        checkIsNotReleased();
        EGLSurface eGLSurface = this.eglSurface;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        EglConnection eglConnection = this.eglConnection;
        EGL10 egl = eglConnection.getEgl();
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl.eglCreateWindowSurface(eglConnection.getDisplay(), eglConnection.getConfig(), obj, new int[]{12344});
        this.eglSurface = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == eGLSurface2) {
            throw AbstractC50864Ofz.A0T("Failed to create window surface: 0x", egl.eglGetError());
        }
    }

    public static EGLConfig getEglConfig(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, 1, iArr2)) {
            throw AbstractC50864Ofz.A0T("eglChooseConfig failed: 0x", egl10.eglGetError());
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

    public static EGLDisplay getEglDisplay(EGL10 egl10) {
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw AbstractC50864Ofz.A0T("Unable to get EGL10 display: 0x", egl10.eglGetError());
        }
        if (egl10.eglInitialize(eGLDisplayEglGetDisplay, AbstractC36435HSq.A1Z())) {
            return eGLDisplayEglGetDisplay;
        }
        throw AbstractC50864Ofz.A0T("Unable to initialize EGL10: 0x", egl10.eglGetError());
    }

    public static native long nativeGetCurrentNativeEGLContext();

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createPbufferSurface(int i, int i2) {
        checkIsNotReleased();
        EGLSurface eGLSurface = this.eglSurface;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            throw AnonymousClass001.A0T("Already has an EGLSurface");
        }
        EglConnection eglConnection = this.eglConnection;
        EGL10 egl = eglConnection.getEgl();
        EGLSurface eGLSurfaceEglCreatePbufferSurface = egl.eglCreatePbufferSurface(eglConnection.getDisplay(), eglConnection.getConfig(), new int[]{12375, i, 12374, i2, 12344});
        this.eglSurface = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != eGLSurface2) {
            return;
        }
        int iEglGetError = egl.eglGetError();
        String hexString = Integer.toHexString(iEglGetError);
        StringBuilder sbA0n = AnonymousClass001.A0n("Failed to create pixel buffer surface with size ");
        sbA0n.append(i);
        sbA0n.append("x");
        sbA0n.append(i2);
        sbA0n.append(": 0x");
        throw new GLException(iEglGetError, AnonymousClass001.A0e(hexString, sbA0n));
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createSurface(Surface surface) {
        createSurfaceInternal(new SurfaceHolder(surface) { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10Impl.1FakeSurfaceHolder
            public final Surface surface;

            public C1FakeSurfaceHolder(Surface surface2) {
                this.surface = surface2;
            }

            @Override // android.view.SurfaceHolder
            public void addCallback(SurfaceHolder.Callback callback) {
            }

            @Override // android.view.SurfaceHolder
            public Surface getSurface() {
                return this.surface;
            }

            @Override // android.view.SurfaceHolder
            public Rect getSurfaceFrame() {
                return null;
            }

            @Override // android.view.SurfaceHolder
            public boolean isCreating() {
                return false;
            }

            @Override // android.view.SurfaceHolder
            public Canvas lockCanvas(Rect rect) {
                return null;
            }

            @Override // android.view.SurfaceHolder
            public void removeCallback(SurfaceHolder.Callback callback) {
            }

            @Override // android.view.SurfaceHolder
            public void setFixedSize(int i, int i2) {
            }

            @Override // android.view.SurfaceHolder
            public void setFormat(int i) {
            }

            @Override // android.view.SurfaceHolder
            public void setKeepScreenOn(boolean z) {
            }

            @Override // android.view.SurfaceHolder
            public void setSizeFromLayout() {
            }

            @Override // android.view.SurfaceHolder
            @Deprecated
            public void setType(int i) {
            }

            @Override // android.view.SurfaceHolder
            public void unlockCanvasAndPost(Canvas canvas) {
            }

            @Override // android.view.SurfaceHolder
            public Canvas lockCanvas() {
                return null;
            }
        });
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void detachCurrent() {
        synchronized (EglBase.lock) {
            EglConnection eglConnection = this.eglConnection;
            EGL10 egl = eglConnection.getEgl();
            EGLDisplay display = eglConnection.getDisplay();
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            if (!egl.eglMakeCurrent(display, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT)) {
                throw AbstractC50864Ofz.A0T("eglDetachCurrent failed: 0x", egl.eglGetError());
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public EglBase.Context getEglBaseContext() {
        EglConnection eglConnection = this.eglConnection;
        return new Context(eglConnection.getEgl(), eglConnection.getContext(), eglConnection.getConfig());
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public boolean hasSurface() {
        return this.eglSurface != EGL10.EGL_NO_SURFACE;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            throw AnonymousClass001.A0T("No EGLSurface - can't make current");
        }
        synchronized (EglBase.lock) {
            EglConnection eglConnection = this.eglConnection;
            EGL10 egl = eglConnection.getEgl();
            EGLDisplay display = eglConnection.getDisplay();
            EGLSurface eGLSurface = this.eglSurface;
            if (!egl.eglMakeCurrent(display, eGLSurface, eGLSurface, eglConnection.getContext())) {
                throw AbstractC50864Ofz.A0T("eglMakeCurrent failed: 0x", egl.eglGetError());
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void release() {
        checkIsNotReleased();
        releaseSurface();
        this.eglConnection.release();
        this.eglConnection = EGL_NO_CONNECTION;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void releaseSurface() {
        EGLSurface eGLSurface = this.eglSurface;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != eGLSurface2) {
            EglConnection eglConnection = this.eglConnection;
            eglConnection.getEgl().eglDestroySurface(eglConnection.getDisplay(), eGLSurface);
            this.eglSurface = eGLSurface2;
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public int surfaceHeight() {
        int[] iArr = new int[1];
        EglConnection eglConnection = this.eglConnection;
        eglConnection.getEgl().eglQuerySurface(eglConnection.getDisplay(), this.eglSurface, 12374, iArr);
        return AbstractC50863Ofy.A0G(iArr);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public int surfaceWidth() {
        int[] iArr = new int[1];
        EglConnection eglConnection = this.eglConnection;
        eglConnection.getEgl().eglQuerySurface(eglConnection.getDisplay(), this.eglSurface, 12375, iArr);
        return AbstractC50863Ofy.A0G(iArr);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void swapBuffers(long j) {
        swapBuffers();
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10Impl$1FakeSurfaceHolder */
    public class C1FakeSurfaceHolder implements SurfaceHolder {
        public final Surface surface;

        public C1FakeSurfaceHolder(Surface surface2) {
            this.surface = surface2;
        }

        @Override // android.view.SurfaceHolder
        public void addCallback(SurfaceHolder.Callback callback) {
        }

        @Override // android.view.SurfaceHolder
        public Surface getSurface() {
            return this.surface;
        }

        @Override // android.view.SurfaceHolder
        public Rect getSurfaceFrame() {
            return null;
        }

        @Override // android.view.SurfaceHolder
        public boolean isCreating() {
            return false;
        }

        @Override // android.view.SurfaceHolder
        public Canvas lockCanvas(Rect rect) {
            return null;
        }

        @Override // android.view.SurfaceHolder
        public void removeCallback(SurfaceHolder.Callback callback) {
        }

        @Override // android.view.SurfaceHolder
        public void setFixedSize(int i, int i2) {
        }

        @Override // android.view.SurfaceHolder
        public void setFormat(int i) {
        }

        @Override // android.view.SurfaceHolder
        public void setKeepScreenOn(boolean z) {
        }

        @Override // android.view.SurfaceHolder
        public void setSizeFromLayout() {
        }

        @Override // android.view.SurfaceHolder
        @Deprecated
        public void setType(int i) {
        }

        @Override // android.view.SurfaceHolder
        public void unlockCanvasAndPost(Canvas canvas) {
        }

        @Override // android.view.SurfaceHolder
        public Canvas lockCanvas() {
            return null;
        }
    }

    public class EglConnection implements EglBase10.EglConnection {
        public final EGL10 egl;
        public final EGLConfig eglConfig;
        public final EGLContext eglContext;
        public final EGLDisplay eglDisplay;
        public final RefCountDelegate refCountDelegate;

        public /* synthetic */ EglConnection(AbstractC03551 abstractC03551) {
            this();
        }

        public static /* synthetic */ void lambda$new$1() {
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10.EglConnection
        public EGLConfig getConfig() {
            return this.eglConfig;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10.EglConnection
        public EGLContext getContext() {
            return this.eglContext;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10.EglConnection
        public EGLDisplay getDisplay() {
            return this.eglDisplay;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10.EglConnection
        public EGL10 getEgl() {
            return this.egl;
        }

        /* renamed from: lambda$new$0$com-facebook-wearable-common-comms-rtc-hera-video-core-EglBase10Impl$EglConnection */
        public /* synthetic */ void m378xfb98859d() {
            synchronized (EglBase.lock) {
                EGL10 egl10 = this.egl;
                EGLDisplay eGLDisplay = this.eglDisplay;
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            }
            this.egl.eglDestroyContext(this.eglDisplay, this.eglContext);
            this.egl.eglTerminate(this.eglDisplay);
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
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.egl = egl10;
            EGLDisplay eglDisplay = EglBase10Impl.getEglDisplay(egl10);
            this.eglDisplay = eglDisplay;
            EGLConfig eglConfig = EglBase10Impl.getEglConfig(egl10, eglDisplay, iArr);
            this.eglConfig = eglConfig;
            this.eglContext = EglBase10Impl.createEglContext(egl10, eGLContext, eglDisplay, eglConfig, EglBase.CC.getOpenGlesVersionFromConfig(iArr));
            this.refCountDelegate = new RefCountDelegate(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10Impl$EglConnection$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m378xfb98859d();
                }
            });
        }

        public EglConnection() {
            this.egl = (EGL10) EGLContext.getEGL();
            this.eglContext = EGL10.EGL_NO_CONTEXT;
            this.eglDisplay = EGL10.EGL_NO_DISPLAY;
            this.eglConfig = null;
            this.refCountDelegate = new RefCountDelegate(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase10Impl$EglConnection$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public EglBase10Impl(EGLContext eGLContext, int[] iArr) {
        this.eglConnection = new EglConnection(eGLContext, iArr);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void createSurface(SurfaceTexture surfaceTexture) {
        createSurfaceInternal(surfaceTexture);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase
    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
            synchronized (EglBase.lock) {
                EglConnection eglConnection = this.eglConnection;
                eglConnection.getEgl().eglSwapBuffers(eglConnection.getDisplay(), this.eglSurface);
            }
            return;
        }
        throw AnonymousClass001.A0T("No EGLSurface - can't swap buffers");
    }
}
