package com.facebook.messaging.capability.thread.plugins.core.searchmedia;

import com.facebook.user.model.User;
import p000X.C24750yX;
import p000X.C2MA;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class SearchMediaCapabilityComputation {
    public static final void A00(User user, C34441dx c34441dx) {
        C24750yX.A0G(c34441dx, 1);
        if (user == null || user.A02() == C2MA.NOT_BLOCKED) {
            c34441dx.A00(15);
        }
    }
}
