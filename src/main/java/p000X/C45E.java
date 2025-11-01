package p000X;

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
import java.util.ArrayList;

/* renamed from: X.45E */
/* loaded from: classes3.dex */
public interface C45E {
    void AFJ(FbUserSession fbUserSession, String str);

    void AFU();

    void AFY(FbUserSession fbUserSession, String str);

    void AFg(ArrayList arrayList);

    void AFi(Message message);

    void AFn();

    void AFz(ThreadKey threadKey, String str);

    void Blg(FbUserSession fbUserSession, BICConsentRequestNotification bICConsentRequestNotification);

    void Bll(DirectMessageStorySeenNotification directMessageStorySeenNotification);

    void Blp(EventReminderNotification eventReminderNotification);

    void Blq(FailedToSendMessageNotification failedToSendMessageNotification);

    void Blr(FbUserSession fbUserSession);

    void Blt(FbUserSession fbUserSession, MontageMessageNotification montageMessageNotification);

    void Blx(GroupCallUpdateNotification groupCallUpdateNotification);

    void Blz(SimpleMessageNotification simpleMessageNotification);

    void Bm6(JoinRequestNotification joinRequestNotification);

    void Bm8(LoggedOutMessageNotification loggedOutMessageNotification);

    void Bm9(MessageReactionNotification messageReactionNotification);

    void BmA(MessageRequestNotification messageRequestNotification);

    void BmB(MessagingNotification messagingNotification);

    void BmC(MessengerAFSCancelationIncompleteNotification messengerAFSCancelationIncompleteNotification);

    void BmD(MessengerAFSLinkingBothSubscribedNotification messengerAFSLinkingBothSubscribedNotification);

    void BmE(C0164x66ac6148 c0164x66ac6148);

    void BmF(FbUserSession fbUserSession, C0163x36899426 c0163x36899426);

    void BmG(FbUserSession fbUserSession, MessengerAFSMultipleSubscriptionVariablePricingNotification messengerAFSMultipleSubscriptionVariablePricingNotification);

    void BmH(MessengerAFSStandardUnlinkingNotification messengerAFSStandardUnlinkingNotification);

    void BmI(MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification);

    void BmJ(C0165x73e6f26b c0165x73e6f26b);

    void BmK(MessengerAFSUpgradeDeviceSettingNotification messengerAFSUpgradeDeviceSettingNotification);

    void BmL(FbUserSession fbUserSession, MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification);

    void BmM(MessengerChatEncouragementNotification messengerChatEncouragementNotification);

    void BmN(FbUserSession fbUserSession, StaleNotification staleNotification);

    void BmO(UriNotification uriNotification);

    void BmP(MissedCallNotification missedCallNotification);

    void BmQ(MontageMessageNotification montageMessageNotification);

    void BmR(MontageMessageNotification montageMessageNotification);

    void BmS(MontageMessageNotification montageMessageNotification);

    void BmT(MontageMessageNotification montageMessageNotification);

    void BmU(FbUserSession fbUserSession, MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification);

    void BmV(FriendInstallNotification friendInstallNotification);

    void BmW(NewMessageNotification newMessageNotification);

    void BmY(NotesNotification notesNotification);

    void Bma(PageAdminIncomingCallNotification pageAdminIncomingCallNotification);

    void Bmb(PageMessageNotification pageMessageNotification);

    void Bmc(PaymentNotification paymentNotification);

    void Bmd(SimpleMessageNotification simpleMessageNotification);

    void Bmi(SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification);

    void Bml(FbUserSession fbUserSession, MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification);

    void Bmm(MessengerSupportInboxNotification messengerSupportInboxNotification);
}
