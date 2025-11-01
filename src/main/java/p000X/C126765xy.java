package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.util.intent.MessengerNotificationAndroidSurveyReceiver;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;
import java.util.Random;

/* renamed from: X.5xy */
/* loaded from: classes4.dex */
public final class C126765xy {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    private final Intent A00(FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification) {
        String str;
        Intent intentA01 = C122035or.A01(this.A02, threadKey);
        PushProperty pushProperty = messagingNotification.A03;
        if (pushProperty != null && (str = pushProperty.A0H) != null) {
            intentA01.putExtra("sender_id", str);
        }
        intentA01.putExtra("notification_receiver_id", ((FbUserSessionImpl) fbUserSession).A00);
        intentA01.putExtra("notification_type", messagingNotification.A02);
        return intentA01;
    }

    public static final Intent A01(FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification, C126765xy c126765xy, String str) {
        String str2;
        Intent intentA00 = c126765xy.A00(fbUserSession, threadKey, messagingNotification);
        intentA00.setFlags(67108864);
        intentA00.putExtra("from_notification", true);
        intentA00.putExtra("trigger", "notification");
        PushProperty pushProperty = messagingNotification.A03;
        if (pushProperty != null && (str2 = pushProperty.A0H) != null) {
            intentA00.putExtra("sender_id", str2);
        }
        if (str != null) {
            intentA00.setAction(str);
        }
        return intentA00;
    }

    public final PendingIntent A02(Context context, Intent intent, String str) {
        String str2;
        C24750yX.A0G(context, 0);
        C072409y c072409y = new C072409y();
        c072409y.A09();
        c072409y.A08();
        c072409y.A0D(intent, context.getClassLoader());
        if (str != null) {
            try {
                return c072409y.A01(context, 0, 1207959552);
            } catch (SecurityException e) {
                e = e;
                str2 = "Failed to create pending intent for message notification with action";
            }
        } else {
            try {
                return c072409y.A01(context, ((Random) C273418w.A0D(this.A05)).nextInt(), 268435456);
            } catch (SecurityException e2) {
                e = e2;
                str2 = "Failed to create pending intent for message notification";
            }
        }
        AbstractC19000nL.A05("MessagingNotificationIntentFactory", e, str2);
        return null;
    }

    public final PendingIntent A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification, String str) {
        if (((C872844f) C273418w.A0D(this.A01)).A00(fbUserSession, messagingNotification) && (str.equals(C18M.A00(6)) || str.equals(C18M.A00(169)))) {
            return null;
        }
        if (!C18M.A00(6).equals(str) && (!C18M.A00(169).equals(str) || !C18N.A1X(C273418w.A09(this.A04), 36322667271703830L))) {
            return A02(context, A01(fbUserSession, threadKey, messagingNotification, this, str), str);
        }
        Intent intentA00 = A00(fbUserSession, threadKey, messagingNotification);
        PushProperty pushProperty = messagingNotification.A03;
        if (pushProperty != null) {
            intentA00.putExtra(C18M.A00(1910), pushProperty.A04);
        }
        if (messagingNotification instanceof MessengerCommunityChatNotification) {
            MessengerCommunityChatNotification messengerCommunityChatNotification = (MessengerCommunityChatNotification) messagingNotification;
            intentA00.putExtra("communityID", messengerCommunityChatNotification.A05);
            intentA00.putExtra("groupID", messengerCommunityChatNotification.A08);
            intentA00.putExtra("parent_thread_fbid", messengerCommunityChatNotification.A0C);
            intentA00.putExtra(C18M.A00(57), messengerCommunityChatNotification.A0E);
            intentA00.putExtra("community_home", messengerCommunityChatNotification.A00);
            intentA00.putExtra(C18M.A00(1077), messengerCommunityChatNotification.A0H);
            intentA00.putExtra(C18M.A00(1076), messengerCommunityChatNotification.A0F);
            intentA00.putExtra(C18M.A00(1073), messengerCommunityChatNotification.A09);
            intentA00.putExtra(C18M.A00(1074), messengerCommunityChatNotification.A0B);
            intentA00.putExtra(C18M.A00(1071), messengerCommunityChatNotification.A06);
            PushProperty pushProperty2 = ((MessagingNotification) messengerCommunityChatNotification).A03;
            intentA00.putExtra(C18M.A00(1075), pushProperty2 == null ? null : pushProperty2.A0C);
            intentA00.putExtra(C18M.A00(1072), context.getString(2132020326));
        }
        int i = C18N.A1X(C273418w.A09(this.A04), 36322667271769367L) ? 134217728 : 1207959552;
        try {
            C072409y c072409y = new C072409y();
            c072409y.A09();
            c072409y.A08();
            c072409y.A0D(intentA00, context.getClassLoader());
            c072409y.A0A = str;
            return c072409y.A03(context, 0, i);
        } catch (SecurityException e) {
            AbstractC19000nL.A05("MessagingNotificationIntentFactory", e, "Failed to create pending intent for direct reply and like service");
            return null;
        }
    }

    public final PendingIntent A04(Context context, MessagingNotificationSurveyData messagingNotificationSurveyData, String str, String str2, String str3, HashMap map, boolean z) {
        C24750yX.A0G(map, 6);
        Intent intentA0E = C18N.A0E(context, MessengerNotificationAndroidSurveyReceiver.class);
        intentA0E.setAction(z ? "com.facebook.messaging.notify.util.intent.MESSENGER_NOTIFICATION_ANDROID_SURVEY_USEFUL_ACTION" : "com.facebook.messaging.notify.util.intent.MESSENGER_NOTIFICATION_ANDROID_SURVEY_NOT_USEFUL_ACTION");
        intentA0E.putExtra("com.facebook.messaging.notify.util.intent.SURVE_DATA", messagingNotificationSurveyData).putExtra("com.facebook.messaging.notify.util.intent.SURVEY_NOTIF_ID", str2).putExtra("com.facebook.messaging.notify.util.intent.NOSURVEY_NOTIF_ID", str).putExtra("com.facebook.messaging.notify.util.intent.NOTIF_TAG", str3).putExtra("com.facebook.messaging.notify.util.intent.NOTIF_DATA", map);
        try {
            C072409y c072409y = new C072409y();
            c072409y.A0D(intentA0E, context.getClassLoader());
            return c072409y.A02(context, ((Random) C273418w.A0D(this.A05)).nextInt(), 268435456);
        } catch (SecurityException e) {
            C18960nH.A0Q("MessagingNotificationIntentFactory", e, "buildPendingIntentForSurvey fail");
            return null;
        }
    }

    public final PendingIntent A05(FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification, String str, int i) {
        C24750yX.A0G(fbUserSession, 4);
        return ((C126775xz) C273418w.A0D(this.A03)).A0B(A01(fbUserSession, threadKey, messagingNotification, this, null), messagingNotification, str, i);
    }
}
