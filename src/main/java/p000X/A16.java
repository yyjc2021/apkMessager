package p000X;

import android.media.AudioManager;
import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class A16 {
    public long A00;
    public long A01;
    public boolean A04;
    public Integer A03 = null;
    public Integer A02 = null;
    public final C8EJ A05 = new C8EJ();

    public static HashMap A00(AudioManager audioManager, A16 a16, AudioPipelineImpl audioPipelineImpl) {
        String strA00;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = new HashMap(6);
        if (audioPipelineImpl != null) {
            map.put("AP_Hash", String.valueOf(audioPipelineImpl.hashCode()));
        }
        Integer num = a16.A03;
        if (num != null) {
            map.put("AP_AudioMixModeRec", String.format(null, "%d_%d_ms", num, Long.valueOf(jElapsedRealtime - a16.A01)));
        }
        Integer num2 = a16.A02;
        if (num2 != null) {
            map.put("AP_AudioDeviceChanged", String.format(null, "%d_%d_%d_ms", Integer.valueOf(a16.A04 ? 1 : 0), num2, Long.valueOf(jElapsedRealtime - a16.A00)));
        }
        String property = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property != null) {
            map.put("AP_OutputFramesPerBuffer", property);
        }
        String property2 = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (property2 != null) {
            map.put("AP_OutputSampleRate", property2);
        }
        map.put("AP_AMMode", String.valueOf(audioManager.getMode()));
        if (audioPipelineImpl != null) {
            String debugInfo = audioPipelineImpl.getDebugInfo();
            if (!debugInfo.isEmpty()) {
                map.put("AP_FBADebugInfo", debugInfo);
            }
            A5g a5g = audioPipelineImpl.mAudioRecorder;
            if (a5g != null && (strA00 = a5g.A0B.A00()) != null) {
                map.put("AP_FBACalls", strA00);
            }
        }
        String strA002 = a16.A05.A00();
        if (strA002 != null) {
            map.put("AP_CallsSinceSnapshot", strA002);
        }
        return map;
    }
}
