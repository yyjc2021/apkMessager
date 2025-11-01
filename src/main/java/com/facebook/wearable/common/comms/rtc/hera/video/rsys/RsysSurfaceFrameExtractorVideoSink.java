package com.facebook.wearable.common.comms.rtc.hera.video.rsys;

import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.facebook.wearable.common.comms.rtc.hera.video.util.SurfaceFrameExtractorVideoSink;
import java.nio.ByteBuffer;
import org.webrtc.JavaI420Buffer;
import org.webrtc.VideoFrame;
import p000X.AWD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C53247Q8y;
import p000X.C53524QMp;
import p000X.C55152RbI;
import p000X.QK6;
import p000X.ROY;
import p000X.ROZ;

/* loaded from: classes10.dex */
public final class RsysSurfaceFrameExtractorVideoSink extends SurfaceFrameExtractorVideoSink {
    public static final C53247Q8y Companion = new C53247Q8y();
    public static final String TAG = "WARP.RsysSurfaceFEVSink";
    public QK6 yuvConverter;

    public RsysSurfaceFrameExtractorVideoSink() {
        HeraNativeLoader.load();
        initHybrid();
    }

    private final native void initHybrid();

    private final native void nativeOnFrame(VideoFrame videoFrame);

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.util.SurfaceFrameExtractorVideoSink
    public void onFrame(com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame videoFrame) {
        VideoFrame.Buffer bufferA01;
        VideoFrame.TextureBuffer.Type type;
        C24750yX.A0G(videoFrame, 0);
        videoFrame.getRotatedWidth();
        videoFrame.getRotatedHeight();
        QK6 qk6 = this.yuvConverter;
        if (qk6 == null) {
            qk6 = new QK6();
            this.yuvConverter = qk6;
        }
        VideoFrame.Buffer buffer = videoFrame.buffer;
        if (buffer instanceof TextureBufferImpl) {
            C24750yX.A0K(buffer, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl");
            TextureBufferImpl textureBufferImpl = (TextureBufferImpl) buffer;
            textureBufferImpl.retain();
            int width = textureBufferImpl.getWidth();
            int height = textureBufferImpl.getHeight();
            int iOrdinal = textureBufferImpl.getType().ordinal();
            if (iOrdinal == 0) {
                type = VideoFrame.TextureBuffer.Type.OES;
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                type = VideoFrame.TextureBuffer.Type.RGB;
            }
            bufferA01 = new C55152RbI(textureBufferImpl.getTransformMatrix(), textureBufferImpl.toI420Handler, new AWD(new ROY(textureBufferImpl)), type, qk6, width, height, width, height, textureBufferImpl.getTextureId());
        } else {
            if (!(buffer instanceof VideoFrame.I420Buffer)) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(buffer, "Unsupported buffer type: ", AnonymousClass001.A0k()));
            }
            C24750yX.A0K(buffer, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame.I420Buffer");
            VideoFrame.I420Buffer i420Buffer = (VideoFrame.I420Buffer) buffer;
            i420Buffer.retain();
            int width2 = i420Buffer.getWidth();
            int height2 = i420Buffer.getHeight();
            ByteBuffer dataY = i420Buffer.getDataY();
            int strideY = i420Buffer.getStrideY();
            ByteBuffer dataU = i420Buffer.getDataU();
            int strideU = i420Buffer.getStrideU();
            bufferA01 = JavaI420Buffer.A01(new ROZ(i420Buffer), dataY, dataU, i420Buffer.getDataV(), width2, height2, strideY, strideU, i420Buffer.getStrideV());
        }
        nativeOnFrame(new org.webrtc.VideoFrame(bufferA01, videoFrame.rotation, videoFrame.timestampNs));
        videoFrame.release();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.util.SurfaceFrameExtractorVideoSink, com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void release() {
        QK6 qk6 = this.yuvConverter;
        if (qk6 != null) {
            C53524QMp c53524QMp = qk6.A02;
            c53524QMp.A00();
            qk6.A00.release();
            qk6.A01.A00();
            qk6.A03.A02();
            c53524QMp.A00 = null;
        }
        super.release();
    }
}
