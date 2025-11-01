package com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.markcommunityreadmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C34P;

/* loaded from: classes7.dex */
public final class MarkCommunityReadMenuItemImplementation {
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;

    public final void A00() {
        C34P c34p = (C34P) AbstractC29061Hl.A06(this.A01, 82760);
        ThreadKey threadKey = this.A02.A0i;
        if (threadKey != null) {
            long j = threadKey.A04;
            if (Long.valueOf(j) != null) {
                c34p.A00(j);
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }
}
