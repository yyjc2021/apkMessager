package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;

/* loaded from: classes11.dex */
public final class TEW {
    public final /* synthetic */ VoiceClipKeyboardView A00;

    public TEW(VoiceClipKeyboardView voiceClipKeyboardView) {
        this.A00 = voiceClipKeyboardView;
    }

    public void A00() {
        String str;
        VoiceClipKeyboardView voiceClipKeyboardView = this.A00;
        C139016fC c139016fC = voiceClipKeyboardView.A0E;
        if (c139016fC == null) {
            str = "audioRecorderAsync";
        } else {
            FbUserSession fbUserSession = voiceClipKeyboardView.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                c139016fC.A07(fbUserSession);
                Handler handler = voiceClipKeyboardView.A00;
                if (handler == null) {
                    str = "handler";
                } else {
                    handler.removeCallbacks(voiceClipKeyboardView.A0F);
                    AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
                    if (audioComposerContentView != null) {
                        audioComposerContentView.A0E(0.0d);
                        return;
                    }
                    str = "audioComposerContentView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
