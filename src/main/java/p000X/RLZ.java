package p000X;

import android.media.AudioDeviceCallback;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import com.facebook.jni.HybridData;

/* loaded from: classes10.dex */
public final class RLZ implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$14";
    public final /* synthetic */ C53937QjI A00;

    public RLZ(C53937QjI c53937QjI) {
        this.A00 = c53937QjI;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53937QjI c53937QjI = this.A00;
        synchronized (c53937QjI) {
            A16 a16 = c53937QjI.A0G;
            C8EJ c8ej = a16.A05;
            c8ej.A01("dAS");
            InterfaceC56158Rwx interfaceC56158Rwx = c53937QjI.A0J;
            interfaceC56158Rwx.BfD("audio_pipeline_destroying", "AudioPipelineController", null, AbstractC165607oQ.A06(c53937QjI));
            C52783PtJ c52783PtJ = c53937QjI.A04;
            if (c52783PtJ != null) {
                c52783PtJ.A00();
                c53937QjI.A04 = null;
            }
            QPF qpf = c53937QjI.A0E;
            qpf.A00 = null;
            qpf.A01 = null;
            C54119Qpg c54119Qpg = c53937QjI.A0F;
            c54119Qpg.A00 = null;
            c54119Qpg.A02 = null;
            c54119Qpg.A01 = null;
            C125335vC c125335vC = c53937QjI.A00;
            if (c125335vC != null) {
                c53937QjI.A0H.A00(c125335vC);
                c53937QjI.A00 = null;
            }
            c53937QjI.A00 = null;
            c53937QjI.A0N = null;
            AudioPipelineImpl audioPipelineImpl = c53937QjI.A03;
            if (audioPipelineImpl != null) {
                if (audioPipelineImpl.mDestructed.compareAndSet(false, true)) {
                    A5g a5g = audioPipelineImpl.mAudioRecorder;
                    if (a5g != null) {
                        a5g.A06(AudioPipelineImpl.sEmptyStateCallback, audioPipelineImpl.mAudioPipelineHandler);
                        audioPipelineImpl.mAudioRecorder = null;
                    }
                    audioPipelineImpl.stopPlatformOutput();
                    HybridData hybridData = audioPipelineImpl.mHybridData;
                    if (hybridData != null) {
                        hybridData.resetNative();
                        audioPipelineImpl.mHybridData = null;
                    }
                    audioPipelineImpl.mAudioRecorderCallback = null;
                    audioPipelineImpl.mAudioOutputCallback = null;
                }
                c53937QjI.A03 = null;
            }
            if (c53937QjI.A01 != null) {
                c53937QjI.A01 = null;
            }
            if (c53937QjI.A02 != null) {
                c53937QjI.A02 = null;
            }
            Object obj = c53937QjI.A05;
            if (obj != null) {
                c53937QjI.A08.unregisterAudioDeviceCallback((AudioDeviceCallback) obj);
            }
            c53937QjI.A06 = false;
            c8ej.A01("dAE");
            C8E9.A01(c53937QjI.A09, false, true);
            interfaceC56158Rwx.BfD("audio_pipeline_destroyed", "AudioPipelineController", A16.A00(c53937QjI.A08, a16, c53937QjI.A03), AbstractC165607oQ.A06(c53937QjI));
        }
    }
}
