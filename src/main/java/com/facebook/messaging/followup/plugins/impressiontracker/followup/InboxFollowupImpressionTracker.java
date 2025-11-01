package com.facebook.messaging.followup.plugins.impressiontracker.followup;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class InboxFollowupImpressionTracker {
    public final FbUserSession A00;
    public final Context A01;

    public InboxFollowupImpressionTracker(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A00 = fbUserSession;
    }
}
