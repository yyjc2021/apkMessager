package com.facebook.messaging.capability.thread.plugins.core.splitmultisend;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C1CR;
import p000X.C24750yX;
import p000X.C34441dx;
import p000X.FiU;

/* loaded from: classes7.dex */
public abstract class SplitMultiSendCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C18P.A1I(threadSummary, c34441dx);
        if (user == null) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            if (!FiU.A00(immutableList)) {
                return;
            }
        } else if (user.A0X != C1CR.A05) {
            return;
        }
        c34441dx.A00(40);
    }
}
