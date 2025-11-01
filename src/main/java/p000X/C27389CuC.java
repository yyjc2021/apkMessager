package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CuC */
/* loaded from: classes6.dex */
public final class C27389CuC {
    public final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey, Long l, Long l2) {
        C24750yX.A0I(interfaceC875145m, threadKey);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("THREAD_KEY", threadKey);
        if (l != null) {
            AbstractC22353AkE.A19(bundleA0G, l, "community_id");
        }
        if (l2 != null) {
            AbstractC22353AkE.A19(bundleA0G, l2, "group_id");
        }
        C23334B4e c23334B4e = new C23334B4e();
        c23334B4e.setArguments(bundleA0G);
        interfaceC875145m.DA5(c23334B4e, C23334B4e.__redex_internal_original_name);
    }
}
