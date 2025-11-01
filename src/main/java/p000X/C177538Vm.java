package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8Vm */
/* loaded from: classes5.dex */
public final class C177538Vm {
    public final C273418w A00 = C273518x.A00(68537);

    public static final boolean A00(C177538Vm c177538Vm, ThreadSummary threadSummary, Capabilities capabilities) {
        if (capabilities == null || !capabilities.A00(139)) {
            return false;
        }
        C273418w.A0G(c177538Vm.A00);
        return !C1281061o.A01(threadSummary != null ? threadSummary.A0i : null);
    }
}
