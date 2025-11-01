package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Spc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57509Spc {
    public static final boolean A00(ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0J(capabilities, threadKey);
        if (!capabilities.A00(72)) {
            if (capabilities.A00(27)) {
                if (ECJ.A1U(threadSummary) || ((threadKey.A1L() || threadKey.A1P()) && threadSummary != null && C2P5.A0G(threadSummary))) {
                }
            }
            return false;
        }
        return true;
    }
}
