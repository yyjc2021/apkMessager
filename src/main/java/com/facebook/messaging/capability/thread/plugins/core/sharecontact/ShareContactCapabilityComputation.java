package com.facebook.messaging.capability.thread.plugins.core.sharecontact;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public final class ShareContactCapabilityComputation {
    public ThreadSummary A00;
    public User A01;
    public C34441dx A02;

    public final void A00() {
        User user;
        if (ThreadKey.A0q(this.A00.A0i) && (user = this.A01) != null && user.A0r.A00(73)) {
            this.A02.A00(84);
        }
    }
}
