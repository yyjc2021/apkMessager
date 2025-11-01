package com.facebook.messaging.graph.plugins.contextlines.qpl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C182528iT;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class ThreadContextLinesLoggingImplementation {
    public C182528iT A00;
    public final FbUserSession A01;
    public final Context A02;

    public ThreadContextLinesLoggingImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A01 = fbUserSession;
    }
}
