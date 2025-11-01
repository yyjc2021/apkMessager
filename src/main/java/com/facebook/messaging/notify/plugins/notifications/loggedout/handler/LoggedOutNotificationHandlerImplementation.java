package com.facebook.messaging.notify.plugins.notifications.loggedout.handler;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.io.IOException;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass531;
import p000X.C100474md;
import p000X.C126535xZ;
import p000X.C126775xz;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C4MI;
import p000X.C5JQ;
import p000X.C5V0;

/* loaded from: classes4.dex */
public final class LoggedOutNotificationHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(Context context, FbUserSession fbUserSession, LoggedOutNotificationHandlerImplementation loggedOutNotificationHandlerImplementation, MessagingNotification messagingNotification, String str, String str2, String str3) throws IOException {
        C273418w.A0G(loggedOutNotificationHandlerImplementation.A02);
        Intent intentA0D = AbstractC93734aB.A0D(AbstractC93734aB.A0G("fb-messenger://threads"));
        intentA0D.putExtra("from_notification", true);
        C126775xz c126775xz = (C126775xz) C273318u.A05(context, 100516);
        PendingIntent pendingIntentA05 = c126775xz.A05(intentA0D, messagingNotification, 10004);
        PendingIntent pendingIntentA0D = c126775xz.A0D(messagingNotification, null, 10004);
        C5V0 c5v0A02 = ((C100474md) C273318u.A05(context, 67056)).A02(context, fbUserSession, messagingNotification, 10004);
        c5v0A02.A0K(str);
        c5v0A02.A0J(str2);
        c5v0A02.A0L(str3);
        c5v0A02.A0A(pendingIntentA05);
        c5v0A02.A0B(pendingIntentA0D);
        c5v0A02.A0M(true);
        ((C126535xZ) C273418w.A0D(loggedOutNotificationHandlerImplementation.A03)).A00(c5v0A02, fbUserSession, null, new C4MI(), null);
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) C273318u.A05(context, 67054);
        Notification notificationA06 = c5v0A02.A06();
        C24750yX.A0C(notificationA06);
        AnonymousClass531.A00(notificationA06, anonymousClass531, messagingNotification, null, 10004);
        messagingNotification.A00 = true;
        C5JQ.A00(fbUserSession, loggedOutNotificationHandlerImplementation.A04, messagingNotification);
    }
}
