package com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.notificationhandler;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass531;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes4.dex */
public final class MsgrQuicksnapReactionNotificationHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final void A00(MsgrQuicksnapReactionNotificationHandlerImpl msgrQuicksnapReactionNotificationHandlerImpl, String str) {
        for (StatusBarNotification statusBarNotification : ((AnonymousClass531) C273418w.A0D(msgrQuicksnapReactionNotificationHandlerImpl.A05)).A05()) {
            if (C24750yX.areEqual(statusBarNotification.getTag(), AbstractC10760Rg.A0Z("quicksnap_reaction_notification_", str))) {
                statusBarNotification.getTag();
                AnonymousClass531.A01(statusBarNotification, (AnonymousClass531) C273418w.A0D(msgrQuicksnapReactionNotificationHandlerImpl.A05));
            }
        }
    }
}
