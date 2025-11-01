package com.facebook.messaging.capability.thread.plugins.core.novi;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC93764aE;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class CalibraCapabilityComputation {
    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, C34441dx c34441dx) {
        AbstractC93764aE.A13(c34441dx, threadSummary, fbUserSession);
        if (C18N.A1X(C1CO.A08(), 36314249135464626L)) {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            if (ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || threadKey.A1X()) {
                return;
            }
            c34441dx.A00(12);
        }
    }
}
