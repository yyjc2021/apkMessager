package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Flc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33200Flc {
    public static final boolean A00(ThreadSummary threadSummary, User user, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 1);
        if (threadSummary != null) {
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            if ((!threadKeyA0b.A12() || (!ECJ.A1J() && (user == null || !user.A07))) && capabilities.A00(11) && threadKeyA0b.A15()) {
                return true;
            }
        }
        return false;
    }
}
