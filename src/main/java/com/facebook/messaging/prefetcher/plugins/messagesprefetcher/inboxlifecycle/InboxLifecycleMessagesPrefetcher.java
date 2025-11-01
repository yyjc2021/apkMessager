package com.facebook.messaging.prefetcher.plugins.messagesprefetcher.inboxlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class InboxLifecycleMessagesPrefetcher {
    public final FbUserSession A00;
    public final Context A01;

    public InboxLifecycleMessagesPrefetcher(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A00 = fbUserSession;
    }
}
