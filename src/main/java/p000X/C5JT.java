package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.MessengerE2EEUnopenedXmaReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReadReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReplyReminderDigestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5JT */
/* loaded from: classes4.dex */
public final class C5JT {
    public final C273418w A00 = C273518x.A00(16518);

    public static final String A00(ThreadKey threadKey) {
        if (threadKey == null) {
            return "UNKNOWN_THREAD_TYPE";
        }
        C2M9 c2m9 = threadKey.A06;
        return (c2m9 == null || c2m9.ordinal() != 12) ? AbstractC77253iK.A00(threadKey).toString() : "SECURE_MESSAGE_OVER_WA_ONE_TO_ONE";
    }

    @NeverInline
    public static final void A01(ThreadKey threadKey, C5JT c5jt, String str) {
        A04(c5jt, str, XplatRemoteAsset.UNKNOWN, AbstractC93734aB.A15(threadKey), C18O.A0g(threadKey), A00(threadKey), null, null, null, null, null);
    }

    public static final void A02(ThreadKey threadKey, C5JT c5jt, String str, String str2) {
        String strA0g = C18O.A0g(threadKey);
        if (strA0g == null) {
            strA0g = XplatRemoteAsset.UNKNOWN;
        }
        A04(c5jt, str, XplatRemoteAsset.UNKNOWN, str2, strA0g, A00(threadKey), null, null, null, null, null);
    }

    public static final void A03(ThreadKey threadKey, C5JT c5jt, String str, String str2, String str3, String str4, String str5, Map map) {
        String strValueOf;
        String str6 = str4;
        String str7 = str3;
        String str8 = str2;
        String strA00 = str5;
        if (map != null) {
            Object obj = map.get("client_notif_type");
            String str9 = (String) map.get(map.containsKey("extra_rr_sender_id") ? "extra_rr_sender_id" : "sender_id");
            String str10 = (String) map.get("message_id");
            String str11 = (String) map.get("notif_type");
            String str12 = (String) map.get("extra_data");
            if (threadKey == null || (strValueOf = String.valueOf(threadKey.A0w())) == null) {
                strValueOf = str9;
            }
            if (str5 == null) {
                if (threadKey != null) {
                    strA00 = A00(threadKey);
                } else {
                    strA00 = "SECURE_MESSAGE_OVER_WA_ONE_TO_ONE";
                    if (!AbstractC18140lj.A0c(NotificationType.A51.toString(), str11, true) && !AbstractC18140lj.A0c(NotificationType.A52.toString(), str11, true)) {
                        strA00 = AbstractC18140lj.A0c(NotificationType.A4S.toString(), str11, true) ? "ONE_TO_ONE" : AbstractC18140lj.A0c(NotificationType.A4T.toString(), str11, true) ? "GROUP" : "UNKNOWN_THREAD_TYPE";
                    }
                }
            }
            if (str2 == null) {
                str8 = (String) map.get("reply_reminder_type");
            }
            if (str3 == null) {
                str7 = (String) map.get("unread_thread_keys");
            }
            if (str4 == null) {
                str6 = (String) map.get("notif_id");
            }
            if (C24750yX.areEqual(EnumC83273tb.A2d.toString(), obj) || C24750yX.areEqual(EnumC83273tb.A3H.toString(), obj) || C24750yX.areEqual(EnumC83273tb.A02.toString(), obj) || C24750yX.areEqual(EnumC83273tb.A3D.toString(), obj) || C24750yX.areEqual(EnumC83273tb.A3C.toString(), obj)) {
                A04(c5jt, str, str10, str9, strValueOf, strA00, null, str8, str7, str6, str12);
            }
        }
    }

