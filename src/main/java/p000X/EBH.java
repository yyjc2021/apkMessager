package p000X;

import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public interface EBH {
    @NeverInline
    static void A00(EBH ebh) {
        ebh.ARc(new AiVoiceSessionStatusUpdateEvent(true, false));
    }

    void ARc(ComposerEvent composerEvent);
}
