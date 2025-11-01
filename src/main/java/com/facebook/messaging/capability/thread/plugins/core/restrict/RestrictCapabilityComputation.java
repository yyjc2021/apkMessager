package com.facebook.messaging.capability.thread.plugins.core.restrict;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC272018e;
import p000X.C02M;
import p000X.C18P;
import p000X.C34152G9p;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class RestrictCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C18P.A1I(threadSummary, c34441dx);
        C02M.A05("RestrictCapabilityComputation.compute", 692726118);
        try {
            if (((C34152G9p) AbstractC272018e.A05(98352)).A00(threadSummary, user)) {
                c34441dx.A00(85);
            }
            C02M.A00(-867717069);
        } catch (Throwable th) {
            C02M.A00(-257708817);
            throw th;
        }
    }
}
