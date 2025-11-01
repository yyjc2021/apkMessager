package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CaO */
/* loaded from: classes6.dex */
public abstract class AbstractC26253CaO {
    public static final B6C A00(C2ON c2on, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, Long l, boolean z) {
        C24750yX.A0G(threadKey, 1);
        B6C b6c = new B6C();
        b6c.setArguments(AbstractC22361AkM.A05("arg_immersive_thread_view_source", enumC28021Bz, C18N.A17("arg_thread_identifier", new AiThreadIdentifier(threadKey, l)), C18N.A17("arg_entry_point", c2on.name()), AbstractC22357AkI.A13("arg_force_open_in_active_voice_mode", z)));
        return b6c;
    }
}
