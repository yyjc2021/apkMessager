package com.facebook.messenger.mcp.sessionedcontext;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class MessengerSessionedMCPContext {
    public final Context application;
    public final FbUserSession fbUserSession;

    public MessengerSessionedMCPContext(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.fbUserSession = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.application = contextA00;
    }
}
