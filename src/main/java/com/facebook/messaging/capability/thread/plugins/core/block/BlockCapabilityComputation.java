package com.facebook.messaging.capability.thread.plugins.core.block;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC33059FjG;
import p000X.C273418w;
import p000X.C34441dx;
import p000X.Fh6;

/* loaded from: classes7.dex */
public final class BlockCapabilityComputation {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadSummary A02;
    public User A03;
    public C34441dx A04;

    public final void A00() {
        ThreadSummary threadSummary = this.A02;
        if (!threadSummary.A0i.A1O()) {
            User user = this.A03;
            if (user == null || !((Fh6) C273418w.A0D(this.A01)).A01(this.A00, user)) {
                return;
            }
        } else if (AbstractC33059FjG.A00(threadSummary)) {
            return;
        }
        this.A04.A00(10);
    }
}
