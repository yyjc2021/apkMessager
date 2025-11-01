package p000X;

import android.content.Intent;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.share.model.ComposerAppAttribution;
import java.util.HashSet;

/* loaded from: classes7.dex */
public abstract class EN3 {
    public static final ComposerInitParams A00(Intent intent) {
        if (!intent.getBooleanExtra("show_composer", false)) {
            return null;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String stringExtra = intent.getStringExtra("composer_initial_text");
        boolean booleanExtra = intent.getBooleanExtra("composer_initial_text_by_m_dot_me", false);
        ComposerAppAttribution composerAppAttribution = (ComposerAppAttribution) intent.getParcelableExtra(AbstractC76793hO.A00(135));
        boolean booleanExtra2 = intent.getBooleanExtra("expand_composer", false);
        return new ComposerInitParams(null, composerAppAttribution, null, stringExtra, !intent.hasExtra("trigger") ? null : intent.getStringExtra("trigger"), hashSetA0x, false, false, false, false, false, intent.getBooleanExtra("add_delay_to_keyboard", false), booleanExtra2, intent.getBooleanExtra("composer_start_voice_recording", false), booleanExtra);
    }
}
