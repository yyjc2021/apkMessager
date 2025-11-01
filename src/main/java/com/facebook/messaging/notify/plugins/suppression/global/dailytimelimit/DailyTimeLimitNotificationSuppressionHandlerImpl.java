package com.facebook.messaging.notify.plugins.suppression.global.dailytimelimit;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class DailyTimeLimitNotificationSuppressionHandlerImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final MessagingNotification A02;
    public final C1ZI A03;

    public DailyTimeLimitNotificationSuppressionHandlerImpl(FbUserSession fbUserSession, MessagingNotification messagingNotification, C1ZI c1zi) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(messagingNotification, 2);
        C24750yX.A0G(c1zi, 3);
        this.A00 = fbUserSession;
        this.A02 = messagingNotification;
        this.A03 = c1zi;
        this.A01 = C273518x.A00(82986);
    }
}
