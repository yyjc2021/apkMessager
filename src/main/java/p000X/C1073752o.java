package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.notify.MessengerRichResponseNotification;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.chatheads.ipc.ChatHeadMessageNotification;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import redex.C$StoreFenceHelper;

/* renamed from: X.52o */
/* loaded from: classes4.dex */
public final class C1073752o extends C79N {
    public final C0M4 A01;
    public final C1ZI A08;
    public final C0M4 A02 = new C271818c(66042);
    public final C0M4 A05 = new C271818c(82986);
    public final C0M4 A03 = new C271818c(83289);
    public final C0M4 A00 = new C271818c(99442);
    public final C0M4 A06 = new C271818c(32937);
    public final C0M4 A04 = new C271818c(67425);
    public final C0M4 A07 = C273518x.A00(131091);

    public C1073752o() {
        this.A08 = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
        this.A01 = new C271818c(163873);
    }

    private void A00(C7Yf c7Yf, C4MI c4mi, MessagingNotification messagingNotification, boolean z) {
        C1ZI c1zi = this.A08;
        PushProperty pushProperty = messagingNotification.A03;
        c1zi.Bet("chat_head", AbstractC10760Rg.A0Z("Send chat head for notification, notifId: ", pushProperty == null ? null : pushProperty.A0C));
        C5Vq c5Vq = (C5Vq) this.A02.get();
        Message message = c7Yf.A01;
        if (message == null) {
            C24750yX.A0O("_message");
            throw C0RU.createAndThrow();
        }
        boolean z2 = c7Yf.A02;
        long j = c7Yf.A00;
        ChatHeadMessageNotification chatHeadMessageNotification = new ChatHeadMessageNotification();
        chatHeadMessageNotification.A02 = message;
        chatHeadMessageNotification.A04 = false;
        chatHeadMessageNotification.A05 = false;
        chatHeadMessageNotification.A03 = z2;
        chatHeadMessageNotification.A01 = -1L;
        chatHeadMessageNotification.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_NEW_MESSAGE_NOTIFICATION");
        intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_MESSAGE_NOTIFICATION", chatHeadMessageNotification);
        C5Vq.A01(intentA00, C1BN.A03(), c5Vq);
        c4mi.A04();
        if (z) {
            return;
        }
        AbstractC93734aB.A0l(this.A05).A0L(messagingNotification, "chat_head_notified");
    }

