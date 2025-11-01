package com.facebook.messaging.communitymessaging.plugins.notify.communityrequesttojoin.handler;

import android.app.PendingIntent;
import android.content.Intent;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatJoinRequestAddedNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C126775xz;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C5XY;
import p000X.ECE;
import p000X.GBE;

/* loaded from: classes4.dex */
public final class JoinRequestAddedNotificationHandlerImplementation {
    public GBE A00;
    public C126775xz A01;
    public final C273418w A03 = C273518x.A00(83061);
    public final C273418w A02 = AbstractC93734aB.A0a();

    public static final PendingIntent A00(MessengerCommunityChatJoinRequestAddedNotification messengerCommunityChatJoinRequestAddedNotification, JoinRequestAddedNotificationHandlerImplementation joinRequestAddedNotificationHandlerImplementation, ThreadKey threadKey, String str, String str2, String str3, HashMap map, int i, boolean z) {
        C126775xz c126775xz = joinRequestAddedNotificationHandlerImplementation.A01;
        if (c126775xz == null) {
            C24750yX.A0O("messagingNotificationLogIntentCreator");
            throw C0RU.createAndThrow();
        }
        Intent intentPutExtra = AbstractC93744aC.A04(new Intent().setAction("android.intent.action.VIEW").setFlags(67108864), AbstractC76793hO.A00(159)).putExtra("from_notification", true).putExtra("thread_key", threadKey).putExtra("user_id", str).putExtra(AbstractC76793hO.A00(137), z).putExtra(AbstractC76793hO.A00(168), C5XY.A03).putExtra("event_params", map).putExtra("community_id", str2).putExtra("group_id", str3);
        C24750yX.A0C(intentPutExtra);
        return c126775xz.A09(intentPutExtra, messengerCommunityChatJoinRequestAddedNotification, C0RG.A01, String.valueOf(messengerCommunityChatJoinRequestAddedNotification.A00), ECE.A00(330), i);
    }
}
