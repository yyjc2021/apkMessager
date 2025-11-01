package org.webrtc.audio;

import android.media.AudioManager;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Timer;
import java.util.TimerTask;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class VolumeLogger {
    public static final String TAG = "VolumeLogger";
    public static final String THREAD_NAME = "WebRtcVolumeLevelLoggerThread";
    public static final int TIMER_PERIOD_IN_SECONDS = 30;
    public final AudioManager audioManager;
    public Timer timer;

    public class LogVolumeTask extends TimerTask {
        public final int maxRingVolume;
        public final int maxVoiceCallVolume;

        public LogVolumeTask(int i, int i2) {
            this.maxRingVolume = i;
            this.maxVoiceCallVolume = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            StringBuilder sbA0k;
            int i;
            int mode = VolumeLogger.this.audioManager.getMode();
            if (mode == 1) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("STREAM_RING stream volume: ");
                sbA0k.append(VolumeLogger.this.audioManager.getStreamVolume(2));
                sbA0k.append(" (max=");
                i = this.maxRingVolume;
            } else {
                if (mode != 3) {
                    return;
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("VOICE_CALL stream volume: ");
                sbA0k.append(VolumeLogger.this.audioManager.getStreamVolume(0));
                sbA0k.append(" (max=");
                i = this.maxVoiceCallVolume;
            }
            sbA0k.append(i);
            AbstractC165627oS.A1T(")", VolumeLogger.TAG, sbA0k);
        }
    }

    public VolumeLogger(AudioManager audioManager) {
        this.audioManager = audioManager;
    }

    public void start() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("start", WebRtcAudioUtils.getThreadInfo()));
        if (this.timer == null) {
            Logging.m493d(TAG, AbstractC10760Rg.A0Z("audio mode is: ", WebRtcAudioUtils.modeToString(this.audioManager.getMode())));
            Timer timer = new Timer(THREAD_NAME);
            this.timer = timer;
            timer.schedule(new LogVolumeTask(this.audioManager.getStreamMaxVolume(2), this.audioManager.getStreamMaxVolume(0)), 0L, LocationComponentOptions.STALE_STATE_DELAY_MS);
        }
    }

    public void stop() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("stop", WebRtcAudioUtils.getThreadInfo()));
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
    }
}
