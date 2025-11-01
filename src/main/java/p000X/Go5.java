package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.afs.notify.MessengerAFSCancelationIncompleteNotification;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.events.notifications.EventReminderNotification;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.notify.MessengerStoriesFailedToUploadNotification;
import com.facebook.messaging.notify.BICConsentRequestNotification;
import com.facebook.messaging.notify.C0163x36899426;
import com.facebook.messaging.notify.C0164x66ac6148;
import com.facebook.messaging.notify.C0165x73e6f26b;
import com.facebook.messaging.notify.DirectMessageStorySeenNotification;
import com.facebook.messaging.notify.FailedToSendMessageNotification;
import com.facebook.messaging.notify.FriendInstallNotification;
import com.facebook.messaging.notify.JoinRequestNotification;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import com.facebook.messaging.notify.MessengerAFSCanceledDSNotification;
import com.facebook.messaging.notify.MessengerAFSLinkingBothSubscribedNotification;
import com.facebook.messaging.notify.MessengerAFSMultipleSubscriptionVariablePricingNotification;
import com.facebook.messaging.notify.MessengerAFSStandardUnlinkingNotification;
import com.facebook.messaging.notify.MessengerAFSUpgradeDeviceSettingNotification;
import com.facebook.messaging.notify.MessengerAFSYouthShouldCancelSubscriptionNotification;
import com.facebook.messaging.notify.MessengerChatEncouragementNotification;
import com.facebook.messaging.notify.MessengerSupportInboxNotification;
import com.facebook.messaging.notify.MontageMessageNotification;
import com.facebook.messaging.notify.MultipleAccountsNewMessagesNotification;
import com.facebook.messaging.notify.NotesNotification;
import com.facebook.messaging.notify.PageAdminIncomingCallNotification;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.SimpleMessageNotification;
import com.facebook.messaging.notify.SparkArTestEffectInCallNotification;
import com.facebook.messaging.notify.StaleNotification;
import com.facebook.messaging.notify.UriNotification;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class Go5 implements C45E {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C1ZI A03;

    public static void A00(Intent intent, Go5 go5) {
        ((ECT) C272118f.A01(16777)).A00(intent, go5.A00);
    }

    public static void A01(Parcelable parcelable, Go5 go5, String str) {
        Intent intent = new Intent(str);
        intent.putExtra("notification", parcelable);
        ((ECT) C272118f.A01(16777)).A00(intent, go5.A00);
    }

    @Override // p000X.C45E
    public void AFJ(FbUserSession fbUserSession, String str) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_ALL_NOTIFICATIONS");
        intentA08.putExtra("clear_reason", str);
        try {
            ((C2NO) C272118f.A01(16777)).A00(intentA08, this.A00);
        } catch (Exception e) {
            C18960nH.A0S("MessagesNotificationClient", e, "Failed in sending broadcast to clear all notifications.");
        }
    }

    @Override // p000X.C45E
    public void AFU() {
        A00(AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_FAILED_PROFILE_PICTURE_UPLOAD"), this);
    }

    @Override // p000X.C45E
    public void AFY(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(str, 1);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_FRIEND_INSTALL");
        intentA08.putExtra("user_id", str);
        A00(intentA08, this);
    }

    @Override // p000X.C45E
    public void AFg(ArrayList arrayList) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_MESSENGER_MULTIPLE_ACCOUNTS_NEW_MESSAGES");
        intentA08.putStringArrayListExtra("multiple_accounts_user_ids", arrayList);
        A00(intentA08, this);
    }

    @Override // p000X.C45E
    public void AFi(Message message) {
    }

    @Override // p000X.C45E
    public void AFn() {
        A00(AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_PAGE_ADMIN_INCOMING_CALL_NOTIFICATION"), this);
    }

    @Override // p000X.C45E
    public void AFz(ThreadKey threadKey, String str) {
        if (threadKey != null) {
            Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_THREAD");
            intentA08.putExtra("thread_key_string", threadKey.toString());
            intentA08.putExtra("clear_reason", str);
            A00(intentA08, this);
        }
    }

    @Override // p000X.C45E
    public void Blg(FbUserSession fbUserSession, BICConsentRequestNotification bICConsentRequestNotification) {
        C1ZI c1zi = this.A03;
        PushProperty pushProperty = bICConsentRequestNotification.A03;
        c1zi.Bet("notif_processing", AbstractC10760Rg.A0Z("Notify bic consent request notification via broadcast, notifId:", pushProperty != null ? pushProperty.A0C : null));
        A01(bICConsentRequestNotification, this, "com.facebook.orca.notify.ACTION_BIC_CONSENT_REQUEST_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void Bll(DirectMessageStorySeenNotification directMessageStorySeenNotification) {
        A01(directMessageStorySeenNotification, this, "com.facebook.orca.notify.ACTION_DIRECT_MESSAGE_STORY_SEEN_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void Blp(EventReminderNotification eventReminderNotification) {
        A01(eventReminderNotification, this, "com.facebook.orca.notify.ACTION_EVENT_REMINDER");
    }

    @Override // p000X.C45E
    public void Blq(FailedToSendMessageNotification failedToSendMessageNotification) {
        A01(failedToSendMessageNotification, this, "com.facebook.orca.notify.ACTION_FAILED_SEND");
    }

    @Override // p000X.C45E
    public void Blr(FbUserSession fbUserSession) {
        A00(AnonymousClass001.A08("com.facebook.orca.notify.ACTION_FAILED_SET_PROFILE_PICTURE"), this);
    }

    @Override // p000X.C45E
    public void Blt(FbUserSession fbUserSession, MontageMessageNotification montageMessageNotification) {
        A01(montageMessageNotification, this, "com.facebook.orca.notify.MESSENGER_MONTAGE_FIRST_POST");
    }

    @Override // p000X.C45E
    public void Blx(GroupCallUpdateNotification groupCallUpdateNotification) {
        A01(groupCallUpdateNotification, this, "com.facebook.orca.notify.ACTION_SHOW_GROUP_CALL_UPDATE_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void Blz(SimpleMessageNotification simpleMessageNotification) {
        A01(simpleMessageNotification, this, "com.facebook.orca.notify.ACTION_INTERNAL_MESSAGE");
    }

    @Override // p000X.C45E
    public void Bm6(JoinRequestNotification joinRequestNotification) {
        A01(joinRequestNotification, this, "com.facebook.orca.notify.ACTION_MESSENGER_NEW_JOIN_REQUEST");
    }

    @Override // p000X.C45E
    public void Bm8(LoggedOutMessageNotification loggedOutMessageNotification) {
        A01(loggedOutMessageNotification, this, "com.facebook.orca.notify.ACTION_LOGGED_OUT_MESSAGE");
    }

    @Override // p000X.C45E
    public void Bm9(MessageReactionNotification messageReactionNotification) {
        AbstractC93744aC.A1J(this.A03, "Notify reaction notification via broadcast, msgId:", messageReactionNotification.A02.A1f, ", notifId:", messageReactionNotification.A05);
        A01(messageReactionNotification, this, "com.facebook.orca.notify.ACTION_MESSAGE_REACTION");
    }

    @Override // p000X.C45E
    public void BmA(MessageRequestNotification messageRequestNotification) {
        C24750yX.A0G(messageRequestNotification, 0);
        this.A03.Bet("notif_processing", AbstractC10760Rg.A0Z("Notify message request notification via broadcast, threadKey:", AbstractC93754aD.A0s(messageRequestNotification.A00)));
        A01(messageRequestNotification, this, "com.facebook.orca.notify.ACTION_MESSAGE_REQUEST");
    }

    @Override // p000X.C45E
    public void BmB(MessagingNotification messagingNotification) {
        A01(messagingNotification, this, "com.facebook.orca.notify.ACTION_MESSAGING_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmC(MessengerAFSCancelationIncompleteNotification messengerAFSCancelationIncompleteNotification) {
        A01(messengerAFSCancelationIncompleteNotification, this, "com.facebook.orca.notify.MSNGR_AFS_CANCELATION_INCOMPLETE_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmD(MessengerAFSLinkingBothSubscribedNotification messengerAFSLinkingBothSubscribedNotification) {
        A01(messengerAFSLinkingBothSubscribedNotification, this, "com.facebook.orca.notify.MSNGR_AFS_LINKING_BOTH_SUBSCRIBED_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmE(C0164x66ac6148 c0164x66ac6148) {
        A01(c0164x66ac6148, this, "com.facebook.orca.notify.MSNGR_AFS_LINKING_MULTIPLE_SUBSCRIPTION_DEFERRED_DOWNGRADE_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmF(FbUserSession fbUserSession, C0163x36899426 c0163x36899426) {
        A01(c0163x36899426, this, "com.facebook.orca.notify.MSNGR_AFS_LINKING_MULTIPLE_SUBSCRIPTION_DEFERRED_DOWNGRADE_NEXT_BILLING_CYCLE_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmG(FbUserSession fbUserSession, MessengerAFSMultipleSubscriptionVariablePricingNotification messengerAFSMultipleSubscriptionVariablePricingNotification) {
        A01(messengerAFSMultipleSubscriptionVariablePricingNotification, this, "com.facebook.orca.notify.MSNGR_AFS_MULTIPLE_SUBSCRIPTION_VARIABLE_PRICING_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmH(MessengerAFSStandardUnlinkingNotification messengerAFSStandardUnlinkingNotification) {
        A01(messengerAFSStandardUnlinkingNotification, this, "com.facebook.orca.notify.MSNGR_AFS_STANDARD_UNLINKING_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmI(MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification) {
        A01(messengerAFSCanceledDSNotification, this, "com.facebook.orca.notify.MSNGR_AFS_SUBSCRIPTION_CANCELED_DEVICE_SETTINGS_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmJ(C0165x73e6f26b c0165x73e6f26b) {
        A01(c0165x73e6f26b, this, "com.facebook.orca.notify.MSNGR_AFS_UNLINKING_DEFERRED_DOWNGRADE_NEXT_BILLING_CYCLE_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmK(MessengerAFSUpgradeDeviceSettingNotification messengerAFSUpgradeDeviceSettingNotification) {
        A01(messengerAFSUpgradeDeviceSettingNotification, this, "com.facebook.orca.notify.MSNGR_AFS_UPGRADE_DEVICE_SETTING_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmL(FbUserSession fbUserSession, MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification) {
        A01(messengerAFSYouthShouldCancelSubscriptionNotification, this, "com.facebook.orca.notify.MSNGR_AFS_YOUTH_SHOULD_CANCEL_SUBSCRIPTION_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmM(MessengerChatEncouragementNotification messengerChatEncouragementNotification) {
        A01(messengerChatEncouragementNotification, this, "com.facebook.orca.notify.ACTION_MESSENGER_CHAT_ENCOURAGEMENT_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void BmN(FbUserSession fbUserSession, StaleNotification staleNotification) {
        A01(staleNotification, this, "com.facebook.orca.notify.ACTION_MESSENGER_STALE");
    }

    @Override // p000X.C45E
    public void BmO(UriNotification uriNotification) {
        A01(uriNotification, this, "com.facebook.orca.notify.ACTION_MESSENGER_PROMOTION");
    }

    @Override // p000X.C45E
    public void BmP(MissedCallNotification missedCallNotification) {
        A01(missedCallNotification, this, "com.facebook.orca.notify.ACTION_MISSED_CALL");
    }

    @Override // p000X.C45E
    public void BmQ(MontageMessageNotification montageMessageNotification) {
        A01(montageMessageNotification, this, "com.facebook.orca.notify.MESSENGER_MONTAGE_DAILY_DIGEST");
    }

    @Override // p000X.C45E
    public void BmR(MontageMessageNotification montageMessageNotification) {
        A01(montageMessageNotification, this, "com.facebook.orca.notify.MESSENGER_MONTAGE_MESSAGE_EXPIRING");
    }

    @Override // p000X.C45E
    public void BmS(MontageMessageNotification montageMessageNotification) {
        A01(montageMessageNotification, this, "com.facebook.orca.notify.MONTAGE_MESSAGE_REACTION");
    }

    @Override // p000X.C45E
    public void BmT(MontageMessageNotification montageMessageNotification) {
        A01(montageMessageNotification, this, "com.facebook.orca.notify.MESSENGER_MONTAGE_MESSAGE_VIEWING_STATUS");
    }

    @Override // p000X.C45E
    public void BmU(FbUserSession fbUserSession, MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification) {
        A01(multipleAccountsNewMessagesNotification, this, "com.facebook.orca.notify.ACTION_MESSENGER_MULTIPLE_ACCOUNTS_NEW_MESSAGES");
    }

    @Override // p000X.C45E
    public void BmV(FriendInstallNotification friendInstallNotification) {
        C24750yX.A0G(friendInstallNotification, 0);
        A01(friendInstallNotification, this, "com.facebook.orca.notify.ACTION_NEW_FRIEND_INSTALL");
    }

    @Override // p000X.C45E
    public void BmW(NewMessageNotification newMessageNotification) {
        C24750yX.A0G(newMessageNotification, 0);
        ((C126335wy) C273418w.A0D(this.A02)).A01(newMessageNotification).A00("notify_new_message_via_broadcast");
        this.A03.Bet("notif_processing", AbstractC10760Rg.A0H(newMessageNotification.A0H, "Notify new message notification via broadcast, msgId:", newMessageNotification.A05(), ", notifId:"));
        A01(newMessageNotification, this, "com.facebook.orca.notify.ACTION_NEW_MESSAGE");
    }

    @Override // p000X.C45E
    public void BmY(NotesNotification notesNotification) {
        C1ZI c1zi = this.A03;
        PushProperty pushProperty = ((MessagingNotification) notesNotification).A03;
        c1zi.Bet("notif_processing", AbstractC10760Rg.A0Z("Notify notes notification via broadcast, notifId:", pushProperty != null ? pushProperty.A0C : null));
        A01(notesNotification, this, "com.facebook.orca.notify.ACTION_NOTES");
    }

    @Override // p000X.C45E
    public void Bma(PageAdminIncomingCallNotification pageAdminIncomingCallNotification) {
        A01(pageAdminIncomingCallNotification, this, "com.facebook.orca.notify.ACTION_PAGE_ADMIN_INCOMING_CALL_NOTIFICATION");
    }

    @Override // p000X.C45E
    public void Bmb(PageMessageNotification pageMessageNotification) {
    }

    @Override // p000X.C45E
    public void Bmc(PaymentNotification paymentNotification) {
        C24750yX.A0G(paymentNotification, 0);
        A01(paymentNotification, this, "com.facebook.orca.notify.ACTION_P2P_PAYMENT");
    }

    @Override // p000X.C45E
    public void Bmd(SimpleMessageNotification simpleMessageNotification) {
        A01(simpleMessageNotification, this, "com.facebook.orca.notify.ACTION_PRE_REG_PUSH_MESSAGE");
    }

    @Override // p000X.C45E
    public void Bmi(SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification) {
    }

    @Override // p000X.C45E
    public void Bml(FbUserSession fbUserSession, MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification) {
        A01(messengerStoriesFailedToUploadNotification, this, "com.facebook.orca.notify.ACTION_STORY_FAILED_TO_UPLOAD");
    }

    @Override // p000X.C45E
    public void Bmm(MessengerSupportInboxNotification messengerSupportInboxNotification) {
    }
}
