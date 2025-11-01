package org.webrtc;

import java.nio.ByteBuffer;
import org.webrtc.VideoFrame;

/* loaded from: classes10.dex */
public class NV12Buffer implements VideoFrame.Buffer {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ByteBuffer A04;
    public RefCountDelegate A05;

    public static native void nativeCropAndScale(int i, int i2, int i3, int i4, int i5, int i6, ByteBuffer byteBuffer, int i7, int i8, int i9, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, ByteBuffer byteBuffer4, int i13);

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        JavaI420Buffer javaI420BufferA00 = JavaI420Buffer.A00(i5, i6);
        nativeCropAndScale(i, i2, i3, i4, i5, i6, this.A04, this.A03, this.A00, this.A02, this.A01, javaI420BufferA00.getDataY(), javaI420BufferA00.getStrideY(), javaI420BufferA00.getDataU(), javaI420BufferA00.getStrideU(), javaI420BufferA00.getDataV(), javaI420BufferA00.getStrideV());
        return javaI420BufferA00;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return 0;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.A00;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.A03;
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void release() {
        this.A05.release();
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void retain() {
        this.A05.retain();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        int i = this.A03;
        int i2 = this.A00;
        return (VideoFrame.I420Buffer) cropAndScale(0, 0, i, i2, i, i2);
    }
}