    public static final void A04(C5JT c5jt, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c5jt.A00), C18M.A00(1727));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", str);
            c62112rgA0A.A7f("message_id", str2);
            c62112rgA0A.A7f("sender_id", str3);
            c62112rgA0A.A7f("thread_key", str4);
            c62112rgA0A.A7f("thread_type", str5);
            c62112rgA0A.A7f("failed_rule", str6);
            c62112rgA0A.A7f("type", str7);
            c62112rgA0A.A7f("unread_thread_keys", str8);
            c62112rgA0A.A7f("notif_id", str9);
            c62112rgA0A.A7f("failed_rule_extra_data", str10);
            c62112rgA0A.Beo();
        }
    }

    public final void A05(ThreadKey threadKey, String str, String str2, String str3, String str4) {
        String strA0g;
        if (threadKey == null || (strA0g = C18O.A0g(threadKey)) == null) {
            strA0g = XplatRemoteAsset.UNKNOWN;
        }
        A04(this, "notification_received", XplatRemoteAsset.UNKNOWN, str, strA0g, A00(threadKey), null, str2, null, str3, str4);
    }

    public final void A06(ThreadKey threadKey, String str, String str2, String str3, String str4, String str5) {
        String strA0g;
        if (threadKey == null || (strA0g = C18O.A0g(threadKey)) == null) {
            strA0g = XplatRemoteAsset.UNKNOWN;
        }
        A04(this, "notification_ineligible_client", XplatRemoteAsset.UNKNOWN, str2, strA0g, A00(threadKey), str, str3, null, str4, str5);
    }

    public final void A07(MessagingNotification messagingNotification) {
        String str;
        HashMap mapA03;
        ThreadKey threadKey;
        String str2;
        String str3;
        String str4;
        String str5;
        EnumC83273tb enumC83273tb = messagingNotification.A02;
        if (enumC83273tb == EnumC83273tb.A2d) {
            MessengerMessageReminderNotification messengerMessageReminderNotification = (MessengerMessageReminderNotification) messagingNotification;
            PushProperty pushProperty = ((MessagingNotification) messengerMessageReminderNotification).A03;
            str = pushProperty != null ? pushProperty.A0C : null;
            mapA03 = messengerMessageReminderNotification.A03();
            threadKey = messengerMessageReminderNotification.A00;
            str2 = messengerMessageReminderNotification.A01.stringValue;
            str5 = null;
            str4 = "notification_shown";
            str3 = null;
        } else {
            if (enumC83273tb == EnumC83273tb.A3H) {
                ReplyReminderDigestNotification replyReminderDigestNotification = (ReplyReminderDigestNotification) messagingNotification;
                PushProperty pushProperty2 = replyReminderDigestNotification.A01;
                str = pushProperty2 != null ? pushProperty2.A0C : null;
                mapA03 = replyReminderDigestNotification.A03();
                threadKey = replyReminderDigestNotification.A00;
                str2 = replyReminderDigestNotification.A03;
                str5 = replyReminderDigestNotification.A05;
                str3 = null;
            } else {
                if (enumC83273tb == EnumC83273tb.A3C) {
                    ReadReplyReminderNotification readReplyReminderNotification = (ReadReplyReminderNotification) messagingNotification;
                    PushProperty pushProperty3 = readReplyReminderNotification.A01;
                    str = pushProperty3 != null ? pushProperty3.A0C : null;
                    mapA03 = readReplyReminderNotification.A03();
                    threadKey = readReplyReminderNotification.A00;
                    str2 = readReplyReminderNotification.A03;
                } else if (enumC83273tb == EnumC83273tb.A02) {
                    BackgroundAccountReplyReminderNotification backgroundAccountReplyReminderNotification = (BackgroundAccountReplyReminderNotification) messagingNotification;
                    PushProperty pushProperty4 = backgroundAccountReplyReminderNotification.A00;
                    str = pushProperty4 != null ? pushProperty4.A0C : null;
                    mapA03 = backgroundAccountReplyReminderNotification.A03();
                    str2 = backgroundAccountReplyReminderNotification.A02;
                    threadKey = null;
                    str3 = "SECURE_MESSAGE_OVER_WA_ONE_TO_ONE";
                    str4 = "notification_shown";
                    str5 = null;
                } else {
                    if (enumC83273tb != EnumC83273tb.A3D) {
                        return;
                    }
                    MessengerE2EEUnopenedXmaReminderNotification messengerE2EEUnopenedXmaReminderNotification = (MessengerE2EEUnopenedXmaReminderNotification) messagingNotification;
                    PushProperty pushProperty5 = messengerE2EEUnopenedXmaReminderNotification.A01;
                    str = pushProperty5 != null ? pushProperty5.A0C : null;
                    mapA03 = messengerE2EEUnopenedXmaReminderNotification.A03();
                    threadKey = messengerE2EEUnopenedXmaReminderNotification.A00;
                    str2 = messengerE2EEUnopenedXmaReminderNotification.A04;
                }
                str5 = null;
                str3 = "SECURE_MESSAGE_OVER_WA_ONE_TO_ONE";
            }
            str4 = "notification_shown";
        }
        A03(threadKey, this, str4, str2, str5, str, str3, mapA03);
    }

    @NeverInline
    public final void A08(boolean z, String str) {
        A04(this, z ? "setting_turned_on" : "setting_turned_off", null, null, null, null, null, str, null, null, null);
    }
}
