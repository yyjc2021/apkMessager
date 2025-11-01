package p000X;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import org.webrtc.JavaI420Buffer;
import org.webrtc.VideoFrame;
import org.webrtc.YuvHelper;

/* loaded from: classes10.dex */
public abstract class QAY {
    public static final VideoFrame A00(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
        byteBufferAllocateDirect.rewind();
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i);
        int i2 = i / 4;
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(i2);
        ByteBuffer byteBufferAllocateDirect4 = ByteBuffer.allocateDirect(i2);
        int i3 = width / 2;
        YuvHelper.A00(byteBufferAllocateDirect2, "dstY");
        YuvHelper.A00(byteBufferAllocateDirect3, "dstU");
        YuvHelper.A00(byteBufferAllocateDirect4, "dstV");
        YuvHelper.nativeABGRToI420(byteBufferAllocateDirect, width * 4, byteBufferAllocateDirect2, width, byteBufferAllocateDirect3, i3, byteBufferAllocateDirect4, i3, width, height);
        return new VideoFrame(JavaI420Buffer.A01(null, byteBufferAllocateDirect2, byteBufferAllocateDirect3, byteBufferAllocateDirect4, width, height, width, i3, i3), 0, 0L);
    }
}
