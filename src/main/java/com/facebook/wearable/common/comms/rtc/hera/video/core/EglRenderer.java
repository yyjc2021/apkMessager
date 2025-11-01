package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.facebook.common.dextricks.Constants;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlUtil;
import com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C18O;
import p000X.C18P;

/* loaded from: classes10.dex */
public class EglRenderer implements VideoSink {
    public static final long LOG_INTERVAL_SEC = 4;
    public static final String TAG = "EglRenderer";
    public final GlTextureFrameBuffer bitmapTextureFramebuffer;
    public final Matrix drawMatrix;
    public RendererCommon.GlDrawer drawer;
    public EglBase eglBase;
    public final EglSurfaceCreation eglSurfaceCreationRunnable;
    public volatile ErrorCallback errorCallback;
    public final Object fpsReductionLock;
    public final VideoFrameDrawer frameDrawer;
    public final ArrayList frameListeners;
    public final Object frameLock;
    public int framesDropped;
    public int framesReceived;
    public int framesRendered;
    public final Object handlerLock;
    public float layoutAspectRatio;
    public final Object layoutLock;
    public final Runnable logStatisticsRunnable;
    public long minRenderPeriodNs;
    public boolean mirrorHorizontally;
    public boolean mirrorVertically;
    public final String name;
    public long nextFrameTimeNs;
    public VideoFrame pendingFrame;
    public long renderSwapBufferTimeNs;
    public Handler renderThreadHandler;
    public long renderTimeNs;
    public final Object statisticsLock;
    public long statisticsStartTimeNs;
    public boolean usePresentationTimeStamp;

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$1 */
    public class RunnableC03571 implements Runnable {
        public RunnableC03571() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EglRenderer.this.logStatistics();
            synchronized (EglRenderer.this.handlerLock) {
                EglRenderer eglRenderer = EglRenderer.this;
                Handler handler = eglRenderer.renderThreadHandler;
                if (handler != null) {
                    handler.removeCallbacks(eglRenderer.logStatisticsRunnable);
                    EglRenderer eglRenderer2 = EglRenderer.this;
                    AbstractC50865Og0.A1M(eglRenderer2.renderThreadHandler, eglRenderer2.logStatisticsRunnable);
                }
            }
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$2 */
    public class RunnableC03582 implements Runnable {
        public RunnableC03582() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (EglRenderer.this.handlerLock) {
                EglRenderer.this.renderThreadHandler = null;
            }
        }
    }

    public interface ErrorCallback {
        void onGlOutOfMemory();
    }

    public interface FrameListener {
        void onFrame(Bitmap bitmap);
    }

