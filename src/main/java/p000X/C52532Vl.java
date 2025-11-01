package p000X;

import android.content.Context;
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
import com.facebook.orca.notify.MessagesNotificationManager;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.2Vl */
/* loaded from: classes2.dex */
public final class C52532Vl implements C45E {
    public InterfaceC76673fl A00;
    public final C02P A01;
    public final C0M4 A04;
    public final C0M4 A06;
    public final Context A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A03 = new C271818c(49195);
    public final C0M4 A05 = new C271918d((InterfaceC76673fl) null, 83084);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 66319);

    public C52532Vl(C45U c45u) {
        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
        this.A07 = context;
        this.A06 = new C27801Bb(context, 131204);
        this.A01 = (C02P) C272118f.A01(131141);
        this.A08 = new C271818c(100476);
        this.A04 = new C271918d((InterfaceC76673fl) null, 100469);
        this.A09 = new C271818c(32876);
        this.A00 = c45u.BBz();
    }

    public static FbUserSession A00(C52532Vl c52532Vl) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, c52532Vl.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static C126345wz A01(MessagingNotification messagingNotification, C52532Vl c52532Vl) {
        return ((C126335wy) c52532Vl.A04.get()).A01(messagingNotification);
    }

    public static ExecutorService A02(C52532Vl c52532Vl) {
        return (ExecutorService) c52532Vl.A02.get();
    }

    public static boolean A03(C52532Vl c52532Vl) {
        return C02P.A0Q.equals(c52532Vl.A01);
    }

    @Override // p000X.C45E
    public void AFJ(final FbUserSession fbUserSession, final String str) {
        final ExecutorService executorService = (ExecutorService) this.A02.get();
        final C0M4 c0m4 = this.A06;
        new AbstractRunnableC187588s7(c0m4, executorService) { // from class: X.4JJ
            public static final String __redex_internal_original_name = "AsyncNotificationClient$53";

            @Override // p000X.AbstractRunnableC187588s7
            public void A00() {
                ((MessagesNotificationManager) this.A03.get()).A0A(str);
            }
        }.A01();
    }

    @Override // p000X.C45E
    public void AFU() {
        if (A03(this)) {
            new C32281F9g(this.A06, this, (ExecutorService) this.A02.get()).A01();
        }
    }

    @Override // p000X.C45E
    public void AFY(FbUserSession fbUserSession, String str) {
        new C183538kO(fbUserSession, this.A06, this, str, (ExecutorService) this.A02.get()).A01();
    }

    @Override // p000X.C45E
    public void AFg(ArrayList arrayList) {
        if (A03(this)) {
            new C32284F9j(this.A06, this, arrayList, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void AFi(Message message) {
        new C32285F9k(this.A06, message, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void AFn() {
        if (A03(this)) {
            new C32282F9h(this.A06, this, (ExecutorService) this.A02.get()).A01();
        }
    }

    @Override // p000X.C45E
    public void AFz(final ThreadKey threadKey, final String str) {
        if (threadKey != null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            final ExecutorService executorService = (ExecutorService) this.A02.get();
            final C0M4 c0m4 = this.A06;
            new AbstractRunnableC187588s7(c0m4, executorService) { // from class: X.52i
                public static final String __redex_internal_original_name = "AsyncNotificationClient$45";

                @Override // p000X.AbstractRunnableC187588s7
                public void A00() {
                    ((MessagesNotificationManager) this.A03.get()).A04(fbUserSessionA06, threadKey, str);
                }
            }.A01();
        }
    }

    @Override // p000X.C45E
    public void Blg(FbUserSession fbUserSession, BICConsentRequestNotification bICConsentRequestNotification) {
        if (A03(this)) {
            new FAB(fbUserSession, this.A06, bICConsentRequestNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bll(DirectMessageStorySeenNotification directMessageStorySeenNotification) {
        if (A03(this)) {
            new FAD(A00(this), this.A06, directMessageStorySeenNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Blp(EventReminderNotification eventReminderNotification) {
        if (A03(this)) {
            new FA8(A00(this), this.A06, eventReminderNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Blq(FailedToSendMessageNotification failedToSendMessageNotification) {
        new FAO(A00(this), this.A06, failedToSendMessageNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Blr(FbUserSession fbUserSession) {
        if (A03(this)) {
            new C32283F9i(fbUserSession, this.A06, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Blt(FbUserSession fbUserSession, MontageMessageNotification montageMessageNotification) {
        if (A03(this)) {
            new FAF(fbUserSession, this.A06, montageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Blx(GroupCallUpdateNotification groupCallUpdateNotification) {
        if (A03(this)) {
            new FA0(A00(this), this.A06, groupCallUpdateNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Blz(SimpleMessageNotification simpleMessageNotification) {
        new FA5(A00(this), this.A06, simpleMessageNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Bm6(JoinRequestNotification joinRequestNotification) {
        if (A03(this)) {
            new FA7(A00(this), this.A06, joinRequestNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bm8(LoggedOutMessageNotification loggedOutMessageNotification) {
        new C32287F9m(A00(this), this.A06, loggedOutMessageNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Bm9(MessageReactionNotification messageReactionNotification) {
        if (A03(this)) {
            new FA9(A00(this), this.A06, messageReactionNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmA(MessageRequestNotification messageRequestNotification) {
        if (A03(this)) {
            new FA4(A00(this), this.A06, messageRequestNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmB(MessagingNotification messagingNotification) {
        if (A03(this)) {
            new FAE(A00(this), this.A06, messagingNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmC(MessengerAFSCancelationIncompleteNotification messengerAFSCancelationIncompleteNotification) {
        A01(messengerAFSCancelationIncompleteNotification, this).A00("notify_messenger_afs_cancelation_incomplete");
        new C32298F9x(A00(this), this.A06, messengerAFSCancelationIncompleteNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmD(MessengerAFSLinkingBothSubscribedNotification messengerAFSLinkingBothSubscribedNotification) {
        A01(messengerAFSLinkingBothSubscribedNotification, this).A00("notify_messenger_afs_linking_both_subscribed");
        new C32292F9r(A00(this), this.A06, messengerAFSLinkingBothSubscribedNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmE(C0164x66ac6148 c0164x66ac6148) {
        A01(c0164x66ac6148, this).A00("notify_messenger_afs_linking_multiple_subscription_deferred_downgrade");
        new C32296F9v(A00(this), this.A06, c0164x66ac6148, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmF(FbUserSession fbUserSession, C0163x36899426 c0163x36899426) {
        A01(c0163x36899426, this).A00("notify_messenger_afs_linking_multiple_subscription_deferred_downgrade_next_billing_cycle");
        new C32297F9w(fbUserSession, this.A06, c0163x36899426, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmG(FbUserSession fbUserSession, MessengerAFSMultipleSubscriptionVariablePricingNotification messengerAFSMultipleSubscriptionVariablePricingNotification) {
        A01(messengerAFSMultipleSubscriptionVariablePricingNotification, this).A00("notify_messenger_afs_multiple_subscription_variable_pricing");
        new C32294F9t(fbUserSession, this.A06, messengerAFSMultipleSubscriptionVariablePricingNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmH(MessengerAFSStandardUnlinkingNotification messengerAFSStandardUnlinkingNotification) {
        A01(messengerAFSStandardUnlinkingNotification, this).A00("notify_messenger_afs_standard_unlinking");
        new C32293F9s(A00(this), this.A06, messengerAFSStandardUnlinkingNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmI(MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification) {
        A01(messengerAFSCanceledDSNotification, this).A00("notify_messenger_afs_canceled_device_settings");
        new C32290F9p(A00(this), this.A06, messengerAFSCanceledDSNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmJ(C0165x73e6f26b c0165x73e6f26b) {
        A01(c0165x73e6f26b, this).A00("notify_messenger_afs_unlinking_deferred_downgrade_next_billing_cycle");
        new C32291F9q(A00(this), this.A06, c0165x73e6f26b, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmK(MessengerAFSUpgradeDeviceSettingNotification messengerAFSUpgradeDeviceSettingNotification) {
        A01(messengerAFSUpgradeDeviceSettingNotification, this).A00("notify_messenger_afs_upgrade_device_setting");
        new C32295F9u(A00(this), this.A06, messengerAFSUpgradeDeviceSettingNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmL(FbUserSession fbUserSession, MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification) {
        A01(messengerAFSYouthShouldCancelSubscriptionNotification, this).A00("notify_messenger_afs_youth_should_cancel_subscription");
        new C32299F9y(fbUserSession, this.A06, messengerAFSYouthShouldCancelSubscriptionNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmM(MessengerChatEncouragementNotification messengerChatEncouragementNotification) {
        A01(messengerChatEncouragementNotification, this).A00("notify_messenger_friend_online_reminder");
        new C32289F9o(A00(this), this.A06, messengerChatEncouragementNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmN(FbUserSession fbUserSession, StaleNotification staleNotification) {
        C02P c02p = C02P.A0Q;
        C02P c02p2 = this.A01;
        if (c02p.equals(c02p2) || C02P.A0j.equals(c02p2)) {
            new FA3(fbUserSession, this.A06, staleNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmO(UriNotification uriNotification) {
        if (A03(this)) {
            new FA2(A00(this), this.A06, uriNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmP(MissedCallNotification missedCallNotification) {
        if (A03(this)) {
            new FA1(A00(this), this.A06, missedCallNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmQ(MontageMessageNotification montageMessageNotification) {
        if (A03(this)) {
            new FAL(A00(this), this.A06, montageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmR(MontageMessageNotification montageMessageNotification) {
        if (A03(this)) {
            new FAJ(A00(this), this.A06, montageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmS(MontageMessageNotification montageMessageNotification) {
        if (A03(this)) {
            new FAM(A00(this), this.A06, montageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmT(MontageMessageNotification montageMessageNotification) {
        if (A03(this)) {
            new FAK(A00(this), this.A06, montageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmU(FbUserSession fbUserSession, MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification) {
        if (A03(this)) {
            new FA6(fbUserSession, this.A06, multipleAccountsNewMessagesNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void BmV(FriendInstallNotification friendInstallNotification) {
        new C32288F9n(A00(this), this.A06, friendInstallNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void BmW(final NewMessageNotification newMessageNotification) {
        C126345wz c126345wzA01 = ((C126335wy) this.A04.get()).A01(newMessageNotification);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        c126345wzA01.A00("notify_new_message_async");
        AbstractC31411Sq.A00().CI6(newMessageNotification.A06);
        C82913sv.A03((C82913sv) this.A09.get(), C0RG.A0R, newMessageNotification.A06);
        if (C02P.A0j.equals(this.A01) && C2A7.A0U(newMessageNotification.A0I)) {
            c126345wzA01.A02("product_is_talk_and_is_group_call_change_notif", null);
            return;
        }
        ((C5RE) this.A08.get()).A01(((MessagingNotification) newMessageNotification).A03, "ANC-notifyNewMessage", null);
        final ExecutorService executorService = (ExecutorService) this.A02.get();
        final C0M4 c0m4 = this.A06;
        new AbstractRunnableC187588s7(c0m4, executorService) { // from class: X.4KJ
            public static final String __redex_internal_original_name = "AsyncNotificationClient$1";

            @Override // p000X.AbstractRunnableC187588s7
            public void A00() {
                ((MessagesNotificationManager) this.A03.get()).A09(fbUserSessionA06, newMessageNotification);
            }
        }.A01();
    }

    @Override // p000X.C45E
    public void BmY(NotesNotification notesNotification) {
        if (A03(this)) {
            new FAA(A00(this), this.A06, notesNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bma(PageAdminIncomingCallNotification pageAdminIncomingCallNotification) {
        if (A03(this)) {
            new FAG(A00(this), this.A06, pageAdminIncomingCallNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bmb(PageMessageNotification pageMessageNotification) {
        if (A03(this)) {
            new FAC(A00(this), this.A06, pageMessageNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bmc(PaymentNotification paymentNotification) {
        new C32300F9z(A00(this), this.A06, paymentNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Bmd(SimpleMessageNotification simpleMessageNotification) {
        new FAN(A00(this), this.A06, simpleMessageNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Bmi(SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification) {
        if (A03(this)) {
            new FAH(A00(this), this.A06, sparkArTestEffectInCallNotification, this, A02(this)).A01();
        }
    }

    @Override // p000X.C45E
    public void Bml(FbUserSession fbUserSession, MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification) {
        new C32286F9l(fbUserSession, this.A06, messengerStoriesFailedToUploadNotification, this, A02(this)).A01();
    }

    @Override // p000X.C45E
    public void Bmm(MessengerSupportInboxNotification messengerSupportInboxNotification) {
        if (A03(this)) {
            new FAI(A00(this), this.A06, messengerSupportInboxNotification, this, A02(this)).A01();
        }
    }
}
