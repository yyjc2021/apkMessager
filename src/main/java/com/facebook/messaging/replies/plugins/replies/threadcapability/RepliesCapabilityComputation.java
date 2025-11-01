package com.facebook.messaging.replies.plugins.replies.threadcapability;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC209759yW;
import p000X.C182648ig;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34441dx;
import p000X.C5S5;

/* loaded from: classes5.dex */
public final class RepliesCapabilityComputation {
    public final C273418w A00;
    public final FbUserSession A01;

    public RepliesCapabilityComputation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273318u.A00(67775);
    }

    public final void A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C24750yX.A0I(c34441dx, threadSummary);
        if (!(!((C182648ig) C273418w.A0D(this.A00)).A01(threadSummary, user)) || !(!C5S5.A00(user)) || threadSummary.A2L || AbstractC209759yW.A00(this.A01, threadSummary)) {
            return;
        }
        c34441dx.A00(42);
    }
}
