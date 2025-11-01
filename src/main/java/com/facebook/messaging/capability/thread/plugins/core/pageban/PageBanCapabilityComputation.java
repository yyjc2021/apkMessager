package com.facebook.messaging.capability.thread.plugins.core.pageban;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.C137956dC;
import p000X.C18Q;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class PageBanCapabilityComputation {
    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, C34441dx c34441dx) {
        C18Q.A0W(c34441dx, threadSummary, fbUserSession);
        AbstractC272018e.A05(49370);
        if (C137956dC.A00(fbUserSession, threadSummary)) {
            c34441dx.A00(53);
        }
    }
}
