package com.facebook.messaging.msys.pushnotifications.plugins.notifications.lifecycle;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class MsysPushNotificationHandlerPluginImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public MsysPushNotificationHandlerPluginImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68016);
    }
}
