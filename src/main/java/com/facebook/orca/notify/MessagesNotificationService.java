package com.facebook.orca.notify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.FriendInstallNotification;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.TalkMessagingNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractServiceC44822L7e;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1DM;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C28051Cd;
import p000X.C3DC;
import p000X.C48c;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC83273tb;
import p000X.HRF;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class MessagesNotificationService extends AbstractServiceC44822L7e {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    static {
        C28051Cd c28051Cd = C1DM.A2X;
        A04 = C18N.A0S(c28051Cd, "debug_messenger_notificaiton_service_last_intent_action");
        A05 = C18N.A0S(c28051Cd, "debug_messenger_notificaiton_service_last_intent_timestamp");
    }

    public MessagesNotificationService() {
        super("MessagesNotificationService");
        this.A03 = C271818c.A00(49195);
        this.A00 = AbstractC93744aC.A0G();
        this.A01 = AbstractC93744aC.A0F();
        this.A02 = C271818c.A00(65750);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    @Override // p000X.AbstractServiceC44822L7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Intent intent) {
        MessagingNotification messagingNotification;
        MessagingNotification messagingNotification2;
        String strA0f;
        SwitchToFbAccountNotification switchToFbAccountNotification;
        C3DC.A00(this);
        if (intent == null) {
            long jA0E = C18P.A0E(this.A02);
            C0M4 c0m4 = this.A01;
            C18N.A0I(this.A00).DBI("MessagesNotificationServiceError", StringFormatUtil.formatStrLocaleSafe("Service was started with a null intent. Most Recent Intent's Action: %s,Time since last intent %s", C18N.A0Q(c0m4).BGI(A04, "<intent not found>"), Long.valueOf(jA0E - C18O.A06(C18N.A0Q(c0m4), A05))));
            return;
        }
        String action = intent.getAction();
        C48c c48cA0V = C18P.A0V(this.A01);
        c48cA0V.CkF(A04, action);
        c48cA0V.CkB(A05, C18P.A0E(this.A02));
        c48cA0V.commit();
        intent.getAction();
        MessagesNotificationManager messagesNotificationManager = (MessagesNotificationManager) this.A03.get();
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        if ("com.facebook.orca.notify.ACTION_NEW_MESSAGE".equals(action)) {
            try {
                NewMessageNotification newMessageNotification = (NewMessageNotification) intent.getParcelableExtra("notification");
                if (newMessageNotification != null) {
                    messagesNotificationManager.A09(fbUserSessionA02, newMessageNotification);
                    return;
                }
                return;
            } catch (Exception e) {
                C18N.A0I(this.A00).softReport("invalid_notification_parcelable", e);
                return;
            }
        }
        if ("com.facebook.orca.notify.ACTION_FAILED_SEND".equals(action) || "com.facebook.orca.notify.ACTION_STORY_FAILED_TO_UPLOAD".equals(action)) {
            Parcelable parcelableExtra = intent.getParcelableExtra("notification");
            Preconditions.checkNotNull(parcelableExtra);
            messagingNotification = (MessagingNotification) parcelableExtra;
            MessagesNotificationManager.A01(fbUserSessionA02, messagingNotification, messagesNotificationManager);
            C18O.A12(messagesNotificationManager.A02);
            messagingNotification2 = messagingNotification;
        } else {
            if ("com.facebook.orca.notify.ACTION_NEW_FRIEND_INSTALL".equals(action)) {
                Parcelable parcelableExtra2 = intent.getParcelableExtra("notification");
                Preconditions.checkNotNull(parcelableExtra2);
                messagesNotificationManager.A05(fbUserSessionA02, (FriendInstallNotification) parcelableExtra2);
                return;
            }
            if ("com.facebook.orca.notify.ACTION_P2P_PAYMENT".equals(action)) {
                Parcelable parcelableExtra3 = intent.getParcelableExtra("notification");
                Preconditions.checkNotNull(parcelableExtra3);
                messagesNotificationManager.A07(fbUserSessionA02, (PaymentNotification) parcelableExtra3);
                return;
            }
            if (!"com.facebook.orca.notify.ACTION_MISSED_CALL".equals(action)) {
                if ("com.facebook.orca.notify.ACTION_LOGGED_OUT_MESSAGE".equals(action)) {
                    Parcelable parcelableExtra4 = intent.getParcelableExtra("notification");
                    Preconditions.checkNotNull(parcelableExtra4);
                    messagesNotificationManager.A06(fbUserSessionA02, (LoggedOutMessageNotification) parcelableExtra4);
                    return;
                }
                if (AnonymousClass000.A00(51).equals(action)) {
                    C18O.A12(messagesNotificationManager.A02);
                    C0M4 c0m42 = messagesNotificationManager.A07;
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                    C28051Cd c28051Cd = MessagesNotificationManager.A0P;
                    if (C18N.A1W(fbSharedPreferencesA0Q, c28051Cd) || ((C1GO) messagesNotificationManager.A03.get()).A0J()) {
                        return;
                    }
                    AbstractC22359AkK.A1Q(C18P.A0V(c0m42), c28051Cd);
                    Context context = messagesNotificationManager.A00;
                    String string = context.getString(2132029333);
                    C0M4 c0m43 = messagesNotificationManager.A0A;
                    c0m43.get();
                    String string2 = context.getString(2132029330);
                    c0m43.get();
                    String string3 = context.getString(2132029331);
                    LoggedOutNotification loggedOutNotification = new LoggedOutNotification(EnumC83273tb.A3j, null);
                    loggedOutNotification.A02 = string;
                    loggedOutNotification.A00 = string2;
                    loggedOutNotification.A01 = string3;
                    switchToFbAccountNotification = loggedOutNotification;
                } else {
                    if ("com.facebook.orca.notify.ACTION_CLEAR_THREAD".equals(action)) {
                        ThreadKey threadKeyA0T = ECG.A0T(intent.getStringExtra("thread_key_string"));
                        String stringExtra = intent.getStringExtra("clear_reason");
                        if (threadKeyA0T != null) {
                            Preconditions.checkNotNull(stringExtra, "Reason for the thread notification to be cleared must not be null");
                            messagesNotificationManager.A04(fbUserSessionA02, threadKeyA0T, stringExtra);
                            return;
                        }
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_THREAD_CLEAR_CONFERENCE_CALL".equals(action)) {
                        ThreadKey threadKeyA0T2 = ECG.A0T(intent.getStringExtra("thread_key_string"));
                        if (threadKeyA0T2 != null) {
                            Iterator itA16 = ECI.A16(messagesNotificationManager);
                            while (itA16.hasNext()) {
                                ((HRF) itA16.next()).AFx(threadKeyA0T2);
                            }
                            return;
                        }
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_FRIEND_INSTALL".equals(action)) {
                        messagesNotificationManager.A0B(intent.getStringExtra("user_id"));
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_MESSENGER_MULTIPLE_ACCOUNTS_NEW_MESSAGES".equals(action)) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("multiple_accounts_user_ids");
                        if (stringArrayListExtra == null) {
                            stringArrayListExtra = AnonymousClass001.A0t();
                        }
                        Iterator itA162 = ECI.A16(messagesNotificationManager);
                        while (itA162.hasNext()) {
                            ((HRF) itA162.next()).AFh(stringArrayListExtra);
                        }
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_MESSAGE_REQUEST".equals(action)) {
                        Iterator itA163 = ECI.A16(messagesNotificationManager);
                        while (itA163.hasNext()) {
                            ((HRF) itA163.next()).AFe();
                        }
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_MULTIPLE_MESSAGE_REQUESTS".equals(action)) {
                        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("multiple_threadkeys");
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Iterator<String> it = stringArrayListExtra2.iterator();
                        while (it.hasNext()) {
                            ThreadKey threadKeyA0T3 = ECG.A0T(AnonymousClass001.A0h(it));
                            Preconditions.checkNotNull(threadKeyA0T3);
                            builderA0x.add((Object) threadKeyA0T3);
                        }
                        ImmutableList immutableListBuild = builderA0x.build();
                        Iterator itA164 = ECI.A16(messagesNotificationManager);
                        while (itA164.hasNext()) {
                            ((HRF) itA164.next()).AFf(immutableListBuild);
                        }
                        return;
                    }
                    if ("com.facebook.orca.notify.ACTION_CLEAR_ALL_NOTIFICATIONS".equals(action)) {
                        String stringExtra2 = intent.getStringExtra("clear_reason");
                        Preconditions.checkNotNull(stringExtra2);
                        messagesNotificationManager.A0A(stringExtra2);
                        return;
                    }
                    if (!"com.facebook.orca.notify.ACTION_MESSENGER_PROMOTION".equals(action) && !"com.facebook.orca.notify.ACTION_MESSENGER_STALE".equals(action)) {
                        if ("com.facebook.orca.notify.ACTION_MESSAGE_REQUEST".equals(action)) {
                            Parcelable parcelableExtra5 = intent.getParcelableExtra("notification");
                            Preconditions.checkNotNull(parcelableExtra5);
                            messagesNotificationManager.A08(fbUserSessionA02, (MessageRequestNotification) parcelableExtra5);
                            return;
                        }
                        if (!"com.facebook.orca.notify.ACTION_INTERNAL_MESSAGE".equals(action) && !"com.facebook.orca.notify.ACTION_PRE_REG_PUSH_MESSAGE".equals(action) && !"com.facebook.orca.notify.ACTION_MESSENGER_MULTIPLE_ACCOUNTS_NEW_MESSAGES".equals(action) && !"com.facebook.orca.notify.ACTION_MESSENGER_NEW_JOIN_REQUEST".equals(action)) {
                            if ("com.facebook.orca.notify.ACTION_FACEBOOK_LOGIN".equals(action)) {
                                String stringExtra3 = intent.getStringExtra("user_id");
                                String stringExtra4 = intent.getStringExtra("user_display_name");
                                String str = ((FbUserSessionImpl) fbUserSessionA02).A00;
                                if (!C18P.A1Q(81920) || Objects.equal(stringExtra3, str)) {
                                    return;
                                }
                                C18O.A12(messagesNotificationManager.A02);
                                boolean zIsEmpty = TextUtils.isEmpty(stringExtra4);
                                Context context2 = messagesNotificationManager.A00;
                                if (zIsEmpty) {
                                    strA0f = context2.getString(2132033835);
                                    C18960nH.A03(MessagesNotificationManager.class, "handleFacebookLogin: userDisplayName is null");
                                } else {
                                    strA0f = C18O.A0f(context2, stringExtra4, 2132033834);
                                }
                                String string4 = context2.getString(2132018603);
                                String string5 = context2.getString(2132033833);
                                SwitchToFbAccountNotification switchToFbAccountNotification2 = new SwitchToFbAccountNotification(EnumC83273tb.A3d, null);
                                switchToFbAccountNotification2.A02 = string4;
                                switchToFbAccountNotification2.A01 = strA0f;
                                switchToFbAccountNotification2.A00 = string5;
                                switchToFbAccountNotification = switchToFbAccountNotification2;
                            } else {
                                if ("com.facebook.orca.notify.ACTION_CLEAR_SWITCH_TO_FB_ACCOUNT_NOTIFICATION".equals(action)) {
                                    Iterator itA165 = ECI.A16(messagesNotificationManager);
                                    while (itA165.hasNext()) {
                                        ((HRF) itA165.next()).AFv();
                                    }
                                    return;
                                }
                                if (!"com.facebook.orca.notify.ACTION_EVENT_REMINDER".equals(action)) {
                                    if ("com.facebook.orca.notify.ACTION_FAILED_SET_PROFILE_PICTURE".equals(action)) {
                                        messagesNotificationManager.A03(fbUserSessionA02);
                                        return;
                                    }
                                    if ("com.facebook.orca.notify.ACTION_CLEAR_FAILED_PROFILE_PICTURE_UPLOAD".equals(action)) {
                                        Iterator itA166 = ECI.A16(messagesNotificationManager);
                                        while (itA166.hasNext()) {
                                            ((HRF) itA166.next()).AFV();
                                        }
                                        return;
                                    }
                                    if (!"com.facebook.orca.notify.MESSENGER_MONTAGE_FIRST_POST".equals(action) && !"com.facebook.orca.notify.MESSENGER_MONTAGE_MESSAGE_EXPIRING".equals(action) && !"com.facebook.orca.notify.MESSENGER_MONTAGE_MESSAGE_VIEWING_STATUS".equals(action) && !"com.facebook.orca.notify.MESSENGER_MONTAGE_DAILY_DIGEST".equals(action) && !"com.facebook.orca.notify.ACTION_MESSAGE_REACTION".equals(action)) {
                                        if ("com.facebook.orca.notify.ACTION_NOTES".equals(action) || "com.facebook.orca.notify.ACTION_BIC_CONSENT_REQUEST_NOTIFICATION".equals(action)) {
                                            MessagingNotification messagingNotification3 = (MessagingNotification) intent.getParcelableExtra("notification");
                                            messagingNotification = messagingNotification3;
                                            if (messagingNotification3 == null) {
                                                return;
                                            }
                                        } else if ("com.facebook.talk.notify.ACTION_TALK_NOTIFICATION".equals(action)) {
                                            try {
                                                Bundle extras = intent.getExtras();
                                                if (extras != null) {
                                                    intent.getAction();
                                                    extras.size();
                                                    Iterator itA0z = AnonymousClass001.A0z(extras);
                                                    while (itA0z.hasNext()) {
                                                        extras.get(AnonymousClass001.A0h(itA0z));
                                                    }
                                                    TalkMessagingNotification talkMessagingNotification = (TalkMessagingNotification) extras.getParcelable("notification");
                                                    if (talkMessagingNotification != null) {
                                                        talkMessagingNotification.toString();
                                                    } else {
                                                        C18960nH.A0F("TalkMessagingNotification", "Notification is null in the intent extras");
                                                    }
                                                } else {
                                                    C18960nH.A0F("TalkMessagingNotification", "Intent extras are null");
                                                }
                                            } catch (Exception e2) {
                                                C18960nH.A0Q("TalkMessagingNotification", e2, "Error logging notification data");
                                            }
                                            MessagingNotification messagingNotification4 = (MessagingNotification) intent.getParcelableExtra("notification");
                                            messagingNotification = messagingNotification4;
                                            if (messagingNotification4 == null) {
                                                C18N.A0I(messagesNotificationManager.A06).DBI("TalkMessagingNotification - MessagesNotificationManager.notifyTalkMessage:", "null notification");
                                                return;
                                            }
                                        } else {
                                            if (!"com.facebook.orca.notify.ACTION_MESSAGING_NOTIFICATION".equals(action)) {
                                                return;
                                            }
                                            Parcelable parcelableExtra6 = intent.getParcelableExtra("notification");
                                            Preconditions.checkNotNull(parcelableExtra6);
                                            messagingNotification = (MessagingNotification) parcelableExtra6;
                                        }
                                        MessagesNotificationManager.A01(fbUserSessionA02, messagingNotification, messagesNotificationManager);
                                        C18O.A12(messagesNotificationManager.A02);
                                        messagingNotification2 = messagingNotification;
                                    }
                                }
                            }
                        }
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                messagingNotification2 = switchToFbAccountNotification;
            }
        }
        MessagesNotificationManager.A00(fbUserSessionA02, messagingNotification2, messagesNotificationManager);
    }
}
