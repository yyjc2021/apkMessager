package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import java.util.concurrent.Callable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class SurfaceTextureHelper {
    public static final String TAG = "SurfaceTextureHelper";
    public final EglBase eglBase;
    public final FrameRefMonitor frameRefMonitor;
    public int frameRotation;
    public final Handler handler;
    public boolean hasPendingTexture;
    public boolean isQuitting;
    public volatile boolean isTextureInUse;
    public VideoSink listener;
    public final int oesTextureId;
    public VideoSink pendingListener;
    public final Runnable setListenerRunnable;
    public final SurfaceTexture surfaceTexture;
    public int textureHeight;
    public final TextureBufferImpl.RefCountMonitor textureRefCountMonitor;
    public int textureWidth;
    public final YuvConverter yuvConverter;

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$1 */
    public class CallableC03601 implements Callable {
        public final /* synthetic */ boolean val$alignTimestamps;
        public final /* synthetic */ FrameRefMonitor val$frameRefMonitor;
        public final /* synthetic */ Handler val$handler;
        public final /* synthetic */ String val$threadName;
        public final /* synthetic */ YuvConverter val$yuvConverter;

        public CallableC03601(Handler handler, boolean z, YuvConverter yuvConverter, FrameRefMonitor frameRefMonitor, String str) {
            handler = handler;
            z = z;
            yuvConverter = yuvConverter;
            frameRefMonitor = frameRefMonitor;
            str = str;
        }

        @Override // java.util.concurrent.Callable
        public SurfaceTextureHelper call() {
            try {
                return new SurfaceTextureHelper(context, handler, z, yuvConverter, frameRefMonitor);
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$2 */
    public class C03612 implements TextureBufferImpl.RefCountMonitor {
        public C03612() {
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
        public void onDestroy(TextureBufferImpl textureBufferImpl) {
            SurfaceTextureHelper.this.returnTextureFrame();
            FrameRefMonitor frameRefMonitor = SurfaceTextureHelper.this.frameRefMonitor;
            if (frameRefMonitor != null) {
                frameRefMonitor.onDestroyBuffer(textureBufferImpl);
            }
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
        public void onRelease(TextureBufferImpl textureBufferImpl) {
            FrameRefMonitor frameRefMonitor = SurfaceTextureHelper.this.frameRefMonitor;
            if (frameRefMonitor != null) {
                frameRefMonitor.onReleaseBuffer(textureBufferImpl);
            }
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
        public void onRetain(TextureBufferImpl textureBufferImpl) {
            FrameRefMonitor frameRefMonitor = SurfaceTextureHelper.this.frameRefMonitor;
            if (frameRefMonitor != null) {
                frameRefMonitor.onRetainBuffer(textureBufferImpl);
            }
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$3 */
    public class RunnableC03623 implements Runnable {
        public RunnableC03623() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SurfaceTextureHelper surfaceTextureHelper = SurfaceTextureHelper.this;
            surfaceTextureHelper.listener = surfaceTextureHelper.pendingListener;
            surfaceTextureHelper.pendingListener = null;
            if (surfaceTextureHelper.hasPendingTexture) {
                surfaceTextureHelper.updateTexImage();
                SurfaceTextureHelper.this.hasPendingTexture = false;
            }
        }
    }

    public interface FrameRefMonitor {
        void onDestroyBuffer(VideoFrame.TextureBuffer textureBuffer);

        void onNewBuffer(VideoFrame.TextureBuffer textureBuffer);

        void onReleaseBuffer(VideoFrame.TextureBuffer textureBuffer);

        void onRetainBuffer(VideoFrame.TextureBuffer textureBuffer);
    }

    public /* synthetic */ SurfaceTextureHelper(EglBase.Context context, Handler handler, boolean z, YuvConverter yuvConverter, FrameRefMonitor frameRefMonitor, CallableC03601 callableC03601) {
        this(context, handler, z, yuvConverter, frameRefMonitor);
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context) {
        return create(str, context, false, new YuvConverter(), null);
    }

    private void release() {
        if (AbstractC50863Ofy.A0x(this.handler) != Thread.currentThread()) {
            throw AnonymousClass001.A0P("Wrong thread.");
        }
        if (this.isTextureInUse || !this.isQuitting) {
            throw AnonymousClass001.A0P("Unexpected release.");
        }
        this.yuvConverter.release();
        AbstractC50864Ofz.A1J(this.oesTextureId);
        this.surfaceTexture.release();
        this.eglBase.release();
        this.handler.getLooper().quit();
    }

    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m395x32fff33f();
            }
        });
    }

    private void tryDeliverTextureFrame() {
        if (AbstractC50863Ofy.A0x(this.handler) != Thread.currentThread()) {
            throw AnonymousClass001.A0P("Wrong thread.");
        }
        if (this.isQuitting || !this.hasPendingTexture || this.isTextureInUse || this.listener == null || this.textureWidth == 0 || this.textureHeight == 0) {
            return;
        }
        this.isTextureInUse = true;
        this.hasPendingTexture = false;
        updateTexImage();
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        this.surfaceTexture.getTransformMatrix(fArrA1Y);
        long timestamp = this.surfaceTexture.getTimestamp();
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(this.textureWidth, this.textureHeight, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, AbstractC165647oU.A0D(fArrA1Y), this.handler, this.yuvConverter, this.textureRefCountMonitor);
        FrameRefMonitor frameRefMonitor = this.frameRefMonitor;
        if (frameRefMonitor != null) {
            frameRefMonitor.onNewBuffer(textureBufferImpl);
        }
        VideoFrame videoFrame = new VideoFrame(textureBufferImpl, this.frameRotation, timestamp);
        this.listener.onFrame(videoFrame);
        videoFrame.release();
    }

    public void updateTexImage() {
        synchronized (EglBase.lock) {
            this.surfaceTexture.updateTexImage();
        }
    }

    public void dispose() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m392x85df8c63();
            }
        });
    }

    public void forceFrame() {
        this.handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m393xf04b1e1d();
            }
        });
    }

    public Handler getHandler() {
        return this.handler;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public boolean isTextureInUse() {
        return this.isTextureInUse;
    }

    /* renamed from: lambda$dispose$7$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m392x85df8c63() {
        this.isQuitting = true;
        if (this.isTextureInUse) {
            return;
        }
        release();
    }

    /* renamed from: lambda$forceFrame$4$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m393xf04b1e1d() {
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    /* renamed from: lambda$new$0$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m394xaf06461d(SurfaceTexture surfaceTexture) {
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    /* renamed from: lambda$returnTextureFrame$6$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m395x32fff33f() {
        this.isTextureInUse = false;
        if (this.isQuitting) {
            release();
        } else {
            tryDeliverTextureFrame();
        }
    }

    /* renamed from: lambda$setFrameRotation$5$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m396x12fc0425(int i) {
        this.frameRotation = i;
    }

    /* renamed from: lambda$setTextureSize$2$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m397xfcc1ed53(int i, int i2) {
        this.textureWidth = i;
        this.textureHeight = i2;
        tryDeliverTextureFrame();
    }

    /* renamed from: lambda$setTextureSize$3$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m398xfd906bd4(boolean z, int i, int i2) {
        int i3 = i2;
        if (z) {
            i3 = i;
        }
        this.textureWidth = i3;
        if (z) {
            i = i2;
        }
        this.textureHeight = i;
        tryDeliverTextureFrame();
    }

    /* renamed from: lambda$stopListening$1$com-facebook-wearable-common-comms-rtc-hera-video-core-SurfaceTextureHelper */
    public /* synthetic */ void m399x73bbb657() {
        this.listener = null;
        this.pendingListener = null;
    }

    public void setFrameRotation(final int i) {
        this.handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.frameRotation = i;
            }
        });
    }

    public void setTextureSize(final int i, final int i2) {
        if (i <= 0) {
            throw AbstractC10760Rg.A03("Texture width must be positive, but was ", i);
        }
        if (i2 <= 0) {
            throw AbstractC10760Rg.A03("Texture height must be positive, but was ", i2);
        }
        this.surfaceTexture.setDefaultBufferSize(i, i2);
        this.handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m397xfcc1ed53(i, i2);
            }
        });
    }

    public void startListening(VideoSink videoSink) {
        if (this.listener != null || this.pendingListener != null) {
            throw AnonymousClass001.A0P("SurfaceTextureHelper listener has already been set.");
        }
        this.pendingListener = videoSink;
        this.handler.post(this.setListenerRunnable);
    }

    public void stopListening() {
        this.handler.removeCallbacks(this.setListenerRunnable);
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m399x73bbb657();
            }
        });
    }

    public SurfaceTextureHelper(EglBase.Context context, Handler handler, boolean z, YuvConverter yuvConverter, FrameRefMonitor frameRefMonitor) {
        this.textureRefCountMonitor = new TextureBufferImpl.RefCountMonitor() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper.2
            public C03612() {
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onDestroy(TextureBufferImpl textureBufferImpl) {
                SurfaceTextureHelper.this.returnTextureFrame();
                FrameRefMonitor frameRefMonitor2 = SurfaceTextureHelper.this.frameRefMonitor;
                if (frameRefMonitor2 != null) {
                    frameRefMonitor2.onDestroyBuffer(textureBufferImpl);
                }
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRelease(TextureBufferImpl textureBufferImpl) {
                FrameRefMonitor frameRefMonitor2 = SurfaceTextureHelper.this.frameRefMonitor;
                if (frameRefMonitor2 != null) {
                    frameRefMonitor2.onReleaseBuffer(textureBufferImpl);
                }
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRetain(TextureBufferImpl textureBufferImpl) {
                FrameRefMonitor frameRefMonitor2 = SurfaceTextureHelper.this.frameRefMonitor;
                if (frameRefMonitor2 != null) {
                    frameRefMonitor2.onRetainBuffer(textureBufferImpl);
                }
            }
        };
        this.setListenerRunnable = new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper.3
            public RunnableC03623() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper surfaceTextureHelper = SurfaceTextureHelper.this;
                surfaceTextureHelper.listener = surfaceTextureHelper.pendingListener;
                surfaceTextureHelper.pendingListener = null;
                if (surfaceTextureHelper.hasPendingTexture) {
                    surfaceTextureHelper.updateTexImage();
                    SurfaceTextureHelper.this.hasPendingTexture = false;
                }
            }
        };
        if (AbstractC50863Ofy.A0x(handler) == Thread.currentThread()) {
            this.handler = handler;
            this.yuvConverter = yuvConverter;
            this.frameRefMonitor = frameRefMonitor;
            EglBase eglBaseCreate = EglBase.CC.create(context, EglBase.CONFIG_PIXEL_BUFFER);
            this.eglBase = eglBaseCreate;
            try {
                eglBaseCreate.createDummyPbufferSurface();
                eglBaseCreate.makeCurrent();
                int iGenerateTexture = GlUtil.generateTexture(36197);
                this.oesTextureId = iGenerateTexture;
                SurfaceTexture surfaceTexture = new SurfaceTexture(iGenerateTexture);
                this.surfaceTexture = surfaceTexture;
                surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda5
                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                        this.f$0.m394xaf06461d(surfaceTexture2);
                    }
                }, handler);
                return;
            } catch (RuntimeException e) {
                this.eglBase.release();
                handler.getLooper().quit();
                throw e;
            }
        }
        throw AnonymousClass001.A0P("SurfaceTextureHelper must be created on the handler thread");
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context, boolean z) {
        return create(str, context, z, new YuvConverter(), null);
    }

    public void setTextureSize(final int i, final int i2, final boolean z) {
        if (i > 0) {
            if (i2 > 0) {
                this.surfaceTexture.setDefaultBufferSize(i, i2);
                this.handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m398xfd906bd4(z, i2, i);
                    }
                });
                return;
            }
            throw AbstractC10760Rg.A03("Texture height must be positive, but was ", i2);
        }
        throw AbstractC10760Rg.A03("Texture width must be positive, but was ", i);
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context, boolean z, YuvConverter yuvConverter, FrameRefMonitor frameRefMonitor) {
        Handler handlerA0A = AnonymousClass001.A0A(AbstractC50864Ofz.A0V(str));
        return (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(handlerA0A, new Callable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper.1
            public final /* synthetic */ boolean val$alignTimestamps;
            public final /* synthetic */ FrameRefMonitor val$frameRefMonitor;
            public final /* synthetic */ Handler val$handler;
            public final /* synthetic */ String val$threadName;
            public final /* synthetic */ YuvConverter val$yuvConverter;

            public CallableC03601(Handler handlerA0A2, boolean z2, YuvConverter yuvConverter2, FrameRefMonitor frameRefMonitor2, String str2) {
                handler = handlerA0A2;
                z = z2;
                yuvConverter = yuvConverter2;
                frameRefMonitor = frameRefMonitor2;
                str = str2;
            }

            @Override // java.util.concurrent.Callable
            public SurfaceTextureHelper call() {
                try {
                    return new SurfaceTextureHelper(context, handler, z, yuvConverter, frameRefMonitor);
                } catch (RuntimeException unused) {
                    return null;
                }
            }
        });
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context, boolean z, YuvConverter yuvConverter) {
        return create(str, context, z, yuvConverter, null);
    }
}
