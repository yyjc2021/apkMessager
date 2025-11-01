package com.facebook.messaging.capability.thread.plugins.core.threadviewheader;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.C34441dx;
import p000X.FiU;

/* loaded from: classes11.dex */
public abstract class ThreadViewHeaderCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, C34441dx c34441dx) {
        ImmutableList immutableList;
        C24750yX.A0I(c34441dx, threadSummary);
        if (ThreadKey.A0q(threadSummary.A0i) && (immutableList = threadSummary.A1B) != null && FiU.A00(immutableList)) {
            c34441dx.A00(37);
        }
    }
}
