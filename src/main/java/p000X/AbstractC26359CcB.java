package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.CcB */
/* loaded from: classes6.dex */
public abstract class AbstractC26359CcB {
    public static final void A00(InterfaceC875145m interfaceC875145m, ThreadSummary threadSummary, long j, boolean z) {
        C24750yX.A0G(interfaceC875145m, 0);
        C23344B4p c23344B4p = new C23344B4p();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("user_flow_id", j);
        bundleA0G.putBoolean("is_group_thread", z);
        bundleA0G.putParcelable("thread_summary", AbstractC08260Ek.A00(threadSummary));
        c23344B4p.setArguments(bundleA0G);
        AbstractC22352AkD.A18(c23344B4p, interfaceC875145m, C23344B4p.__redex_internal_original_name);
    }
}
