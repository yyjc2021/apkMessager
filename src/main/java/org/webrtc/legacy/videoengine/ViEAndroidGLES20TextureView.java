package org.webrtc.legacy.videoengine;

import android.content.Context;
import android.content.res.TypedArray;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.rtc.photosnapshots.jni.NativeSnapshotHelper;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.maps.renderer.egl.EGLConfigChooser;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;
import org.webrtc.Logging;
import org.webrtc.legacy.EglBase;
import org.webrtc.legacy.videoengine.GLTextureView;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC43441vY;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C55173Rbm;
import p000X.EnumC52185Peq;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class ViEAndroidGLES20TextureView extends GLTextureView implements GLSurfaceView.Renderer, GLContextSharingTarget, ViEViewEventListenable {
    public static final boolean DEBUG = false;
    public static final double SCALE_THRESHOLD_DEFAULT = 0.15d;
    public static final double SCALE_THRESHOLD_DISABLED = -1.0d;
    public static final int SCALE_TYPE_CENTER_CROP = 1;
    public static final int SCALE_TYPE_FIT_CENTER = 2;
    public static final int SCALE_TYPE_STRETCH = 0;
    public static final String TAG = "ViEAndroidGLES20TextureView";
    public final AwakeTimeSinceBootClock mClock;
    public final ContextFactory mContextFactory;
    public boolean mCustomVideoSize;
    public volatile Runnable mFirstFrameEventRunnable;
    public final AtomicLong mFirstFrameTime;
    public final AtomicInteger mFramesDrawn;
    public float mGlClearAlpha;
    public float mGlClearBlue;
    public float mGlClearGreen;
    public float mGlClearRed;
    public final AtomicLong mLastRedrawTime;
    public NativeSnapshotHelper mNativeSnapshotHelper;
    public final Object mNativeSnapshotHelperLock;
    public OneShotDrawListener mOneShotDrawListener;
    public volatile OneShotReDrawListener mOneShotReDrawListener;
    public int mRawVideoHeight;
    public int mRawVideoWidth;
    public boolean mRendererSetupDone;
    public float mRoundedCornerRadius;
    public double mScaleThreshold;
    public int mScaleType;
    public long mSnapshotSourceUserID;
    public int mSurfaceHeight;
    public int mSurfaceWidth;
    public final Handler mUiHandler;
    public int mVideoHeight;
    public VideoSizeChangedListener mVideoSizeChangedListener;
    public int mVideoWidth;
    public final ReentrantLock nativeFunctionLock;
    public boolean nativeFunctionsRegisted;
    public long nativeObject;
    public boolean surfaceCreated;

    public class ContextFactory extends SharedEGLContextFactory implements GLTextureView.EGLContextFactory {
        public ContextFactory(EglBase.Context context) {
            super(context);
        }

        @Override // org.webrtc.legacy.videoengine.SharedEGLContextFactory, android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return super.createContext(egl10, eGLDisplay, eGLConfig);
        }

        @Override // org.webrtc.legacy.videoengine.SharedEGLContextFactory, android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    public ViEAndroidGLES20TextureView(Context context) {
        super(context);
        this.surfaceCreated = false;
        this.mRendererSetupDone = false;
        this.nativeFunctionsRegisted = false;
        this.nativeFunctionLock = new ReentrantLock();
        this.nativeObject = 0L;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.mRawVideoWidth = 0;
        this.mRawVideoHeight = 0;
        this.mCustomVideoSize = false;
        this.mClock = AwakeTimeSinceBootClock.INSTANCE;
        this.mOneShotDrawListener = null;
        this.mOneShotReDrawListener = null;
        this.mVideoSizeChangedListener = null;
        this.mScaleType = 0;
        this.mNativeSnapshotHelperLock = AnonymousClass001.A0S();
        this.mContextFactory = new ContextFactory(null);
        this.mLastRedrawTime = new AtomicLong(0L);
        this.mGlClearRed = 0.0f;
        this.mGlClearGreen = 0.0f;
        this.mGlClearBlue = 0.0f;
        this.mGlClearAlpha = 1.0f;
        this.mFramesDrawn = AbstractC50863Ofy.A18(0);
        this.mFirstFrameTime = new AtomicLong();
        this.mUiHandler = AnonymousClass001.A09();
        init(context, null);
    }

    private native boolean DrawNative(long j);

    private native boolean HasNewFrame(long j);

    private native void SetupRenderer(long j, int i, int i2, int i3, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoSizeInternal(int i, int i2) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        requestLayout();
    }

    private boolean withinThreshold(double d, double d2) {
        double d3 = this.mScaleThreshold;
        return d3 < 0.0d || (d2 > 0.0d && d3 != 0.0d && AbstractC50863Ofy.A00(d, d2) / d2 <= d3);
    }

    public void DeRegisterNativeObject(long j) {
        this.nativeFunctionLock.lock();
        try {
            if (j != this.nativeObject) {
                return;
            }
            this.nativeFunctionsRegisted = false;
            this.mRendererSetupDone = false;
            this.nativeObject = 0L;
            this.nativeFunctionLock.unlock();
            synchronized (this.mNativeSnapshotHelperLock) {
                this.mNativeSnapshotHelper = null;
            }
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    public void ReDraw(final int i, final int i2) {
        this.mFramesDrawn.incrementAndGet();
        if (this.mFirstFrameTime.compareAndSet(0L, System.currentTimeMillis()) && this.mFirstFrameEventRunnable != null) {
            this.mUiHandler.post(this.mFirstFrameEventRunnable);
        }
        if (this.mRawVideoWidth != i || this.mRawVideoHeight != i2 || this.mOneShotReDrawListener != null) {
            post(new Runnable() { // from class: org.webrtc.legacy.videoengine.ViEAndroidGLES20TextureView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ViEAndroidGLES20TextureView.this.mOneShotReDrawListener != null) {
                        ViEAndroidGLES20TextureView.this.mOneShotReDrawListener.onReDraw();
                        ViEAndroidGLES20TextureView.this.mOneShotReDrawListener = null;
                    }
                    ViEAndroidGLES20TextureView viEAndroidGLES20TextureView = ViEAndroidGLES20TextureView.this;
                    int i3 = viEAndroidGLES20TextureView.mRawVideoWidth;
                    int i4 = i;
                    if (i3 == i4 && viEAndroidGLES20TextureView.mRawVideoHeight == i2) {
                        return;
                    }
                    viEAndroidGLES20TextureView.mRawVideoWidth = i4;
                    int i5 = i2;
                    viEAndroidGLES20TextureView.mRawVideoHeight = i5;
                    VideoSizeChangedListener videoSizeChangedListener = viEAndroidGLES20TextureView.mVideoSizeChangedListener;
                    if (videoSizeChangedListener != null) {
                        videoSizeChangedListener.onVideoSizeChanged(i4, i5);
                    }
                    ViEAndroidGLES20TextureView viEAndroidGLES20TextureView2 = ViEAndroidGLES20TextureView.this;
                    if (viEAndroidGLES20TextureView2.mCustomVideoSize) {
                        return;
                    }
                    viEAndroidGLES20TextureView2.setVideoSizeInternal(i, i2);
                }
            });
        }
        if (this.surfaceCreated) {
            this.mLastRedrawTime.set(this.mClock.now());
            requestRender();
        }
    }

    public void RegisterNativeObject(long j, NativeSnapshotHelper nativeSnapshotHelper) {
        this.nativeFunctionLock.lock();
        try {
            this.nativeObject = j;
            this.nativeFunctionsRegisted = true;
            this.mRendererSetupDone = false;
            if (nativeSnapshotHelper != null) {
                synchronized (this.mNativeSnapshotHelperLock) {
                    nativeSnapshotHelper.init(getContext(), this.mSnapshotSourceUserID);
                    this.mNativeSnapshotHelper = nativeSnapshotHelper;
                }
            }
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    public ListenableFuture captureSnapshot() {
        NativeSnapshotHelper nativeSnapshotHelper;
        synchronized (this.mNativeSnapshotHelperLock) {
            nativeSnapshotHelper = this.mNativeSnapshotHelper;
        }
        if (nativeSnapshotHelper == null) {
            EnumC52185Peq enumC52185Peq = EnumC52185Peq.NATIVE_PHOTOSNAPSHOT_SOURCE_ERROR;
            C55173Rbm c55173Rbm = new C55173Rbm("ViEAndroidGLES20TextureView::mNativeSnapshotHelper is null");
            c55173Rbm.mErrorCode = enumC52185Peq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC165617oR.A0h(c55173Rbm);
        }
        SettableFuture settableFuture = new SettableFuture();
        synchronized (nativeSnapshotHelper.pendingResultsLock) {
            nativeSnapshotHelper.pendingResults.add(settableFuture);
        }
        requestRender();
        return settableFuture;
    }

    public void clearBuffer() {
        if (this.surfaceCreated) {
            requestRender();
        }
    }

    public long getFirstFrameDrawTime() {
        return this.mFirstFrameTime.get();
    }

    public int getFramesDrawn() {
        return this.mFramesDrawn.getAndSet(0);
    }

    public long getLastRedrawTime() {
        return this.mLastRedrawTime.get();
    }

    public int getScaleType() {
        return this.mScaleType;
    }

    public long getSnapshotSourceUserId() {
        return this.mSnapshotSourceUserID;
    }

    public void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2c);
            try {
                this.mRoundedCornerRadius = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        setEGLConfigChooser(new ConfigChooser(8, 8, 8, 8, 0, 0));
        setRenderer(this);
        setRenderMode(0);
        setEGLContextFactory(this.mContextFactory);
        this.mLastRedrawTime.set(0L);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        this.nativeFunctionLock.lock();
        try {
            gl10.glClearColor(this.mGlClearRed, this.mGlClearGreen, this.mGlClearBlue, this.mGlClearAlpha);
            gl10.glClear(16640);
            if (this.nativeFunctionsRegisted && this.surfaceCreated) {
                if (!this.mRendererSetupDone) {
                    SetupRenderer(this.nativeObject, this.mScaleType, this.mSurfaceWidth, this.mSurfaceHeight, this.mRoundedCornerRadius);
                    this.mRendererSetupDone = true;
                }
                DrawNative(this.nativeObject);
                this.nativeFunctionLock.unlock();
                OneShotDrawListener oneShotDrawListener = this.mOneShotDrawListener;
                if (oneShotDrawListener != null) {
                    oneShotDrawListener.onDraw();
                    this.mOneShotDrawListener = null;
                }
            }
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.mVideoWidth <= 0 || this.mVideoHeight <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size <= 0 || size2 <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        double d = size / size2;
        int i3 = this.mVideoWidth;
        int i4 = this.mVideoHeight;
        double d2 = i3 / i4;
        if (!withinThreshold(d, d2)) {
            if (d > d2) {
                size = (i3 * size2) / i4;
            } else {
                size2 = (i4 * size) / i3;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.surfaceCreated = true;
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        this.nativeFunctionLock.lock();
        try {
            if (this.nativeFunctionsRegisted) {
                this.mRendererSetupDone = false;
            }
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
    }

    @Override // org.webrtc.legacy.videoengine.GLTextureView
    public boolean requestDraw() {
        return !this.nativeFunctionsRegisted || HasNewFrame(this.nativeObject);
    }

    public void resetLastRedrawTime() {
        this.mLastRedrawTime.set(0L);
    }

    @Override // org.webrtc.legacy.videoengine.GLContextSharingTarget
    public void setEglContext(EglBase.Context context) {
        if (this.mContextFactory.setSharedContext(context)) {
            Logging.m493d(TAG, "Forcing context recreation");
            this.mPreserveEGLContextOnPause = false;
            onPause();
            onResume();
        }
    }

    public void setFirstFrameEventRunnable(Runnable runnable) {
        this.mFirstFrameEventRunnable = runnable;
    }

    public void setGlClearColor(float f, float f2, float f3, float f4) {
        this.mGlClearRed = f;
        this.mGlClearGreen = f2;
        this.mGlClearBlue = f3;
        this.mGlClearAlpha = f4;
    }

    @Override // org.webrtc.legacy.videoengine.ViEViewEventListenable
    public void setOneShotDrawListener(OneShotDrawListener oneShotDrawListener) {
        this.mOneShotDrawListener = oneShotDrawListener;
    }

    @Override // org.webrtc.legacy.videoengine.ViEViewEventListenable
    public void setOneShotReDrawListener(OneShotReDrawListener oneShotReDrawListener) {
        this.mOneShotReDrawListener = oneShotReDrawListener;
    }

    public void setRoundedCornerRadius(float f) {
        this.nativeFunctionLock.lock();
        try {
            this.mRoundedCornerRadius = f;
            this.mRendererSetupDone = false;
            requestLayout();
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    public void setScaleType(int i) {
        setScaleType(i, i == 1 ? -1.0d : 0.15d);
    }

    public void setSnapshotSourceUserId(long j) {
        NativeSnapshotHelper nativeSnapshotHelper;
        synchronized (this.mNativeSnapshotHelperLock) {
            nativeSnapshotHelper = this.mNativeSnapshotHelper;
            this.mSnapshotSourceUserID = j;
        }
        if (nativeSnapshotHelper != null) {
            synchronized (nativeSnapshotHelper.longTermStateLock) {
                nativeSnapshotHelper.f3822id = j;
            }
        }
    }

    public void setVideoSize(int i, int i2) {
        this.mCustomVideoSize = true;
        setVideoSizeInternal(i, i2);
    }

    @Override // org.webrtc.legacy.videoengine.ViEViewEventListenable
    public void setVideoSizeChangedListener(VideoSizeChangedListener videoSizeChangedListener) {
        this.mVideoSizeChangedListener = videoSizeChangedListener;
    }

    public class ConfigChooser implements GLTextureView.EGLConfigChooser {
        public static final int EGL_OPENGL_ES2_BIT = 4;
        public static final int[] s_configAttribs2 = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
        public int mAlphaSize;
        public int mBlueSize;
        public int mDepthSize;
        public int mGreenSize;
        public int mRedSize;
        public int mStencilSize;
        public final int[] mValue = new int[1];

        public ConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
            this.mRedSize = i;
            this.mGreenSize = i2;
            this.mBlueSize = i3;
            this.mAlphaSize = i4;
            this.mDepthSize = i5;
            this.mStencilSize = i6;
        }

        private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.mValue) ? AbstractC50863Ofy.A0G(this.mValue) : i2;
        }

        public static void printConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, EGLConfigChooser.EGL_CONFORMANT};
            String[] strArr = new String[33];
            System.arraycopy(new String[]{"EGL_BUFFER_SIZE", "EGL_ALPHA_SIZE", "EGL_BLUE_SIZE", "EGL_GREEN_SIZE", "EGL_RED_SIZE", "EGL_DEPTH_SIZE", "EGL_STENCIL_SIZE", "EGL_CONFIG_CAVEAT", "EGL_CONFIG_ID", "EGL_LEVEL", "EGL_MAX_PBUFFER_HEIGHT", "EGL_MAX_PBUFFER_PIXELS", "EGL_MAX_PBUFFER_WIDTH", "EGL_NATIVE_RENDERABLE", "EGL_NATIVE_VISUAL_ID", "EGL_NATIVE_VISUAL_TYPE", "EGL_PRESERVED_RESOURCES", "EGL_SAMPLES", "EGL_SAMPLE_BUFFERS", "EGL_SURFACE_TYPE", "EGL_TRANSPARENT_TYPE", "EGL_TRANSPARENT_RED_VALUE", "EGL_TRANSPARENT_GREEN_VALUE", "EGL_TRANSPARENT_BLUE_VALUE", "EGL_BIND_TO_TEXTURE_RGB", "EGL_BIND_TO_TEXTURE_RGBA", "EGL_MIN_SWAP_INTERVAL"}, 0, strArr, 0, 27);
            System.arraycopy(new String[]{"EGL_MAX_SWAP_INTERVAL", "EGL_LUMINANCE_SIZE", "EGL_ALPHA_MASK_SIZE", "EGL_COLOR_BUFFER_TYPE", "EGL_RENDERABLE_TYPE", "EGL_CONFORMANT"}, 0, strArr, 27, 6);
            int[] iArr2 = new int[1];
            int i = 0;
            do {
                int i2 = iArr[i];
                String str = strArr[i];
                if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i2, iArr2)) {
                    Logging.m497w(ViEAndroidGLES20TextureView.TAG, AbstractC10760Rg.A0H(iArr2[0], "  ", str, ": "));
                } else {
                    while (egl10.eglGetError() != 12288) {
                    }
                }
                i++;
            } while (i < 33);
        }

        private void printConfigs(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            Logging.m497w(ViEAndroidGLES20TextureView.TAG, AbstractC10760Rg.A0D(length, " configurations"));
            for (int i = 0; i < length; i++) {
                Logging.m497w(ViEAndroidGLES20TextureView.TAG, AbstractC10760Rg.A0i("Configuration ", ":", i));
                printConfig(egl10, eGLDisplay, eGLConfigArr[i]);
            }
        }

        @Override // org.webrtc.legacy.videoengine.GLTextureView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            int[] iArr2 = s_configAttribs2;
            egl10.eglChooseConfig(eGLDisplay, iArr2, null, 0, iArr);
            int i = iArr[0];
            if (i <= 0) {
                throw AnonymousClass001.A0L("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr, i, iArr);
            return chooseConfig(egl10, eGLDisplay, eGLConfigArr);
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iFindConfigAttrib = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int iFindConfigAttrib2 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (iFindConfigAttrib >= this.mDepthSize && iFindConfigAttrib2 >= this.mStencilSize) {
                    int iFindConfigAttrib3 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int iFindConfigAttrib4 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int iFindConfigAttrib5 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int iFindConfigAttrib6 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (iFindConfigAttrib3 == this.mRedSize && iFindConfigAttrib4 == this.mGreenSize && iFindConfigAttrib5 == this.mBlueSize && iFindConfigAttrib6 == this.mAlphaSize) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }
    }

    public ViEAndroidGLES20TextureView(Context context, boolean z, int i, int i2) {
        super(context);
        this.surfaceCreated = false;
        this.mRendererSetupDone = false;
        this.nativeFunctionsRegisted = false;
        this.nativeFunctionLock = new ReentrantLock();
        this.nativeObject = 0L;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.mRawVideoWidth = 0;
        this.mRawVideoHeight = 0;
        this.mCustomVideoSize = false;
        this.mClock = AwakeTimeSinceBootClock.INSTANCE;
        this.mOneShotDrawListener = null;
        this.mOneShotReDrawListener = null;
        this.mVideoSizeChangedListener = null;
        this.mScaleType = 0;
        this.mNativeSnapshotHelperLock = AnonymousClass001.A0S();
        this.mContextFactory = new ContextFactory(null);
        this.mLastRedrawTime = new AtomicLong(0L);
        this.mGlClearRed = 0.0f;
        this.mGlClearGreen = 0.0f;
        this.mGlClearBlue = 0.0f;
        this.mGlClearAlpha = 1.0f;
        this.mFramesDrawn = AbstractC50863Ofy.A18(0);
        this.mFirstFrameTime = new AtomicLong();
        this.mUiHandler = AnonymousClass001.A09();
        init(context, null);
    }

    public void setScaleType(int i, double d) {
        this.nativeFunctionLock.lock();
        try {
            if (this.mScaleType != i || this.mScaleThreshold != d) {
                this.mScaleThreshold = d;
                this.mScaleType = i;
                this.mRendererSetupDone = false;
                requestLayout();
            }
        } finally {
            this.nativeFunctionLock.unlock();
        }
    }

    public ViEAndroidGLES20TextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.surfaceCreated = false;
        this.mRendererSetupDone = false;
        this.nativeFunctionsRegisted = false;
        this.nativeFunctionLock = new ReentrantLock();
        this.nativeObject = 0L;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.mRawVideoWidth = 0;
        this.mRawVideoHeight = 0;
        this.mCustomVideoSize = false;
        this.mClock = AwakeTimeSinceBootClock.INSTANCE;
        this.mOneShotDrawListener = null;
        this.mOneShotReDrawListener = null;
        this.mVideoSizeChangedListener = null;
        this.mScaleType = 0;
        this.mNativeSnapshotHelperLock = AnonymousClass001.A0S();
        this.mContextFactory = new ContextFactory(null);
        this.mLastRedrawTime = new AtomicLong(0L);
        this.mGlClearRed = 0.0f;
        this.mGlClearGreen = 0.0f;
        this.mGlClearBlue = 0.0f;
        this.mGlClearAlpha = 1.0f;
        this.mFramesDrawn = AbstractC50863Ofy.A18(0);
        this.mFirstFrameTime = new AtomicLong();
        this.mUiHandler = AnonymousClass001.A09();
        init(context, attributeSet);
    }
}