    @Override // p000X.HRF
    public final void ABD(MessagingNotification messagingNotification) {
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    @Override // p000X.HRF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Blc(FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        C4MI c4mi;
        boolean z;
        Integer numA00;
        C7Yf c7Yf;
        MessagingNotification messagingNotification2;
        ThreadKey threadKey;
        int iOrdinal = messagingNotification.A02.ordinal();
        if (iOrdinal == 0 || iOrdinal == 4) {
            NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
            c4mi = newMessageNotification.A0J;
            if (c4mi != null && c4mi.A04) {
                return;
            }
            ThreadKey threadKeyA04 = newMessageNotification.A04();
            ThreadSummary threadSummaryA0X = threadKeyA04 != null ? AbstractC93754aD.A0X(fbUserSession, this.A06, threadKeyA04) : null;
            AnonymousClass535 anonymousClass535 = (AnonymousClass535) this.A03.get();
            z = true;
            FbUserSession fbUserSessionA03 = C1BN.A03();
            if (threadKeyA04 != null) {
                Message message = newMessageNotification.A0I;
                C24750yX.A0B(message);
                if (C2A7.A0I(message)) {
                    C272118f.A01(68784);
                    C208089uI c208089uIA00 = C4HS.A00(message);
                    if (c208089uIA00 == null || !c208089uIA00.A06 || c208089uIA00.A05) {
                        numA00 = C0RG.A00;
                        if (numA00 != C0RG.A00) {
                            return;
                        }
                        if (numA00 != C0RG.A01) {
                            z = false;
                        } else if (!((C54182bI) this.A04.get()).A00(threadKeyA04) || ThreadKey.A0Y(threadKeyA04)) {
                            return;
                        }
                        C875645t c875645t = (C875645t) this.A01.get();
                        BT1 bt1 = AbstractC90444Ka.A05;
                        C24750yX.A0G(bt1, 0);
                        if (c875645t.A01) {
                            UserFlowConfig.UserFlowConfigBuilder userFlowConfigBuilder = new UserFlowConfig.UserFlowConfigBuilder("chat_head_reliability", false);
                            userFlowConfigBuilder.mTtlMs = LocationComponentOptions.STALE_STATE_DELAY_MS;
                            UserFlowLogger userFlowLoggerA00 = C875645t.A00(c875645t);
                            long j = c875645t.A00;
                            userFlowLoggerA00.flowStartIfNotOngoing(j, userFlowConfigBuilder.build());
                            C875645t.A00(c875645t).flowMarkPoint(j, bt1.A01);
                            C875645t.A00(c875645t).flowAnnotateWithCrucialData(j, "lc", bt1.A00);
                        }
                        Long l = threadSummaryA0X != null ? threadSummaryA0X.A1V : null;
                        if (c4mi == null) {
                            c4mi = new C4MI();
                        }
                        c7Yf = new C7Yf();
                        Message message2 = newMessageNotification.A0I;
                        C24750yX.A0G(message2, 0);
                        c7Yf.A01 = message2;
                        c7Yf.A02 = z;
                        c7Yf.A00 = AbstractC93754aD.A0A(l);
                        messagingNotification2 = newMessageNotification;
                    } else {
                        Boolean bool = true;
                        C273418w c273418w = anonymousClass535.A05;
                        if (!bool.equals(((C4uf) AbstractC29061Hl.A06(C273418w.A05(c273418w), 49198)).A03(AbstractC104354uk.A00(threadKeyA04))) || !((C97074gd) anonymousClass535.A0B.A00.get()).A03()) {
                            boolean z2 = bool.equals(((C4uf) AbstractC29061Hl.A06(C273418w.A05(c273418w), 49198)).A03(AbstractC104354uk.A08));
                            if ((newMessageNotification.A06() || z2) && newMessageNotification.A07 == null && (threadSummaryA0X == null || !((C113985Wj) anonymousClass535.A07.A00.get()).A00(fbUserSessionA03, threadSummaryA0X))) {
                                numA00 = AnonymousClass535.A00(fbUserSessionA03, anonymousClass535, threadKeyA04, newMessageNotification, ((MessagingNotification) newMessageNotification).A03, newMessageNotification.A0N);
                            }
                            if (numA00 != C0RG.A00) {
                            }
                        }
                    }
                }
            }
        } else {
            if (iOrdinal == 13) {
                MissedCallNotification missedCallNotification = (MissedCallNotification) messagingNotification;
                ThreadKey threadKey2 = missedCallNotification.A02;
                String str = missedCallNotification.A07;
                C4MI c4mi2 = missedCallNotification.A03;
                if (threadKey2 == null || !threadKey2.A12() || str == null || c4mi2 == null || c4mi2.A04 || !((AnonymousClass535) this.A03.get()).A03(fbUserSession, missedCallNotification) || !C18N.A1X(C18N.A0N(this.A07), 36314743059587867L)) {
                    return;
                }
                C79113lz c79113lz = new C79113lz();
                c79113lz.A0A = C18N.A0a(str);
                c79113lz.A0E = null;
                ParticipantInfo participantInfoA00 = c79113lz.A00();
                C5QF c5qf = new C5QF();
                c5qf.A0D(String.valueOf(10010));
                C5QF.A00(c5qf, missedCallNotification.A0C);
                c5qf.A0V = threadKey2;
                c5qf.A0L = participantInfoA00;
                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                C7Yf c7Yf2 = new C7Yf();
                c7Yf2.A01 = messageA0g;
                A00(c7Yf2, c4mi2, missedCallNotification, false);
                return;
            }
            if (iOrdinal != 34) {
                if (iOrdinal == 242) {
                    MessengerRichResponseNotification messengerRichResponseNotification = (MessengerRichResponseNotification) messagingNotification;
                    AnonymousClass535 anonymousClass5352 = (AnonymousClass535) this.A03.get();
                    C24750yX.A0G(messengerRichResponseNotification, 0);
                    ThreadKey threadKey3 = messengerRichResponseNotification.A00;
                    if (threadKey3 == null || AnonymousClass535.A00(C1BN.A03(), anonymousClass5352, threadKey3, messengerRichResponseNotification, messengerRichResponseNotification.A01, false) != C0RG.A0C || (threadKey = messengerRichResponseNotification.A00) == null) {
                        return;
                    }
                    C79113lz c79113lz2 = new C79113lz();
                    c79113lz2.A0A = new UserKey(EnumC27841Bf.FACEBOOK, "");
                    c79113lz2.A0E = messengerRichResponseNotification.A03;
                    ParticipantInfo participantInfoA002 = c79113lz2.A00();
                    C5QF c5qf2 = new C5QF();
                    c5qf2.A0D("");
                    C5QF.A00(c5qf2, messengerRichResponseNotification.A02);
                    c5qf2.A0V = threadKey;
                    c5qf2.A0L = participantInfoA002;
                    Message messageA0g2 = AbstractC93734aB.A0g(c5qf2);
                    C7Yf c7Yf3 = new C7Yf();
                    c7Yf3.A01 = messageA0g2;
                    A00(c7Yf3, new C4MI(), messengerRichResponseNotification, false);
                    return;
                }
                AnonymousClass535 anonymousClass5353 = (AnonymousClass535) this.A03.get();
                PushProperty pushProperty = messagingNotification.A03;
                if (messagingNotification instanceof MessengerCommunityChatNotification) {
                    MessengerCommunityChatNotification messengerCommunityChatNotification = (MessengerCommunityChatNotification) messagingNotification;
                    if (messengerCommunityChatNotification.A0J && messengerCommunityChatNotification.A0C == null) {
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0C(contextA00);
                        C273318u.A05(contextA00, 98777);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C24750yX.A0G(fbUserSessionA06, 0);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322783235624310L)) {
                            ThreadKey threadKey4 = messengerCommunityChatNotification.A03;
                            if (AnonymousClass535.A00(fbUserSessionA06, anonymousClass5353, threadKey4, messagingNotification, pushProperty, false) == C0RG.A0C) {
                                C4MI c4miA02 = messengerCommunityChatNotification.A02();
                                if (c4miA02 == null) {
                                    c4miA02 = new C4MI();
                                }
                                String str2 = messengerCommunityChatNotification.A0D;
                                if (str2 != null) {
                                    C79113lz c79113lz3 = new C79113lz();
                                    c79113lz3.A0A = C18N.A0a(str2);
                                    c79113lz3.A0E = null;
                                    ParticipantInfo participantInfoA003 = c79113lz3.A00();
                                    C5QF c5qf3 = new C5QF();
                                    c5qf3.A0D(((CommunityMessagingNotification) messengerCommunityChatNotification).A04);
                                    C5QF.A00(c5qf3, messengerCommunityChatNotification.A0A);
                                    c5qf3.A0V = threadKey4;
                                    c5qf3.A0L = participantInfoA003;
                                    Message messageA0g3 = AbstractC93734aB.A0g(c5qf3);
                                    C7Yf c7Yf4 = new C7Yf();
                                    c7Yf4.A01 = messageA0g3;
                                    A00(c7Yf4, c4miA02, messengerCommunityChatNotification, false);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            PageMessageNotification pageMessageNotification = (PageMessageNotification) messagingNotification;
            AnonymousClass535 anonymousClass5354 = (AnonymousClass535) this.A03.get();
            z = false;
            C24750yX.A0G(pageMessageNotification, 0);
            String str3 = pageMessageNotification.A05;
            String str4 = pageMessageNotification.A08;
            if (str3 == null) {
                return;
            }
            Context contextA002 = FbInjector.A00();
            C24750yX.A0C(contextA002);
            if (!str3.equals(AbstractC272018e.A07(contextA002, 66270)) || pageMessageNotification.A02 == null || str4 == null) {
                return;
            }
            ThreadKey threadKeyA0N = ThreadKey.A0N(Long.parseLong(str4), Long.parseLong(str3));
            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession3 = C19p.A07;
            if (AnonymousClass535.A00(C1BN.A06(interfaceC90234Iy2), anonymousClass5354, threadKeyA0N, pageMessageNotification, ((MessagingNotification) pageMessageNotification).A03, false) != C0RG.A0C) {
                return;
            }
            String str5 = pageMessageNotification.A02;
            FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
            C879747x c879747x = (C879747x) this.A00.get();
            C24750yX.A0G(fbUserSessionA062, 0);
            C879747x.A01(c879747x);
            synchronized (c879747x.A04) {
                c4mi = C879747x.A00(c879747x, str5);
            }
            if (c4mi.A04) {
                return;
            }
            ThreadKey threadKeyA0N2 = ThreadKey.A0N(Long.parseLong(pageMessageNotification.A08), Long.parseLong(pageMessageNotification.A05));
            C79113lz c79113lz4 = new C79113lz();
            c79113lz4.A0A = new UserKey(EnumC27841Bf.FACEBOOK, pageMessageNotification.A08);
            c79113lz4.A0E = null;
            ParticipantInfo participantInfoA004 = c79113lz4.A00();
            C5QF c5qf4 = new C5QF();
            c5qf4.A0D(str5);
            c5qf4.A0A(new SecretString(pageMessageNotification.A0B));
            c5qf4.A0V = threadKeyA0N2;
            c5qf4.A0L = participantInfoA004;
            Message message3 = new Message(c5qf4);
            c7Yf = new C7Yf();
            c7Yf.A01 = message3;
            messagingNotification2 = pageMessageNotification;
        }
        A00(c7Yf, c4mi, messagingNotification2, z);
    }

    @Override // p000X.HRF
    public String getName() {
        return "ChatHeadHandler";
    }
}
