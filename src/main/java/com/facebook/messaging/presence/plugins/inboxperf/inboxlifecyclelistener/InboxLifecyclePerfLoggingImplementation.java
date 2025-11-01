package com.facebook.messaging.presence.plugins.inboxperf.inboxlifecyclelistener;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class InboxLifecyclePerfLoggingImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    public InboxLifecyclePerfLoggingImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(67933);
    }
}
