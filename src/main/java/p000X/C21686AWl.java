package p000X;

import android.media.AudioManager;
import java.util.TimerTask;
import org.webrtc.voiceengine.WebRtcAudioManager;

/* renamed from: X.AWl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21686AWl extends TimerTask {
    public static final String __redex_internal_original_name = "WebRtcAudioManager$VolumeLogger$LogVolumeTask";
    public final int A00;
    public final int A01;
    public final /* synthetic */ C8UU A02;

    public C21686AWl(C8UU c8uu, int i, int i2) {
        this.A02 = c8uu;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        StringBuilder sbA0k;
        int i;
        AudioManager audioManager = this.A02.A01;
        int mode = audioManager.getMode();
        if (mode == 1) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("STREAM_RING stream volume: ");
            sbA0k.append(audioManager.getStreamVolume(2));
            sbA0k.append(" (max=");
            i = this.A00;
        } else {
            if (mode != 3) {
                return;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("VOICE_CALL stream volume: ");
            sbA0k.append(audioManager.getStreamVolume(0));
            sbA0k.append(" (max=");
            i = this.A01;
        }
        sbA0k.append(i);
        AbstractC165627oS.A1T(")", WebRtcAudioManager.TAG, sbA0k);
    }
}
