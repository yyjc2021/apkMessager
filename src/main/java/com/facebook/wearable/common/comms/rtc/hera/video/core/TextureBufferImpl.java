package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.Matrix;
import android.os.Handler;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import java.util.concurrent.Callable;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;

/* loaded from: classes10.dex */
public class TextureBufferImpl implements VideoFrame.TextureBuffer {
    public final int height;

    /* renamed from: id */
    public final int f3834id;
    public final RefCountDelegate refCountDelegate;
    public final RefCountMonitor refCountMonitor;
    public final Handler toI420Handler;
    public final Matrix transformMatrix;
    public final VideoFrame.TextureBuffer.Type type;
    public final int unscaledHeight;
    public final int unscaledWidth;
    public final int width;
    public final YuvConverter yuvConverter;

    public interface RefCountMonitor {
        void onDestroy(TextureBufferImpl textureBufferImpl);

        void onRelease(TextureBufferImpl textureBufferImpl);

        void onRetain(TextureBufferImpl textureBufferImpl);
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, Handler handler, YuvConverter yuvConverter, final Runnable runnable) {
        this(i, i2, i, i2, type, i3, matrix, handler, yuvConverter, new RefCountMonitor() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.1
            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onDestroy(TextureBufferImpl textureBufferImpl) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRelease(TextureBufferImpl textureBufferImpl) {
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRetain(TextureBufferImpl textureBufferImpl) {
            }
        });
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.TextureBuffer
    public TextureBufferImpl applyTransformMatrix(Matrix matrix, int i, int i2) {
        return applyTransformMatrix(matrix, i, i2, i, i2);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.preTranslate(i / this.width, (r3 - (i2 + i4)) / this.height);
        matrixA0T.preScale(i3 / this.width, i4 / this.height);
        return applyTransformMatrix(matrixA0T, AbstractC50863Ofy.A03(this.unscaledWidth * i3, this.width), AbstractC50863Ofy.A03(this.unscaledHeight * i4, this.height), i5, i6);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer
    public /* synthetic */ VideoFrame.Buffer.Type getBufferType() {
        return VideoFrame.Buffer.Type.NATIVE;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.f3834id;
    }

    public Handler getToI420Handler() {
        return this.toI420Handler;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    public int getUnscaledHeight() {
        return this.unscaledHeight;
    }

    public int getUnscaledWidth() {
        return this.unscaledWidth;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    public YuvConverter getYuvConverter() {
        return this.yuvConverter;
    }

    /* renamed from: lambda$new$0$com-facebook-wearable-common-comms-rtc-hera-video-core-TextureBufferImpl */
    public /* synthetic */ void m400x3419207a(RefCountMonitor refCountMonitor) {
        refCountMonitor.onDestroy(this);
    }

    /* renamed from: lambda$toI420$1$com-facebook-wearable-common-comms-rtc-hera-video-core-TextureBufferImpl */
    public /* synthetic */ VideoFrame.I420Buffer m401xdfbaf11b() {
        return this.yuvConverter.convert(this);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer, com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
    public void release() {
        this.refCountMonitor.onRelease(this);
        this.refCountDelegate.release();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer, com.facebook.wearable.common.comms.rtc.hera.video.core.RefCounted
    public void retain() {
        this.refCountMonitor.onRetain(this);
        this.refCountDelegate.retain();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        return (VideoFrame.I420Buffer) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new Callable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TextureBufferImpl textureBufferImpl = this.f$0;
                return textureBufferImpl.yuvConverter.convert(textureBufferImpl);
            }
        });
    }

    public TextureBufferImpl(int i, int i2, int i3, int i4, VideoFrame.TextureBuffer.Type type, int i5, Matrix matrix, Handler handler, YuvConverter yuvConverter, final RefCountMonitor refCountMonitor) {
        this.unscaledWidth = i;
        this.unscaledHeight = i2;
        this.width = i3;
        this.height = i4;
        this.type = type;
        this.f3834id = i5;
        this.transformMatrix = matrix;
        this.toI420Handler = handler;
        this.yuvConverter = yuvConverter;
        this.refCountDelegate = new RefCountDelegate(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                refCountMonitor.onDestroy(this.f$0);
            }
        });
        this.refCountMonitor = refCountMonitor;
    }

    private TextureBufferImpl applyTransformMatrix(Matrix matrix, int i, int i2, int i3, int i4) {
        Matrix matrix2 = new Matrix(this.transformMatrix);
        matrix2.preConcat(matrix);
        retain();
        return new TextureBufferImpl(i, i2, i3, i4, this.type, this.f3834id, matrix2, this.toI420Handler, this.yuvConverter, new RefCountMonitor() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.2
            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onDestroy(TextureBufferImpl textureBufferImpl) {
                TextureBufferImpl.this.release();
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRelease(TextureBufferImpl textureBufferImpl) {
                TextureBufferImpl textureBufferImpl2 = TextureBufferImpl.this;
                textureBufferImpl2.refCountMonitor.onRelease(textureBufferImpl2);
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl.RefCountMonitor
            public void onRetain(TextureBufferImpl textureBufferImpl) {
                TextureBufferImpl textureBufferImpl2 = TextureBufferImpl.this;
                textureBufferImpl2.refCountMonitor.onRetain(textureBufferImpl2);
            }
        });
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, Handler handler, YuvConverter yuvConverter, RefCountMonitor refCountMonitor) {
        this(i, i2, i, i2, type, i3, matrix, handler, yuvConverter, refCountMonitor);
    }
}
