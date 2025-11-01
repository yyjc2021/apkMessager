package p000X;

import android.graphics.Matrix;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import org.webrtc.VideoFrame;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class AV1 implements Runnable {
    public static final String __redex_internal_original_name = "RsysScreenShareViewCoordMediaCaptureSink$onCapturedFrameTex$frameRunnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ AHX A03;
    public final /* synthetic */ float[] A04;

    public AV1(AHX ahx, float[] fArr, int i, int i2, int i3) {
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = fArr;
        this.A03 = ahx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A02;
        int i2 = this.A00;
        VideoFrame.TextureBuffer.Type type = VideoFrame.TextureBuffer.Type.OES;
        int i3 = this.A01;
        Matrix matrixA0D = AbstractC165647oU.A0D(this.A04);
        AHX ahx = this.A03;
        VideoFrame videoFrame = new VideoFrame(new C55152RbI(matrixA0D, ((SurfaceTextureHelper) ahx.A03.getValue()).handler, new AWD((Runnable) ahx.A02.getValue()), type, (QK6) ahx.A04.getValue(), i, i2, i, i2, i3), 0, 0L);
        RSVideoFrame rSVideoFrame = new RSVideoFrame(videoFrame, true, 1);
        C273418w.A0G(ahx.A01);
        ScreenShareApi screenShareApiA00 = C209909yl.A00();
        if (screenShareApiA00 != null) {
            screenShareApiA00.handleFrame(rSVideoFrame, false);
        }
        videoFrame.release();
    }
}
