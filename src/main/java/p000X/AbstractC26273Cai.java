package p000X;

import android.os.Bundle;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cai */
/* loaded from: classes6.dex */
public abstract class AbstractC26273Cai {
    public static final void A00(C0X0 c0x0, C2ON c2on, InterfaceC875145m interfaceC875145m, AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment, CKV ckv, ThreadKey threadKey, Integer num, String str, Function0 function0, Function0 function02, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(num, 6);
        if (c0x0.A0a("AiBotNuxBottomsheetFragment") == null) {
            aiBotNuxBottomsheetFragment.A07 = function0;
            aiBotNuxBottomsheetFragment.A08 = function02;
            aiBotNuxBottomsheetFragment.A00 = interfaceC875145m;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("AiBotNuxFragment.finish_activity_on_picker_close", z);
            bundleA0G.putBoolean("AiBotNuxFragment.skip_bot_picker", z3);
            bundleA0G.putSerializable("AiBotNuxBottomsheetFragment.query_surface", ckv);
            if (c2on != null) {
                bundleA0G.putSerializable("AiBotNuxBottomsheetFragment.entry_point", c2on);
            }
            if (threadKey != null) {
                bundleA0G.putParcelable("AiBotNuxBottomsheetFragment.thread_key", threadKey);
            }
            bundleA0G.putString("AiBotNuxBottomsheetFragment.nux_type", str);
            bundleA0G.putInt("AiBotNuxBottomsheetFragment.nux_region", AbstractC27680Czp.A00(num));
            bundleA0G.putBoolean("AiBotNuxBottomsheetFragment.is_blocking", z2);
            aiBotNuxBottomsheetFragment.setArguments(bundleA0G);
            C0A7 c0a7 = new C0A7(c0x0);
            c0a7.A0R(aiBotNuxBottomsheetFragment, "AiBotNuxBottomsheetFragment");
            c0a7.A07();
        }
    }
}
