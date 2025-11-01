package p000X;

import android.os.Handler;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;

/* loaded from: classes11.dex */
public final class TtF implements Runnable {
    public static final String __redex_internal_original_name = "VoiceClipKeyboardView$updateVolumeAmplitudeRunnable$1";
    public final /* synthetic */ VoiceClipKeyboardView A00;

    public TtF(VoiceClipKeyboardView voiceClipKeyboardView) {
        this.A00 = voiceClipKeyboardView;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        VoiceClipKeyboardView voiceClipKeyboardView = this.A00;
        AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
        if (audioComposerContentView == null || voiceClipKeyboardView.A00 == null) {
            return;
        }
        C139016fC c139016fC = voiceClipKeyboardView.A0E;
        if (c139016fC == null) {
            str = "audioRecorderAsync";
        } else {
            audioComposerContentView.A0E(c139016fC.A06());
            Handler handler = voiceClipKeyboardView.A00;
            if (handler != null) {
                handler.postDelayed(this, 50L);
                return;
            }
            str = "handler";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
