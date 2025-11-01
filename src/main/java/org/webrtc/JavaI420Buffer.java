package org.webrtc;

import java.nio.ByteBuffer;
import org.webrtc.JniCommon;
import org.webrtc.VideoFrame;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class JavaI420Buffer implements VideoFrame.I420Buffer {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ByteBuffer A05;
    public ByteBuffer A06;
    public ByteBuffer A07;
    public RefCountDelegate A08;

    public static JavaI420Buffer A00(int i, int i2) {
        int i3 = (i2 + 1) / 2;
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = i4 * i3;
        int i7 = i6 + i5;
        final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer((i4 * 2 * i3) + i5);
        byteBufferNativeAllocateByteBuffer.position(0);
        ByteBuffer byteBufferA0y = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i5);
        byteBufferNativeAllocateByteBuffer.position(i5);
        ByteBuffer byteBufferA0y2 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i7);
        byteBufferNativeAllocateByteBuffer.position(i7);
        ByteBuffer byteBufferA0y3 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i7 + i6);
        Runnable runnable = new Runnable() { // from class: X.RP3
            public static final String __redex_internal_original_name = "JavaI420Buffer$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
            }
        };
        JavaI420Buffer javaI420Buffer = new JavaI420Buffer();
        javaI420Buffer.A04 = i;
        javaI420Buffer.A00 = i2;
        javaI420Buffer.A07 = byteBufferA0y;
        javaI420Buffer.A05 = byteBufferA0y2;
        javaI420Buffer.A06 = byteBufferA0y3;
        javaI420Buffer.A03 = i;
        javaI420Buffer.A01 = i4;
        javaI420Buffer.A02 = i4;
        javaI420Buffer.A08 = new RefCountDelegate(runnable);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return javaI420Buffer;
    }

    public static JavaI420Buffer A01(Runnable runnable, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5) {
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw AnonymousClass001.A0L("Data buffers cannot be null.");
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw AnonymousClass001.A0L("Data buffers must be direct byte buffers.");
        }
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
        ByteBuffer byteBufferSlice3 = byteBuffer3.slice();
        int i6 = (i + 1) / 2;
        int i7 = (i2 + 1) / 2;
        A03(byteBufferSlice, i, i2, i3);
        A03(byteBufferSlice2, i6, i7, i4);
        A03(byteBufferSlice3, i6, i7, i5);
        JavaI420Buffer javaI420Buffer = new JavaI420Buffer();
        javaI420Buffer.A04 = i;
        javaI420Buffer.A00 = i2;
        javaI420Buffer.A07 = byteBufferSlice;
        javaI420Buffer.A05 = byteBufferSlice2;
        javaI420Buffer.A06 = byteBufferSlice3;
        javaI420Buffer.A03 = i3;
        javaI420Buffer.A01 = i4;
        javaI420Buffer.A02 = i5;
        javaI420Buffer.A08 = new RefCountDelegate(runnable);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return javaI420Buffer;
    }

    public static JavaI420Buffer A02(final VideoFrame.I420Buffer i420Buffer, int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 != i5 || i4 != i6) {
            JavaI420Buffer javaI420BufferA00 = A00(i5, i6);
            nativeCropAndScaleI420(i420Buffer.getDataY(), i420Buffer.getStrideY(), i420Buffer.getDataU(), i420Buffer.getStrideU(), i420Buffer.getDataV(), i420Buffer.getStrideV(), i, i2, i3, i4, javaI420BufferA00.getDataY(), javaI420BufferA00.getStrideY(), javaI420BufferA00.getDataU(), javaI420BufferA00.getStrideU(), javaI420BufferA00.getDataV(), javaI420BufferA00.getStrideV(), i5, i6);
            return javaI420BufferA00;
        }
        ByteBuffer dataY = i420Buffer.getDataY();
        ByteBuffer dataU = i420Buffer.getDataU();
        ByteBuffer dataV = i420Buffer.getDataV();
        dataY.position(i + (i420Buffer.getStrideY() * i2));
        int i7 = i / 2;
        int i8 = i2 / 2;
        dataU.position((i420Buffer.getStrideU() * i8) + i7);
        dataV.position(i7 + (i8 * i420Buffer.getStrideV()));
        i420Buffer.retain();
        ByteBuffer byteBufferSlice = dataY.slice();
        int strideY = i420Buffer.getStrideY();
        ByteBuffer byteBufferSlice2 = dataU.slice();
        int strideU = i420Buffer.getStrideU();
        return A01(new Runnable() { // from class: X.RP2
            public static final String __redex_internal_original_name = "JavaI420Buffer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                i420Buffer.release();
            }
        }, byteBufferSlice, byteBufferSlice2, dataV.slice(), i5, i6, strideY, strideU, i420Buffer.getStrideV());
    }

    public static void A03(ByteBuffer byteBuffer, int i, int i2, int i3) {
        int i4 = (i3 * (i2 - 1)) + i;
        if (byteBuffer.capacity() < i4) {
            throw AbstractC50864Ofz.A0p("Buffer must be at least ", " bytes, but was ", i4, byteBuffer.capacity());
        }
    }

    public static native void nativeCropAndScaleI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, ByteBuffer byteBuffer4, int i8, ByteBuffer byteBuffer5, int i9, ByteBuffer byteBuffer6, int i10, int i11, int i12);

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        return A02(this, i, i2, i3, i4, i5, i6);
    }

    @Override // org.webrtc.VideoFrame.I420Buffer, org.webrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return 1;
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataU() {
        return this.A05.slice();
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataV() {
        return this.A06.slice();
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataY() {
        return this.A07.slice();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.A00;
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public int getStrideU() {
        return this.A01;
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public int getStrideV() {
        return this.A02;
    }

    @Override // org.webrtc.VideoFrame.I420Buffer
    public int getStrideY() {
        return this.A03;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.A04;
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void release() {
        this.A08.release();
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void retain() {
        this.A08.retain();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        retain();
        return this;
    }
}
