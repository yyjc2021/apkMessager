package p000X;

import android.graphics.Matrix;
import android.os.Handler;
import org.webrtc.RefCountDelegate;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* renamed from: X.RbI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55152RbI implements VideoFrame.TextureBuffer {
    public final Handler A00;
    public final QK6 A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final Matrix A07;
    public final RefCountDelegate A08;
    public final InterfaceC55781RpH A09;
    public final VideoFrame.TextureBuffer.Type A0A;

    public C55152RbI(Matrix matrix, Handler handler, final InterfaceC55781RpH interfaceC55781RpH, VideoFrame.TextureBuffer.Type type, QK6 qk6, int i, int i2, int i3, int i4, int i5) {
        this.A05 = i;
        this.A04 = i2;
        this.A06 = i3;
        this.A02 = i4;
        this.A0A = type;
        this.A03 = i5;
        this.A07 = matrix;
        this.A00 = handler;
        this.A01 = qk6;
        this.A08 = new RefCountDelegate(new Runnable() { // from class: X.RSc
            public static final String __redex_internal_original_name = "TextureBufferImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC55781RpH.C09();
            }
        });
        this.A09 = interfaceC55781RpH;
    }

    private C55152RbI A00(Matrix matrix, int i, int i2, int i3, int i4) {
        Matrix matrix2 = new Matrix(this.A07);
        matrix2.preConcat(matrix);
        retain();
        VideoFrame.TextureBuffer.Type type = this.A0A;
        int i5 = this.A03;
        return new C55152RbI(matrix2, this.A00, new C55149Rb8(this), type, this.A01, i, i2, i3, i4, i5);
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public /* bridge */ /* synthetic */ VideoFrame.TextureBuffer applyTransformMatrix(Matrix matrix, int i, int i2) {
        return A00(matrix, i, i2, i, i2);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        int i7 = this.A02;
        float f = this.A06;
        float f2 = i7;
        matrixA0T.preTranslate(i / f, (i7 - (i2 + i4)) / f2);
        matrixA0T.preScale(i3 / f, i4 / f2);
        return A00(matrixA0T, AbstractC50863Ofy.A03(this.A05 * i3, f), AbstractC50863Ofy.A03(this.A04 * i4, f2), i5, i6);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return 0;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.A02;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.A03;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.A07;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.A0A;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public int getUnscaledHeight() {
        return this.A04;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public int getUnscaledWidth() {
        return this.A05;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.A06;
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
        return (VideoFrame.I420Buffer) ThreadUtils.invokeAtFrontUninterruptibly(this.A00, new RYD(this, 28));
    }
}
