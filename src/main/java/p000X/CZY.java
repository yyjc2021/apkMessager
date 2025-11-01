package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class CZY {
    public static final C23224AzI A00(Boolean bool, Boolean bool2, Long l, Function0 function0) {
        Map mapA0D = C05A.A0D(C18N.A17("creation_enabled", bool), C18N.A17("ig_ai_home_entry_point", null), C18N.A17("ig_show_nux_callback", null), C18N.A17("is_tab_experience", null), C18N.A17("logging_callback", null), C18N.A17("msg_ai_agent_entry_point", l), C18N.A17("msg_left_nav_callback", function0 != null ? new C36871Heg(new C28925Dj0(function0, 1)) : null), C18N.A17("msg_message_send_entry_point", null), C18N.A17("msg_show_bloks_header", bool2), C18N.A17("video_call_enabled", null));
        C23224AzI c23224AzI = new C23224AzI();
        c23224AzI.A02.putAll(mapA0D);
        c23224AzI.A00 = AbstractC93734aB.A1D(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23224AzI;
    }
}
