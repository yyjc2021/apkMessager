package com.facebook.messaging.capability.thread.plugins.core.reactions;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC165637oT;
import p000X.C1C7;
import p000X.C2MA;
import p000X.C34441dx;
import p000X.C5S5;
import p000X.Ff2;

/* loaded from: classes7.dex */
public abstract class ReactionsCapabilityComputation {
    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        AbstractC165637oT.A1P(c34441dx, threadSummary, fbUserSession);
        if (((Ff2) C1C7.A05(fbUserSession, 100165)).A00(threadSummary)) {
            if ((user == null || user.A02() == C2MA.NOT_BLOCKED) && (!C5S5.A00(user))) {
                c34441dx.A00(18);
            }
        }
    }
}
