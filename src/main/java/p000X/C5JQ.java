package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.proxygen.TraceEventType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.5JQ */
/* loaded from: classes4.dex */
public final class C5JQ {
    public final C273418w A04 = C273518x.A00(82986);
    public final C273418w A02 = C273318u.A00(65956);
    public final C273418w A07 = C273318u.A00(100515);
    public final C273418w A05 = C273318u.A00(100469);
    public final C273418w A08 = C273318u.A00(131170);
    public final C273418w A00 = C273518x.A00(49272);
    public final C273418w A09 = C273318u.A00(98564);
    public final C273418w A01 = C273318u.A00(83072);
    public final C273418w A06 = C273318u.A00(100341);
    public final C273418w A0A = C273318u.A00(69058);
    public final C273418w A03 = C273518x.A00(66011);

    public static void A00(FbUserSession fbUserSession, C273418w c273418w, MessagingNotification messagingNotification) {
        ((C5JQ) c273418w.A00.get()).A02(fbUserSession, messagingNotification);
    }

    public final void A01(Intent intent, Bundle bundle, FbUserSession fbUserSession, String str) throws Exception {
        String string;
        Uri data;
        List<String> pathSegments;
        C24750yX.A0G(fbUserSession, 0);
        Map mapA02 = null;
        String action = intent != null ? intent.getAction() : null;
        if (bundle != null) {
            mapA02 = C07260Aa.A02(bundle.get("event_params"));
            string = bundle.getString("notif_android_tag");
            if (intent != null && (data = intent.getData()) != null && (pathSegments = data.getPathSegments()) != null && pathSegments.size() == 1 && mapA02 != null) {
                String str2 = pathSegments.get(0);
                if (TextUtils.isDigitsOnly(str2)) {
                    mapA02.put("thread_key", str2);
                }
            }
        } else {
            string = null;
        }
        A04(fbUserSession, action, str, string, mapA02);
    }

    public final void A02(FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93744aC.A0K(this.A04).A0F(fbUserSession, messagingNotification, null, 0);
        C273418w.A0G(this.A02);
        ((C5JT) C273418w.A0D(this.A07)).A07(messagingNotification);
        ((C5JV) C273418w.A0D(this.A00)).A06(fbUserSession, messagingNotification.A03);
        C126335wy.A00(this.A05, messagingNotification).A00.A06((short) 2);
        ((C5JW) C273418w.A0D(this.A01)).A01(messagingNotification);
        C30188ECf c30188ECf = (C30188ECf) C273418w.A0D(this.A06);
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        String strA17 = AbstractC93734aB.A17("thread_key", mapA03);
        Long lA0g = strA17 != null ? AbstractC18180ln.A0g(strA17) : null;
        String str = (String) mapA03.get("client_notif_type");
        if (lA0g == null || str == null || !C30188ECf.A01(c30188ECf, str)) {
            return;
        }
        C30188ECf.A00(CO7.A0R, c30188ECf, str, 111, 2, 67, lA0g.longValue());
    }