    public class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final RendererCommon.GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer, boolean z) {
            this.listener = frameListener;
            this.scale = f;
            this.drawer = glDrawer;
            this.applyFpsReduction = z;
        }
    }

    public class HandlerWithExceptionCallback extends Handler {
        public final Runnable exceptionCallback;

        public HandlerWithExceptionCallback(Looper looper, Runnable runnable) {
            super(looper);
            this.exceptionCallback = runnable;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) throws Exception {
            try {
                super.dispatchMessage(message);
            } catch (Exception e) {
                this.exceptionCallback.run();
                throw e;
            }
        }
    }

    public EglRenderer(String str) {
        this(str, new VideoFrameDrawer());
    }

    private String averageTimeAsString(long j, int i) {
        return i <= 0 ? "NA" : AbstractC50865Og0.A0x(TimeUnit.NANOSECONDS, i, j);
    }

    /* renamed from: clearSurfaceOnRenderThread */
    public void m381xd2f9b71e(float f, float f2, float f3, float f4) {
        EglBase eglBase = this.eglBase;
        if (eglBase == null || !eglBase.hasSurface()) {
            return;
        }
        GLES20.glClearColor(f, f2, f3, f4);
        GLES20.glClear(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        this.eglBase.swapBuffers();
    }

    private void createEglSurfaceInternal(Object obj) {
        this.eglSurfaceCreationRunnable.setSurface(obj);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    private void logD(String str) {
    }

    private void logE(String str, Throwable th) {
    }

    public void logStatistics() {
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (this.statisticsLock) {
            long j = jNanoTime - this.statisticsStartTimeNs;
            if (j > 0 && (this.minRenderPeriodNs != Long.MAX_VALUE || this.framesReceived != 0)) {
                TimeUnit.NANOSECONDS.toMillis(j);
                decimalFormat.format((this.framesRendered * AbstractC50864Ofz.A0K()) / j);
                averageTimeAsString(this.renderTimeNs, this.framesRendered);
                averageTimeAsString(this.renderSwapBufferTimeNs, this.framesRendered);
                resetStatistics(jNanoTime);
            }
        }
    }

    private void logW(String str) {
    }

    private void notifyCallbacks(VideoFrame videoFrame, boolean z) {
        FrameListener frameListener;
        Bitmap bitmapCreateBitmap;
        if (this.frameListeners.isEmpty()) {
            return;
        }
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        this.drawMatrix.preScale(this.mirrorHorizontally ? -1.0f : 1.0f, this.mirrorVertically ? -1.0f : 1.0f);
        this.drawMatrix.preScale(1.0f, -1.0f);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        Iterator it = this.frameListeners.iterator();
        while (it.hasNext()) {
            FrameListenerAndParams frameListenerAndParams = (FrameListenerAndParams) it.next();
            if (z || !frameListenerAndParams.applyFpsReduction) {
                it.remove();
                int rotatedWidth = (int) (frameListenerAndParams.scale * videoFrame.getRotatedWidth());
                int rotatedHeight = (int) (frameListenerAndParams.scale * videoFrame.getRotatedHeight());
                if (rotatedWidth == 0 || rotatedHeight == 0) {
                    frameListener = frameListenerAndParams.listener;
                    bitmapCreateBitmap = null;
                } else {
                    this.bitmapTextureFramebuffer.setSize(rotatedWidth, rotatedHeight);
                    GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer.frameBufferId);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer.textureId, 0);
                    AbstractC50864Ofz.A1I();
                    this.frameDrawer.drawFrame(videoFrame, frameListenerAndParams.drawer, this.drawMatrix, 0, 0, rotatedWidth, rotatedHeight);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(rotatedWidth * rotatedHeight * 4);
                    GLES20.glViewport(0, 0, rotatedWidth, rotatedHeight);
                    GLES20.glReadPixels(0, 0, rotatedWidth, rotatedHeight, 6408, 5121, byteBufferAllocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    GlUtil.checkNoGLES2Error("EglRenderer.notifyCallbacks");
                    bitmapCreateBitmap = Bitmap.createBitmap(rotatedWidth, rotatedHeight, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    frameListener = frameListenerAndParams.listener;
                }
                frameListener.onFrame(bitmapCreateBitmap);
            }
        }
    }

    private void postToRenderThread(Runnable runnable) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null) {
                handler.post(runnable);
            }
        }
    }

    public void renderFrameOnRenderThread() {
        boolean z;
        float f;
        float f2;
        float f3;
        synchronized (this.frameLock) {
            VideoFrame videoFrame = this.pendingFrame;
            if (videoFrame == null) {
                return;
            }
            this.pendingFrame = null;
            EglBase eglBase = this.eglBase;
            if (eglBase != null && eglBase.hasSurface()) {
                synchronized (this.fpsReductionLock) {
                    long j = this.minRenderPeriodNs;
                    if (j != Long.MAX_VALUE) {
                        if (j > 0) {
                            long jNanoTime = System.nanoTime();
                            long j2 = this.nextFrameTimeNs;
                            if (jNanoTime >= j2) {
                                long j3 = j2 + j;
                                this.nextFrameTimeNs = j3;
                                this.nextFrameTimeNs = Math.max(j3, jNanoTime);
                            }
                        }
                        z = true;
                    }
                    z = false;
                }
                long jNanoTime2 = System.nanoTime();
                float rotatedWidth = videoFrame.getRotatedWidth() / videoFrame.getRotatedHeight();
                synchronized (this.layoutLock) {
                    f = this.layoutAspectRatio;
                    if (f == 0.0f) {
                        f = rotatedWidth;
                    }
                }
                if (rotatedWidth > f) {
                    f3 = f / rotatedWidth;
                    f2 = 1.0f;
                } else {
                    f2 = rotatedWidth / f;
                    f3 = 1.0f;
                }
                this.drawMatrix.reset();
                this.drawMatrix.preTranslate(0.5f, 0.5f);
                this.drawMatrix.preScale(this.mirrorHorizontally ? -1.0f : 1.0f, this.mirrorVertically ? -1.0f : 1.0f);
                this.drawMatrix.preScale(f3, f2);
                this.drawMatrix.preTranslate(-0.5f, -0.5f);
                try {
                    if (z) {
                        try {
                            AbstractC50864Ofz.A1I();
                            RendererCommon.GlDrawer glDrawer = this.drawer;
                            if (glDrawer != null) {
                                this.frameDrawer.drawFrame(videoFrame, glDrawer, this.drawMatrix, 0, 0, this.eglBase.surfaceWidth(), this.eglBase.surfaceHeight());
                                long jNanoTime3 = System.nanoTime();
                                if (this.usePresentationTimeStamp) {
                                    this.eglBase.swapBuffers(videoFrame.timestampNs);
                                } else {
                                    this.eglBase.swapBuffers();
                                }
                                long jNanoTime4 = System.nanoTime();
                                synchronized (this.statisticsLock) {
                                    this.framesRendered++;
                                    this.renderTimeNs += jNanoTime4 - jNanoTime2;
                                    this.renderSwapBufferTimeNs += jNanoTime4 - jNanoTime3;
                                }
                                notifyCallbacks(videoFrame, z);
                            }
                        } catch (GlUtil.GlOutOfMemoryException unused) {
                            ErrorCallback errorCallback = this.errorCallback;
                            if (errorCallback != null) {
                                errorCallback.onGlOutOfMemory();
                            }
                            RendererCommon.GlDrawer glDrawer2 = this.drawer;
                            AnonymousClass066.A00(glDrawer2);
                            glDrawer2.release();
                            this.frameDrawer.release();
                            this.bitmapTextureFramebuffer.release();
                        }
                    } else {
                        notifyCallbacks(videoFrame, z);
                    }
                } finally {
                    videoFrame.release();
                }
            }
        }
    }

    private void resetStatistics(long j) {
        synchronized (this.statisticsLock) {
            this.statisticsStartTimeNs = j;
            this.framesReceived = 0;
            this.framesDropped = 0;
            this.framesRendered = 0;
            this.renderTimeNs = 0L;
            this.renderSwapBufferTimeNs = 0L;
        }
    }

    public void addFrameListener(FrameListener frameListener, float f) {
        addFrameListener(frameListener, f, null, false);
    }

    public void clearImage(final float f, final float f2, final float f3, final float f4) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null) {
                handler.postAtFrontOfQueue(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m381xd2f9b71e(f, f2, f3, f4);
                    }
                });
            }
        }
    }

    public void createEglSurface(SurfaceTexture surfaceTexture) {
        createEglSurfaceInternal(surfaceTexture);
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public void init(final EglBase.Context context, final int[] iArr, RendererCommon.GlDrawer glDrawer, boolean z) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                throw C18O.A0W(this.name, "Already initialized");
            }
            this.drawer = glDrawer;
            this.usePresentationTimeStamp = z;
            HandlerWithExceptionCallback handlerWithExceptionCallback = new HandlerWithExceptionCallback(AbstractC50863Ofy.A0L(AbstractC50864Ofz.A0V(AbstractC10760Rg.A0Z(this.name, TAG))), new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer.2
                public RunnableC03582() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EglRenderer.this.handlerLock) {
                        EglRenderer.this.renderThreadHandler = null;
                    }
                }
            });
            this.renderThreadHandler = handlerWithExceptionCallback;
            ThreadUtils.invokeAtFrontUninterruptibly(handlerWithExceptionCallback, new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m382x9e8eaa62(context, iArr);
                }
            });
            this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);
            resetStatistics(System.nanoTime());
            AbstractC50865Og0.A1M(this.renderThreadHandler, this.logStatisticsRunnable);
        }
    }

    /* renamed from: lambda$addFrameListener$3$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m380x4b8197ef(RendererCommon.GlDrawer glDrawer, FrameListener frameListener, float f, boolean z) {
        if (glDrawer == null) {
            glDrawer = this.drawer;
        }
        this.frameListeners.add(new FrameListenerAndParams(frameListener, f, glDrawer, z));
    }

    /* renamed from: lambda$init$0$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m382x9e8eaa62(EglBase.Context context, int[] iArr) {
        EglBase eglBaseCreate;
        if (context == null) {
            EglBase.CC cc = EglBase.CC.$redex_init_class;
            eglBaseCreate = new EglBase10Impl(null, iArr);
        } else {
            eglBaseCreate = EglBase.CC.create(context, iArr);
        }
        this.eglBase = eglBaseCreate;
    }

    /* renamed from: lambda$release$1$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m383xe05d5084(CountDownLatch countDownLatch) {
        synchronized (EglBase.lock) {
            GLES20.glUseProgram(0);
        }
        RendererCommon.GlDrawer glDrawer = this.drawer;
        if (glDrawer != null) {
            glDrawer.release();
            this.drawer = null;
        }
        this.frameDrawer.release();
        this.bitmapTextureFramebuffer.release();
        EglBase eglBase = this.eglBase;
        if (eglBase != null) {
            eglBase.detachCurrent();
            this.eglBase.release();
            this.eglBase = null;
        }
        this.frameListeners.clear();
        countDownLatch.countDown();
    }

    /* renamed from: lambda$release$2$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m384x7ccb4ce3(Looper looper) {
        looper.quit();
    }

    /* renamed from: lambda$releaseEglSurface$5$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m385x1e2c82fd(Runnable runnable) {
        EglBase eglBase = this.eglBase;
        if (eglBase != null) {
            eglBase.detachCurrent();
            this.eglBase.releaseSurface();
        }
        runnable.run();
    }

    /* renamed from: lambda$removeFrameListener$4$com-facebook-wearable-common-comms-rtc-hera-video-core-EglRenderer */
    public /* synthetic */ void m386x6fa0a4cb(CountDownLatch countDownLatch, FrameListener frameListener) {
        countDownLatch.countDown();
        Iterator it = this.frameListeners.iterator();
        while (it.hasNext()) {
            if (((FrameListenerAndParams) it.next()).listener == frameListener) {
                it.remove();
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        synchronized (this.statisticsLock) {
            this.framesReceived++;
        }
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                return;
            }
            synchronized (this.frameLock) {
                VideoFrame videoFrame2 = this.pendingFrame;
                z = false;
                if (videoFrame2 != null) {
                    z = true;
                    videoFrame2.release();
                }
                this.pendingFrame = videoFrame;
                videoFrame.retain();
                this.renderThreadHandler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.renderFrameOnRenderThread();
                    }
                });
            }
            if (z) {
                synchronized (this.statisticsLock) {
                    this.framesDropped++;
                }
            }
        }
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    public void printStackTrace() {
        Thread threadA0x;
        StackTraceElement[] stackTrace;
        int length;
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null && (threadA0x = AbstractC50863Ofy.A0x(handler)) != null && (length = (stackTrace = threadA0x.getStackTrace()).length) > 0) {
                int i = 0;
                do {
                    stackTrace[i].toString();
                    i++;
                } while (i < length);
            }
        }
    }

    public void release() {
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(this.logStatisticsRunnable);
            this.renderThreadHandler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m383xe05d5084(countDownLatchA17);
                }
            });
            final Looper looper = this.renderThreadHandler.getLooper();
            this.renderThreadHandler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    looper.quit();
                }
            });
            this.renderThreadHandler = null;
            ThreadUtils.awaitUninterruptibly(countDownLatchA17);
            synchronized (this.frameLock) {
                VideoFrame videoFrame = this.pendingFrame;
                if (videoFrame != null) {
                    videoFrame.release();
                    this.pendingFrame = null;
                }
            }
        }
    }

    public void releaseEglSurface(final Runnable runnable) {
        this.eglSurfaceCreationRunnable.setSurface(null);
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                runnable.run();
            } else {
                handler.removeCallbacks(this.eglSurfaceCreationRunnable);
                this.renderThreadHandler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m385x1e2c82fd(runnable);
                    }
                });
            }
        }
    }

    public void removeFrameListener(final FrameListener frameListener) {
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                return;
            }
            if (Thread.currentThread() == AbstractC50863Ofy.A0x(handler)) {
                throw AnonymousClass001.A0T("removeFrameListener must not be called on the render thread.");
            }
            postToRenderThread(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m386x6fa0a4cb(countDownLatchA17, frameListener);
                }
            });
            ThreadUtils.awaitUninterruptibly(countDownLatchA17);
        }
    }

    public void setErrorCallback(ErrorCallback errorCallback) {
        this.errorCallback = errorCallback;
    }

    public void setFpsReduction(float f) {
        synchronized (this.fpsReductionLock) {
            long j = this.minRenderPeriodNs;
            long jA0K = f <= 0.0f ? Long.MAX_VALUE : (long) (AbstractC50864Ofz.A0K() / f);
            this.minRenderPeriodNs = jA0K;
            if (jA0K != j) {
                this.nextFrameTimeNs = System.nanoTime();
            }
        }
    }

    public void setLayoutAspectRatio(float f) {
        synchronized (this.layoutLock) {
            this.layoutAspectRatio = f;
        }
    }

    public void setMirror(boolean z) {
        synchronized (this.layoutLock) {
            this.mirrorHorizontally = z;
        }
    }

    public void setMirrorVertically(boolean z) {
        synchronized (this.layoutLock) {
            this.mirrorVertically = z;
        }
    }

    public class EglSurfaceCreation implements Runnable {
        public Object surface;

        public EglSurfaceCreation() {
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            EglBase eglBase;
            if (this.surface != null && (eglBase = EglRenderer.this.eglBase) != null && !eglBase.hasSurface()) {
                Object obj = this.surface;
                if (obj instanceof Surface) {
                    EglRenderer.this.eglBase.createSurface((Surface) obj);
                } else {
                    if (!(obj instanceof SurfaceTexture)) {
                        throw C18P.A0d(obj, "Invalid surface: ", AnonymousClass001.A0k());
                    }
                    EglRenderer.this.eglBase.createSurface((SurfaceTexture) obj);
                }
                EglRenderer.this.eglBase.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }

        public synchronized void setSurface(Object obj) {
            this.surface = obj;
        }

        public /* synthetic */ EglSurfaceCreation(EglRenderer eglRenderer, RunnableC03571 runnableC03571) {
            this();
        }
    }

    public EglRenderer(String str, VideoFrameDrawer videoFrameDrawer) {
        this.handlerLock = AnonymousClass001.A0S();
        this.frameListeners = AnonymousClass001.A0t();
        this.fpsReductionLock = AnonymousClass001.A0S();
        this.drawMatrix = AbstractC36435HSq.A0T();
        this.frameLock = AnonymousClass001.A0S();
        this.layoutLock = AnonymousClass001.A0S();
        this.statisticsLock = AnonymousClass001.A0S();
        this.bitmapTextureFramebuffer = new GlTextureFrameBuffer(6408);
        this.logStatisticsRunnable = new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer.1
            public RunnableC03571() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EglRenderer.this.logStatistics();
                synchronized (EglRenderer.this.handlerLock) {
                    EglRenderer eglRenderer = EglRenderer.this;
                    Handler handler = eglRenderer.renderThreadHandler;
                    if (handler != null) {
                        handler.removeCallbacks(eglRenderer.logStatisticsRunnable);
                        EglRenderer eglRenderer2 = EglRenderer.this;
                        AbstractC50865Og0.A1M(eglRenderer2.renderThreadHandler, eglRenderer2.logStatisticsRunnable);
                    }
                }
            }
        };
        this.eglSurfaceCreationRunnable = new EglSurfaceCreation();
        this.name = str;
        this.frameDrawer = videoFrameDrawer;
    }

    public void addFrameListener(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer) {
        addFrameListener(frameListener, f, glDrawer, false);
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void createEglSurface(Surface surface) {
        createEglSurfaceInternal(surface);
    }

    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, iArr, glDrawer, false);
    }

    public void addFrameListener(final FrameListener frameListener, final float f, final RendererCommon.GlDrawer glDrawer, final boolean z) {
        postToRenderThread(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m380x4b8197ef(glDrawer, frameListener, f, z);
            }
        });
    }
}
