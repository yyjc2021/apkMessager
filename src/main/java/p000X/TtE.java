package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;

/* loaded from: classes11.dex */
public final class TtE implements Runnable {
    public static final String __redex_internal_original_name = "AudioComposerContentView$onTouchUp$1";
    public final /* synthetic */ AudioComposerContentView A00;

    public TtE(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        TEW tew = audioComposerContentView.A0G;
        if (tew == null) {
            throw AnonymousClass001.A0O();
        }
        VoiceClipKeyboardView voiceClipKeyboardView = tew.A00;
        C139016fC c139016fC = voiceClipKeyboardView.A0E;
        if (c139016fC == null) {
            str = "audioRecorderAsync";
        } else {
            FbUserSession fbUserSession = voiceClipKeyboardView.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                c139016fC.A08(fbUserSession);
                Handler handler = voiceClipKeyboardView.A00;
                if (handler == null) {
                    str = "handler";
                } else {
                    handler.removeCallbacks(voiceClipKeyboardView.A0F);
                    AudioComposerContentView audioComposerContentView2 = voiceClipKeyboardView.A05;
                    if (audioComposerContentView2 != null) {
                        audioComposerContentView2.A0E(0.0d);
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
