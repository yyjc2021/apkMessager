package p000X;

import com.facebook.messaging.capability.thread.plugins.core.sharecontact.ShareContactCapabilityComputation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Soo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57500Soo {
    public static ShareContactCapabilityComputation A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C18P.A1J(c34441dx, threadSummary);
        ShareContactCapabilityComputation shareContactCapabilityComputation = new ShareContactCapabilityComputation();
        shareContactCapabilityComputation.A02 = c34441dx;
        shareContactCapabilityComputation.A01 = user;
        shareContactCapabilityComputation.A00 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return shareContactCapabilityComputation;
    }
}
