package p000X;

import android.content.Intent;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityLevelDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;

/* loaded from: classes6.dex */
public final class D37 {
    public final C273418w A01 = C273518x.A00(98402);
    public final C273418w A02 = AbstractC93754aD.A0Q(100516);
    public final C273418w A00 = C273318u.A00(83077);

    public static final Intent A00(MessengerCommunityLevelDirectInviteNotification messengerCommunityLevelDirectInviteNotification, CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel, D37 d37) {
        C273418w.A0G(d37.A01);
        Intent intentA07 = C18Q.A07("fb-messenger://threads");
        intentA07.putExtra(AbstractC76793hO.A00(174), true);
        if (communityMessagingNotificationsLoggerModel != null) {
            intentA07.putExtra("notificationCtaLogger", communityMessagingNotificationsLoggerModel);
        }
        intentA07.putExtra("community_id", messengerCommunityLevelDirectInviteNotification.A00);
        String str = messengerCommunityLevelDirectInviteNotification.A01;
        intentA07.putExtra("group_id", str);
        intentA07.putExtra("jewel_dedup_id", messengerCommunityLevelDirectInviteNotification.A02);
        intentA07.setData(AbstractC22364AkP.A07().appendPath("cm").appendPath(str).build());
        return intentA07;
    }
}
