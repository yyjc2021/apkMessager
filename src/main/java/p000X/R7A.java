package p000X;

import android.media.MediaCodec;
import android.os.Handler;
import com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R7A implements InterfaceC55865RrJ {
    public final /* synthetic */ VideoOnlyRecorder A00;

    public R7A(VideoOnlyRecorder videoOnlyRecorder) {
        this.A00 = videoOnlyRecorder;
    }

    @Override // p000X.InterfaceC55865RrJ
    public void BzC(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        VideoOnlyRecorder videoOnlyRecorder = this.A00;
        if (videoOnlyRecorder.A0E) {
            try {
                C209449xa c209449xa = videoOnlyRecorder.A05;
                if (c209449xa == null) {
                    throw AnonymousClass001.A0P("muxer is not ready");
                }
                c209449xa.A01(bufferInfo, byteBuffer);
                if (videoOnlyRecorder.A0D < 0 || bufferInfo.presentationTimeUs < videoOnlyRecorder.A0D) {
                    return;
                }
                videoOnlyRecorder.A0B.release();
            } catch (IOException | InterruptedException e) {
                C3L(e, null);
            }
        }
    }

    @Override // p000X.InterfaceC55865RrJ
    public void BzL() {
    }

    @Override // p000X.InterfaceC55865RrJ
    public void C3L(Exception exc, Map map) {
        VideoOnlyRecorder videoOnlyRecorder = this.A00;
        InterfaceC22086AfT interfaceC22086AfT = videoOnlyRecorder.A04;
        Handler handler = videoOnlyRecorder.A01;
        videoOnlyRecorder.A0B.release();
        QSe.A01(handler, interfaceC22086AfT, exc);
    }
}
