package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.capability.thread.plugins.core.block.BlockCapabilityComputation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class FiP {
    public static BlockCapabilityComputation A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        AbstractC93764aE.A0k(1, context, threadSummary, c34441dx);
        C24750yX.A0G(fbUserSession, 5);
        BlockCapabilityComputation blockCapabilityComputation = new BlockCapabilityComputation();
        blockCapabilityComputation.A03 = user;
        blockCapabilityComputation.A02 = threadSummary;
        blockCapabilityComputation.A04 = c34441dx;
        blockCapabilityComputation.A00 = fbUserSession;
        blockCapabilityComputation.A01 = C273318u.A01(context, 100127);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return blockCapabilityComputation;
    }
}