    public final void A03(FbUserSession fbUserSession, MessagingNotification messagingNotification, String str, int i) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93744aC.A0K(this.A04).A0F(fbUserSession, messagingNotification, str, i);
        C273418w.A0G(this.A02);
        ((C5JT) C273418w.A0D(this.A07)).A07(messagingNotification);
        ((C5JV) C273418w.A0D(this.A00)).A06(fbUserSession, messagingNotification.A03);
        C126335wy.A00(this.A05, messagingNotification).A00.A06((short) 2);
        ((C5JW) C273418w.A0D(this.A01)).A01(messagingNotification);
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(FbUserSession fbUserSession, String str, String str2, String str3, Map map) throws Exception {
        Long lA0g;
        String str4;
        String upperCase;
        String str5;
        Long lA0g2;
        String str6;
        if (map != null && str != null) {
            map.put("debug_info", str);
        }
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(str3, true);
        C82823sl c82823sl = (C82823sl) this.A04.A00.get();
        c82823sl.A00.A00("notif_click_from_tray");
        if (map != null) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c82823sl.A08.A00.get()), C1OD.A02, "notif_click_from_tray");
            if (c62112rgA00.isSampled()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str7 = (String) entry.getKey();
                    String str8 = (String) entry.getValue();
                    switch (str7.hashCode()) {
                        case -1840544998:
                            str6 = "debug_info";
                            break;
                        case -1690722221:
                            if (str7.equals("message_id")) {
                                c62112rgA00.A7f("message_id", str8);
                            } else {
                                continue;
                            }
                        case -1187973399:
                            str6 = "notif_type";
                            break;
                        case -947822266:
                            str6 = "delivery_id";
                            break;
                        case -896505829:
                            if (str7.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str8);
                            } else {
                                continue;
                            }
                        case -219794336:
                            if (str7.equals("push_id")) {
                                c62112rgA00.A7f("push_id", str8);
                            } else {
                                continue;
                            }
                        case 32190309:
                            str6 = "sender_id";
                            break;
                        case 1167367133:
                            str6 = "client_notif_type";
                            break;
                    }
                    if (str7.equals(str6)) {
                        c62112rgA00.A7f(str6, str8);
                    }
                }
                c62112rgA00.A7f("call_site", str2);
                c62112rgA00.Beo();
            }
            String str9 = (String) map.get("ai_sub_id");
            String str10 = (String) map.get("MSYS_THREAD_KEY_ID_LONG");
            if (str9 != null) {
                long j = str10 != null ? Long.parseLong(str10) : Long.MIN_VALUE;
                Long lA0g3 = AbstractC18180ln.A0g(str9);
                C27834D8r c27834D8r = (C27834D8r) C273418w.A0D(c82823sl.A05);
                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c27834D8r.A01), "messenger_ai_task_client_event"), 96);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A08(EnumC40070Izk.A06, "event");
                    c56332fO.A08(C4SO.A02, "task_name");
                    c56332fO.A0B("thread_fbid", Long.valueOf(j));
                    c56332fO.A08(EnumC26019CNt.NOTIFICATION, "surface_type");
                    c56332fO.A0D("feedback_reasons", null);
                    c56332fO.A08(null, "entity_type");
                    c56332fO.A0B("creation_session_id", null);
                    c56332fO.A0B("session_id", C18N.A0l(C18P.A06(c27834D8r.A00.A01)));
                    c56332fO.A08(null, "action_label");
                    c56332fO.A0B(AbstractC22351AkC.A00(194), lA0g3);
                    c56332fO.Beo();
                }
            }
            EnumC110885Ia enumC110885IaA00 = AbstractC156347Uu.A00((String) map.get(Property.SYMBOL_Z_ORDER_SOURCE));
            String str11 = (String) map.get("message_type_id");
            String str12 = (String) map.get("unified_notif_type");
            String str13 = (String) map.get("push_infra_notif_id");
            C94424bR c94424bR = (C94424bR) c82823sl.A0B.A00.get();
            EnumC110885Ia enumC110885Ia = EnumC110885Ia.A03;
            c94424bR.A04(C5JR.A00(enumC110885IaA00), C24750yX.areEqual(enumC110885Ia.toString(), map.get(Property.SYMBOL_Z_ORDER_SOURCE)) ? "secure_message" : "open_message", "notif_clicked", (String) map.get("message_id"), null, (String) map.get("push_id"), str11, str12, str13, null);
            if (enumC110885Ia == enumC110885IaA00) {
                C82913sv.A02(c82823sl.A0I, null, C0RG.A0D, null, (String) map.get("message_id"), (String) map.get("push_id"), null, null, null);
            }
        }
        this.A02.A00.get();
        C5JT.A03(threadKeyA0Q, (C5JT) this.A07.A00.get(), "notification_tapped", null, null, null, null, map);
        C5JV c5jv = (C5JV) this.A00.A00.get();
        if (map != null) {
            String strA01 = C5JV.A01(map);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_notification_tray_action_impression");
            if (C5JV.A04(c5jv) && C5JV.A05(c5jv, strA01)) {
                c5jv.A05 = false;
                c5jv.A04 = false;
                c5jv.A00 = AbstractC93764aE.A0a("message_id", map);
                c5jv.A03 = AbstractC93764aE.A0a("sender_id", map);
                c5jv.A01 = AbstractC93764aE.A0a("delivery_id", map);
                c5jv.A02 = strA01;
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "business_inbox_notification");
                    C7DI c7di = new C7DI();
                    c7di.A07("notification_message_id", c5jv.A00);
                    c7di.A07("notification_sender_id", c5jv.A03);
                    c7di.A07("notification_delivery_id", c5jv.A01);
                    c7di.A07("notification_type", C5JV.A01(map));
                    C5JV.A03(c7di, c5jv, "click");
                    C5JV.A02(c7di, c62112rgA0A, fbUserSession);
                }
            }
        }
        C4N9 c4n9 = (C4N9) this.A08.A00.get();
        C0M4 c0m4 = this.A03.A00;
        Object obj = ((FbUserSessionImpl) ((C19p) c0m4.get()).A02()).A00;
        if (map == null) {
            C4N9.A00(c4n9, null, TraceEventType.Push, null, null, null, null, null, null, "no notif data");
        } else {
            String str14 = (String) map.get("notif_type");
            if (str14 == null) {
                str14 = (String) map.get("client_notif_type");
            }
            String strA0c = (String) map.get("push_id");
            if (strA0c == null) {
                strA0c = AnonymousClass001.A0c("pnid", map);
            }
            String str15 = (String) map.get("uid");
            if (str15 != null) {
                boolean z = str15.equals(obj);
                Boolean boolValueOf = Boolean.valueOf(z);
                if (z) {
                    str15 = obj;
                }
                C4N9.A00(c4n9, boolValueOf, TraceEventType.Push, str14, str15, strA0c, (String) map.get("message_id"), (String) map.get("sender_id"), (String) map.get("thread_key"), null);
            }
        }
        C30192ECj c30192ECj = (C30192ECj) this.A09.A00.get();
        FbUserSession fbUserSessionA02 = ((C19p) c0m4.get()).A02();
        C24750yX.A0G(fbUserSessionA02, 0);
        if (map != null && map.containsKey("notif_type") && NotificationType.A5o.A00((String) map.get("notif_type"))) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA02;
            if (!fbUserSessionImpl.A04 && (lA0g2 = AbstractC18180ln.A0g(fbUserSessionImpl.A00)) != null) {
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_inbox_reminder_notification_click");
                if (c62112rgA0A2.isSampled()) {
                    C62112rg.A06(c62112rgA0A2, "business_inbox_message_reminder");
                    C7DC c7dc = new C7DC();
                    c7dc.A07("reminder_notification_content_variant", C30192ECj.A00(c30192ECj));
                    c62112rgA0A2.A7h(c7dc, "event_data");
                    c62112rgA0A2.A6X("page_id", lA0g2);
                    c62112rgA0A2.Beo();
                }
            }
        }
        C5JW c5jw = (C5JW) this.A01.A00.get();
        AnonymousClass793 anonymousClass793 = CommunityMessagingNotificationsLoggerModel.A0E;
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA00 = anonymousClass793.A00(map);
        if (communityMessagingNotificationsLoggerModelA00 != null) {
            C5JW.A00(c5jw, communityMessagingNotificationsLoggerModelA00);
        }
        C271918d c271918d = new C271918d(83048);
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA002 = anonymousClass793.A00(map);
        if (communityMessagingNotificationsLoggerModelA002 != null) {
            Integer num = communityMessagingNotificationsLoggerModelA002.A03;
            String string = num != null ? num.toString() : null;
            String str16 = communityMessagingNotificationsLoggerModelA002.A0C;
            if (str16 == null) {
                str16 = "";
            }
            C03R c03rA17 = C18N.A17("notification_id", str16);
            String str17 = communityMessagingNotificationsLoggerModelA002.A0B;
            LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, C18N.A17("notification_type", str17 != null ? str17 : ""));
            if (string != null) {
                linkedHashMapA07.put("join_behavior", string);
            }
            ((C22724AqU) c271918d.get()).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityMessagingNotificationsLoggerModelA002.A04), String.valueOf(communityMessagingNotificationsLoggerModelA002.A05), String.valueOf(communityMessagingNotificationsLoggerModelA002.A07), null, "notification", "messenger", "notification_click", null, null, linkedHashMapA07));
        }
        C30188ECf c30188ECf = (C30188ECf) this.A06.A00.get();
        String str18 = null;
        if (map == null || (str5 = (String) map.get("thread_key")) == null) {
            lA0g = null;
            if (map == null) {
                str4 = null;
            }
            upperCase = "";
            if (!upperCase.equals("PUBLIC_DISCOVERABLE_BROADCAST_CHAT_NOTIFICATION") || C30188ECf.A01(c30188ECf, str4)) {
                C273418w.A0C(c30188ECf.A02).markerStart(947010271, "notifType", str18);
            }
            if (lA0g != null && str4 != null && C30188ECf.A01(c30188ECf, str4)) {
                C30188ECf.A00(CO7.A0R, c30188ECf, str4, 114, 1, 67, lA0g.longValue());
            }
            C187478rr c187478rr = (C187478rr) this.A0A.A00.get();
            if (map == null && "page_missed_call".equals(map.get("notif_type"))) {
                ThreadKey threadKeyA0Q2 = ThreadKey.A0Q(str3, true);
                String strValueOf = threadKeyA0Q2 == null ? null : String.valueOf(threadKeyA0Q2.A05);
                if (C187478rr.A01(c187478rr)) {
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), "page_rtc_missed_call_notification_click");
                    if (c62112rgA0A3.isSampled()) {
                        if (strValueOf == null) {
                            strValueOf = "";
                        }
                        c62112rgA0A3.A7f("page_id", strValueOf);
                        c62112rgA0A3.A6Z("extra_info", null);
                        c62112rgA0A3.Beo();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        lA0g = AbstractC18180ln.A0g(str5);
        str4 = (String) map.get("client_notif_type");
        str18 = (String) map.get("notif_type");
        if (str18 != null) {
            upperCase = str18.toUpperCase(Locale.ROOT);
            C24750yX.A0C(upperCase);
        } else {
            upperCase = "";
        }
        if (!upperCase.equals("PUBLIC_DISCOVERABLE_BROADCAST_CHAT_NOTIFICATION")) {
            C273418w.A0C(c30188ECf.A02).markerStart(947010271, "notifType", str18);
        }
        if (lA0g != null) {
            C30188ECf.A00(CO7.A0R, c30188ECf, str4, 114, 1, 67, lA0g.longValue());
        }
        C187478rr c187478rr2 = (C187478rr) this.A0A.A00.get();
        if (map == null) {
        }
    }
}
