package p000X;

import android.os.Bundle;
import com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting.InThreadEditingAiBotOptionsBottomSheetFragment;

/* renamed from: X.CaU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26259CaU {
    public static final void A00(C0X0 c0x0, String str, boolean z, boolean z2) {
        C24750yX.A0G(c0x0, 0);
        InThreadEditingAiBotOptionsBottomSheetFragment inThreadEditingAiBotOptionsBottomSheetFragment = new InThreadEditingAiBotOptionsBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        if (str != null && !AbstractC18130li.A0Q(str)) {
            bundleA0G.putString("InThreadEditingAiBotOptionsBottomSheetFragment.persona_id", str);
        }
        bundleA0G.putBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.is_first_bot_message", z);
        bundleA0G.putBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.should_focus_cursor", z2);
        inThreadEditingAiBotOptionsBottomSheetFragment.setArguments(bundleA0G);
        inThreadEditingAiBotOptionsBottomSheetFragment.A0x(c0x0, "InThreadEditingAiBotOptionsBottomSheetFragment");
    }
}
