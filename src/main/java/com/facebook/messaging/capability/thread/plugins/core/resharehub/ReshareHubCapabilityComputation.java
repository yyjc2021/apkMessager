package com.facebook.messaging.capability.thread.plugins.core.resharehub;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C24750yX;
import p000X.C34441dx;
import p000X.EnumC28011By;

/* loaded from: classes11.dex */
public abstract class ReshareHubCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, C34441dx c34441dx) {
        EnumC28011By enumC28011By;
        C24750yX.A0I(threadSummary, c34441dx);
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0q(threadKey) || ThreadKey.A0o(threadKey) || !(!ThreadKey.A0m(threadKey) || (enumC28011By = threadSummary.A0c) == null || enumC28011By == EnumC28011By.A0E)) {
            c34441dx.A00(138);
        }
    }
}
