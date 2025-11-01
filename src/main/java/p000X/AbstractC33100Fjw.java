package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fjw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33100Fjw {
    public static final boolean A00(ThreadSummary threadSummary, Capabilities capabilities) {
        C18P.A1I(capabilities, threadSummary);
        if (capabilities.A00(27)) {
            return (ECJ.A1U(threadSummary) || !threadSummary.A2W || threadSummary.A0c == EnumC28011By.A09) ? false : true;
        }
        return false;
    }
}
