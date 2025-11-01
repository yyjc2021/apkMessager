package com.facebook.messaging.capability.thread.plugins.core.threaddetails;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC93754aD;
import p000X.C2MO;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class ThreadDetailsCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        AbstractC93754aD.A1K(threadSummary, c34441dx);
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey) || ThreadKey.A0v(threadKey) || !(!ThreadKey.A0q(threadKey) || threadSummary.Adv() == C2MO.A0A || user == null || user.A1k || user.A1s)) {
            c34441dx.A00(23);
        }
    }
}
