package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;

/* renamed from: X.CsK */
/* loaded from: classes6.dex */
public final class C27304CsK {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final Intent A00(MessengerCommunityDirectInviteNotification messengerCommunityDirectInviteNotification, CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel, C27304CsK c27304CsK, String str) {
        C273418w.A0G(c27304CsK.A03);
        Intent intentA07 = C18Q.A07("fb-messenger://threads");
        intentA07.putExtra(AbstractC76793hO.A00(173), true);
        intentA07.putExtra(AbstractC76793hO.A00(63), CommunityMessagingJoinFlowEntrypoint.A09.value);
        intentA07.putExtra("notificationCtaLogger", communityMessagingNotificationsLoggerModel);
        intentA07.putExtra("community_id", messengerCommunityDirectInviteNotification.A03);
        intentA07.putExtra("group_id", messengerCommunityDirectInviteNotification.A04);
        String strA0g = C18O.A0g(messengerCommunityDirectInviteNotification.A00);
        intentA07.putExtra("thread_key", strA0g);
        intentA07.putExtra("jewel_dedup_id", messengerCommunityDirectInviteNotification.A05);
        intentA07.setData(AbstractC22364AkP.A07().appendPath("ch").appendPath(strA0g).build());
        intentA07.setData(Uri.parse(str));
        return intentA07;
    }
}
