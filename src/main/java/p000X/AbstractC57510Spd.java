package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Spd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57510Spd {
    public static final boolean A00(ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 1);
        C271918d c271918dA00 = C271918d.A00(82032);
        if (threadSummary == null) {
            return false;
        }
        c271918dA00.get();
        return capabilities.A00(28);
    }
}
