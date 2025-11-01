package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.JavaI420Buffer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import org.webrtc.VideoFrame;

/* renamed from: X.Q8x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53246Q8x {
    public static final VideoFrame A00(YuvConverter yuvConverter, org.webrtc.VideoFrame videoFrame) {
        VideoFrame.Buffer bufferWrap;
        VideoFrame.TextureBuffer.Type type;
        C24750yX.A0G(yuvConverter, 1);
        VideoFrame.Buffer buffer = videoFrame.buffer;
        if (buffer instanceof C55152RbI) {
            C24750yX.A0K(buffer, "null cannot be cast to non-null type org.webrtc.TextureBufferImpl");
            C55152RbI c55152RbI = (C55152RbI) buffer;
            c55152RbI.retain();
            int width = c55152RbI.getWidth();
            int height = c55152RbI.getHeight();
            VideoFrame.TextureBuffer.Type type2 = c55152RbI.getType();
            if (type2 != null) {
                int iOrdinal = type2.ordinal();
                if (iOrdinal == 0) {
                    type = VideoFrame.TextureBuffer.Type.OES;
                } else if (iOrdinal == 1) {
                    type = VideoFrame.TextureBuffer.Type.RGB;
                }
                bufferWrap = new TextureBufferImpl(width, height, type, c55152RbI.getTextureId(), c55152RbI.getTransformMatrix(), c55152RbI.A00, yuvConverter, new ROW(c55152RbI));
            }
            throw C18N.A16();
        }
        if (!(buffer instanceof VideoFrame.I420Buffer)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(buffer, "Unsupported buffer type: ", AnonymousClass001.A0k()));
        }
        C24750yX.A0K(buffer, "null cannot be cast to non-null type org.webrtc.VideoFrame.I420Buffer");
        VideoFrame.I420Buffer i420Buffer = (VideoFrame.I420Buffer) buffer;
        i420Buffer.retain();
        bufferWrap = JavaI420Buffer.wrap(i420Buffer.getWidth(), i420Buffer.getHeight(), i420Buffer.getDataY(), i420Buffer.getStrideY(), i420Buffer.getDataU(), i420Buffer.getStrideU(), i420Buffer.getDataV(), i420Buffer.getStrideV(), new ROX(i420Buffer));
        return new com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame(bufferWrap, videoFrame.rotation, videoFrame.timestampNs);
    }
}
