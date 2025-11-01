package p000X;

import android.os.Bundle;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;

/* renamed from: X.Cua, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27411Cua {
    public final void A00(InterfaceC875145m interfaceC875145m, PromptArgs promptArgs) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("prompt_title", promptArgs.A02);
        bundleA0G.putLong("prompt_expiration_in_ms", promptArgs.A00);
        bundleA0G.putString("prompt_id", promptArgs.A03);
        bundleA0G.putLong("thread_id", AbstractC22360AkL.A09(promptArgs.A01));
        bundleA0G.putBoolean("is_viewer_creator", promptArgs.A05);
        bundleA0G.putString("message_id", promptArgs.A04);
        bundleA0G.putBoolean("is_viewer_acting_as_page", promptArgs.A06);
        B5M b5m = new B5M();
        b5m.setArguments(bundleA0G);
        interfaceC875145m.DA6(b5m, C0RG.A0u, "PromptResponseFragment");
    }
}
