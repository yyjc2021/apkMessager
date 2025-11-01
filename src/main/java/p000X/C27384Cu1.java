package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Cu1 */
/* loaded from: classes6.dex */
public final class C27384Cu1 {
    public final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(interfaceC875145m, 3);
        C75 c75 = new C75();
        Bundle bundleA0G = C18N.A0G();
        if (str != null) {
            bundleA0G.putString("UGCInsightsFragment.persona_id", str);
        }
        if (str2 != null) {
            bundleA0G.putString("UGCInsightsFragment.bot_name", str2);
        }
        if (threadKey != null) {
            AbstractC22363AkO.A0x(bundleA0G, threadKey, "UGCInsightsFragment.thread_key");
        }
        c75.setArguments(bundleA0G);
        interfaceC875145m.DA5(c75, C75.__redex_internal_original_name);
    }
}
