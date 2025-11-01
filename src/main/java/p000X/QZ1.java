package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* loaded from: classes10.dex */
public final class QZ1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public SurfaceTexture A04;
    public Handler A05;
    public Runnable A06;
    public InterfaceC56097Rvm A07;
    public InterfaceC55781RpH A08;
    public VideoSink A09;
    public VideoSink A0A;
    public QK6 A0B;
    public boolean A0C;
    public boolean A0D;
    public volatile boolean A0E;

    public static void A00(QZ1 qz1) {
        Handler handler = qz1.A05;
        if (AbstractC50863Ofy.A0x(handler) != Thread.currentThread()) {
            throw AnonymousClass001.A0P("Wrong thread.");
        }
        if (qz1.A0E || !qz1.A0D) {
            throw AnonymousClass001.A0P("Unexpected release.");
        }
        QK6 qk6 = qz1.A0B;
        C53524QMp c53524QMp = qk6.A02;
        c53524QMp.A00();
        qk6.A00.release();
        qk6.A01.A00();
        qk6.A03.A02();
        c53524QMp.A00 = null;
        AbstractC50864Ofz.A1J(qz1.A01);
        qz1.A04.release();
        qz1.A07.release();
        handler.getLooper().quit();
    }

    public static void A01(QZ1 qz1) {
        Handler handler = qz1.A05;
        if (AbstractC50863Ofy.A0x(handler) != Thread.currentThread()) {
            throw AnonymousClass001.A0P("Wrong thread.");
        }
        if (qz1.A0D || !qz1.A0C || qz1.A0E || qz1.A09 == null) {
            return;
        }
        if (qz1.A03 == 0 || qz1.A02 == 0) {
            Logging.m497w("SurfaceTextureHelper", "Texture size has not been set.");
            return;
        }
        qz1.A0E = true;
        qz1.A0C = false;
        synchronized (InterfaceC56097Rvm.A00) {
            qz1.A04.updateTexImage();
        }
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        SurfaceTexture surfaceTexture = qz1.A04;
        surfaceTexture.getTransformMatrix(fArrA1Y);
        long timestamp = surfaceTexture.getTimestamp();
        int i = qz1.A03;
        int i2 = qz1.A02;
        VideoFrame.TextureBuffer.Type type = VideoFrame.TextureBuffer.Type.OES;
        int i3 = qz1.A01;
        VideoFrame videoFrame = new VideoFrame(new C55152RbI(AbstractC165647oU.A0D(fArrA1Y), handler, qz1.A08, type, qz1.A0B, i, i2, i, i2, i3), qz1.A00, timestamp);
        qz1.A09.onFrame(videoFrame);
        videoFrame.release();
    }

    public void A02(final int i, final int i2) {
        if (i <= 0) {
            throw AbstractC10760Rg.A03("Texture width must be positive, but was ", i);
        }
        if (i2 <= 0) {
            throw AbstractC10760Rg.A03("Texture height must be positive, but was ", i2);
        }
        this.A04.setDefaultBufferSize(i, i2);
        this.A05.post(new Runnable() { // from class: X.RUQ
            public static final String __redex_internal_original_name = "SurfaceTextureHelper$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                QZ1 qz1 = this.A02;
                int i3 = i;
                int i4 = i2;
                qz1.A03 = i3;
                qz1.A02 = i4;
                QZ1.A01(qz1);
            }
        });
    }
}
