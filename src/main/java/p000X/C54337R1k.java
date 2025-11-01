package p000X;

import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.nio.ByteBuffer;

/* renamed from: X.R1k, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54337R1k implements InterfaceC55621Rlj {
    public final /* synthetic */ C53937QjI A00;

    public C54337R1k(C53937QjI c53937QjI) {
        this.A00 = c53937QjI;
    }

    @Override // p000X.InterfaceC55621Rlj
    public int C9Y(RJS rjs) {
        C53937QjI c53937QjI = this.A00;
        AudioPipelineImpl audioPipelineImpl = c53937QjI.A03;
        if (audioPipelineImpl == null) {
            c53937QjI.A0J.Bgo(new C51782P2n(AbstractC165597oP.A00(285)), AbstractC165597oP.A00(197), "AudioPipelineController", "", "high", "onInputBufferReady", AbstractC165607oQ.A06(c53937QjI));
        } else if (audioPipelineImpl.mIsManuallyProcessingGraph) {
            A5g a5g = audioPipelineImpl.mAudioRecorder;
            if (a5g != null) {
                a5g.A03(rjs);
            }
        } else {
            int iA00 = audioPipelineImpl.mBufferSizeInSamples * audioPipelineImpl.mPlatformNumChannels * A5R.A00(audioPipelineImpl.mPlatformSampleType);
            ByteBuffer byteBuffer = rjs.A02;
            if (byteBuffer.capacity() >= iA00) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                int iPullCaptureSinkQueue = audioPipelineImpl.pullCaptureSinkQueue(byteBuffer, iA00);
                if (iPullCaptureSinkQueue == 0) {
                    QPF qpf = audioPipelineImpl.mAudioOutputCallback;
                    if (qpf == null) {
                        return 0;
                    }
                    qpf.A00(rjs, audioPipelineImpl.mGraphSampleRate, audioPipelineImpl.mPlatformSampleType, audioPipelineImpl.mPlatformNumChannels, iA00, jElapsedRealtimeNanos, audioPipelineImpl.mLastAudioRecordTimestampNs);
                    return 0;
                }
                if (iPullCaptureSinkQueue != 20) {
                    C18960nH.A0N("AudioPipeline", "Error when pulling capture queue sink = %s", AbstractC52931Pvt.A00(iPullCaptureSinkQueue));
                }
            } else {
                C18960nH.A0E("AudioPipeline", "Error when filling capture buffer, not enough space in it");
            }
        }
        return 1;
    }
}
