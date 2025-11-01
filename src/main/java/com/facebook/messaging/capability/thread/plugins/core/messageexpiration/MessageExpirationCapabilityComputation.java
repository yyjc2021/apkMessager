package com.facebook.messaging.capability.thread.plugins.core.messageexpiration;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C24750yX;
import p000X.C2MA;
import p000X.C2P5;
import p000X.C34441dx;
import p000X.C5S5;

/* loaded from: classes11.dex */
public abstract class MessageExpirationCapabilityComputation {
    public static final void A00(Context context, ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        boolean zA00;
        Capabilities capabilities;
        C24750yX.A0I(context, threadSummary);
        C24750yX.A0G(c34441dx, 3);
        boolean z = false;
        if (user == null || (capabilities = user.A0r) == null) {
            zA00 = false;
            if (user != null) {
            }
            boolean zA01 = C5S5.A00.A01(threadSummary, user);
            if (ThreadKey.A0Y(threadSummary.A0i) || zA00 || C2P5.A0G(threadSummary) || z || zA01) {
                return;
            }
            c34441dx.A00(76);
            return;
        }
        zA00 = capabilities.A00(64);
        if (user.A02() != C2MA.NOT_BLOCKED) {
            z = true;
        }
        boolean zA012 = C5S5.A00.A01(threadSummary, user);
        if (ThreadKey.A0Y(threadSummary.A0i)) {
        }
    }
}
