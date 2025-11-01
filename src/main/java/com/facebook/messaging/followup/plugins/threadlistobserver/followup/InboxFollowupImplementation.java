package com.facebook.messaging.followup.plugins.threadlistobserver.followup;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class InboxFollowupImplementation {
    public ImmutableList A00;
    public final Context A01;
    public final FbUserSession A02;

    public InboxFollowupImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
    }
}
