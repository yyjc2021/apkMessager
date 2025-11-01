package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CaN */
/* loaded from: classes6.dex */
public abstract class AbstractC26252CaN {
    public static final C23341B4m A00(C2ON c2on, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, Long l, boolean z) {
        C23341B4m c23341B4m = new C23341B4m();
        Bundle bundleA0G = C18N.A0G();
        if (threadKey != null) {
            bundleA0G.putParcelable("ai_ugc_immersive_preview_bot_id", new OpaqueParcelable(threadKey));
        }
        if (l != null) {
            bundleA0G.putLong("ai_ugc_immersive_activity_id", l.longValue());
        }
        AbstractC22364AkP.A0n(bundleA0G, c2on);
        if (enumC28021Bz != null && enumC28021Bz != EnumC28021Bz.A1r) {
            bundleA0G.putSerializable("ai_ugc_immersive_ai_thread_view_source", enumC28021Bz);
        }
        bundleA0G.putBoolean("arg_force_open_in_active_voice_mode", z);
        c23341B4m.setArguments(bundleA0G);
        return c23341B4m;
    }
}
