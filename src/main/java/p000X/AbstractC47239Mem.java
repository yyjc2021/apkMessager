package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Mem, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47239Mem {
    public static final boolean A00(ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        return (threadSummary == null || !C2TH.A04(threadSummary)) ? capabilities.A00(16) : capabilities.A00(16) && threadSummary.A1B.size() > 1;
    }
}
