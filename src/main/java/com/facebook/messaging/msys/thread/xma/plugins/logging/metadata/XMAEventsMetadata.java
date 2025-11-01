package com.facebook.messaging.msys.thread.xma.plugins.logging.metadata;

import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C6DJ;

/* loaded from: classes4.dex */
public final class XMAEventsMetadata {
    public final C6DJ A00;
    public final FbUserSession A01;

    public XMAEventsMetadata(FbUserSession fbUserSession, C6DJ c6dj) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c6dj, 2);
        this.A01 = fbUserSession;
        this.A00 = c6dj;
    }
}
