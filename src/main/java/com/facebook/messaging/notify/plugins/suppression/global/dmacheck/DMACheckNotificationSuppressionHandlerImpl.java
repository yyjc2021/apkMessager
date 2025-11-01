package com.facebook.messaging.notify.plugins.suppression.global.dmacheck;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class DMACheckNotificationSuppressionHandlerImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final MessagingNotification A03;
    public final Context A04;

    public DMACheckNotificationSuppressionHandlerImpl(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(messagingNotification, 3);
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A03 = messagingNotification;
        this.A02 = C273518x.A00(82986);
        this.A01 = C273318u.A00(100496);
    }
}
