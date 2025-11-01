package com.facebook.messaging.notify.plugins.suppression.global.channeloff;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class NotificationChannelOffSuppressionHandlerImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final MessagingNotification A06;
    public final C1ZI A07;
    public final Context A08;

    public NotificationChannelOffSuppressionHandlerImpl(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, C1ZI c1zi) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(messagingNotification, 3);
        C24750yX.A0G(c1zi, 4);
        this.A08 = context;
        this.A00 = fbUserSession;
        this.A06 = messagingNotification;
        this.A07 = c1zi;
        this.A02 = C273518x.A00(82986);
        this.A01 = C273518x.A00(68123);
        this.A05 = C273318u.A01(context, 16689);
        this.A03 = C273318u.A00(82985);
        this.A04 = C273518x.A00(68117);
    }
}
