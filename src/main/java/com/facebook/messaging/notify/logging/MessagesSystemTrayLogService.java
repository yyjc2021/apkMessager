package com.facebook.messaging.notify.logging;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC18180ln;
import p000X.AbstractC33001b8;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30188ECf;
import p000X.C5JQ;
import p000X.C5JT;
import p000X.C5JV;
import p000X.C5JW;
import p000X.C62112rg;
import p000X.C7DI;
import p000X.C82823sl;
import p000X.C83503uD;
import p000X.C83523uF;
import p000X.C86203zr;
import p000X.CNX;
import p000X.CO7;
import p000X.InterfaceC12540aG;
import p000X.L9B;

/* loaded from: classes4.dex */
public final class MessagesSystemTrayLogService extends L9B {
    public final C273418w A00;
    public final C273418w A01;

    public MessagesSystemTrayLogService() {
        super("MessagesSystemTrayLogService");
        this.A01 = C273518x.A00(3);
        this.A00 = C273518x.A00(100514);
    }

    private final void A00(Intent intent, Integer num, int i) {
        if (num.intValue() == 1) {
            sendBroadcast(intent);
        } else {
            intent.addFlags(i);
            AbstractC93754aD.A0c(this.A01).A0B(this, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00b6 A[SYNTHETIC] */
    @Override // p000X.L9B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(Intent intent) throws Exception {
        String string;
        Integer numValueOf;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int i2;
        String str;
        String str2;
        int iA04 = C0DX.A04(1807859484);
        if (intent != null) {
            AbstractC33001b8.A00(this);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                string = extras.getString("event_type_extra");
                numValueOf = Integer.valueOf(extras.getInt("notif_android_id"));
            } else {
                string = null;
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                String string2 = extras.getString("notif_android_tag");
                C83503uD c83503uDA00 = C83503uD.A00(fbUserSessionA02);
                if ("messaging_notification_dismiss_from_tray".equals(string)) {
                    C5JQ c5jq = (C5JQ) this.A00.A00.get();
                    C24750yX.A0G(fbUserSessionA02, 0);
                    Object obj = extras.get("event_params");
                    Map map = obj instanceof Map ? (Map) obj : null;
                    ThreadKey threadKeyA0Q = ThreadKey.A0Q(extras.getString("notif_android_tag"), true);
                    C82823sl c82823sl = (C82823sl) c5jq.A04.A00.get();
                    c82823sl.A00.A00("notif_dismiss_from_tray");
                    if (map != null) {
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c82823sl.A08.A00.get()), C1OD.A02, "notif_dismiss_from_tray");
                        if (c62112rgA00.isSampled()) {
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                String strA0i = AnonymousClass001.A0i(entryA13);
                                switch (strA0j.hashCode()) {
                                    case -1690722221:
                                        str2 = "message_id";
                                        if (!strA0j.equals(str2)) {
                                            break;
                                        } else {
                                            c62112rgA00.A7f(str2, strA0i);
                                            break;
                                        }
                                    case -1187973399:
                                        str2 = "notif_type";
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                    case -947822266:
                                        str2 = "delivery_id";
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                    case -896505829:
                                        str2 = Property.SYMBOL_Z_ORDER_SOURCE;
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                    case -219794336:
                                        str2 = "push_id";
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                    case 32190309:
                                        str2 = "sender_id";
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                    case 1167367133:
                                        str2 = "client_notif_type";
                                        if (!strA0j.equals(str2)) {
                                        }
                                        break;
                                }
                            }
                            c62112rgA00.Beo();
                        }
                    }
                    c5jq.A02.A00.get();
                    C5JT c5jt = (C5JT) c5jq.A07.A00.get();
                    Map map2 = map;
                    C5JT.A03(threadKeyA0Q, c5jt, "notification_dismissed", null, null, null, null, map2);
                    if (map != null && (str = (String) map.get("extra_survey_shown")) != null && Boolean.parseBoolean(str)) {
                        C5JT.A03(threadKeyA0Q, c5jt, "notification_survey_dismissed", null, null, null, null, map2);
                    }
                    C5JV c5jv = (C5JV) c5jq.A00.A00.get();
                    if (map != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_notification_tray_action_impression");
                        String strA01 = C5JV.A01(map);
                        if (C5JV.A04(c5jv) && C5JV.A05(c5jv, strA01) && c62112rgA0A.isSampled()) {
                            C62112rg.A06(c62112rgA0A, "business_inbox_notification");
                            C7DI c7di = new C7DI();
                            c7di.A07("notification_message_id", AbstractC93764aE.A0a("message_id", map));
                            c7di.A07("notification_sender_id", AbstractC93764aE.A0a("sender_id", map));
                            c7di.A07("notification_delivery_id", AbstractC93764aE.A0a("delivery_id", map));
                            c7di.A07("notification_type", strA01);
                            C5JV.A03(c7di, c5jv, "dismiss");
                            C5JV.A02(c7di, c62112rgA0A, fbUserSessionA02);
                        }
                    }
                    C5JW c5jw = (C5JW) c5jq.A01.A00.get();
                    CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA00 = CommunityMessagingNotificationsLoggerModel.A0E.A00(map);
                    if (communityMessagingNotificationsLoggerModelA00 != null) {
                        C5JW.A00(c5jw, new CommunityMessagingNotificationsLoggerModel(communityMessagingNotificationsLoggerModelA00.A01, CNX.NOTIFICATION_LEFT_SWIPE, null, communityMessagingNotificationsLoggerModelA00.A04, communityMessagingNotificationsLoggerModelA00.A07, communityMessagingNotificationsLoggerModelA00.A05, communityMessagingNotificationsLoggerModelA00.A06, "notification_dismiss", "notification_clear_button", communityMessagingNotificationsLoggerModelA00.A0B, communityMessagingNotificationsLoggerModelA00.A08, communityMessagingNotificationsLoggerModelA00.A0C, communityMessagingNotificationsLoggerModelA00.A0A, communityMessagingNotificationsLoggerModelA00.A00));
                    }
                    C30188ECf c30188ECf = (C30188ECf) c5jq.A06.A00.get();
                    if (map != null) {
                        String str3 = (String) map.get("thread_key");
                        Long lA0g = str3 != null ? AbstractC18180ln.A0g(str3) : null;
                        String str4 = (String) map.get("client_notif_type");
                        if (lA0g != null && str4 != null && C30188ECf.A01(c30188ECf, str4)) {
                            C30188ECf.A00(CO7.A0N, c30188ECf, str4, 113, 1, 16, lA0g.longValue());
                        }
                    }
                    C83523uF c83523uF = c83503uDA00.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c83523uF.A0B;
                    c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onNotificationDismissed");
                    try {
                        if (C83523uF.A01(c83523uF)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onNotificationDismissed");
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        if (C83523uF.A00(c83523uF)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onNotificationDismissed");
                            try {
                                try {
                                    ((C86203zr) c83523uF.A00.A00.A00.get()).A02(string2, iIntValue);
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        c1ye.A00();
                        Intent intent2 = (Intent) extras.getParcelable("redirect_intent");
                        if (intent2 != null) {
                            int i3 = extras.getInt("redirect_type");
                            A00(intent2, i3 != 1 ? i3 != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01, 0);
                        }
                    } catch (Throwable th2) {
                        c1ye.A00();
                        throw th2;
                    }
                } else if ("messaging_notification_click_from_tray".equals(string)) {
                    Parcelable parcelable = extras.getParcelable("redirect_intent");
                    if (parcelable != null) {
                        Intent intent3 = (Intent) parcelable;
                        ((C5JQ) C273418w.A0D(this.A00)).A01(intent3, extras, fbUserSessionA02, "MessagesSystemTrayLogService");
                        c83503uDA00.A04(string2, (HashMap) extras.get("event_params"), iIntValue);
                        int i4 = extras.getInt("redirect_type");
                        A00(intent3, i4 != 1 ? i4 != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01, 335544320);
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 2083911834;
                    }
                } else if ("messaging_notification_click_from_action_view".equals(string)) {
                    c83503uDA00.A04(string2, (HashMap) extras.get("event_params"), iIntValue);
                    Intent intent4 = (Intent) extras.getParcelable("redirect_intent");
                    if (intent4 != null) {
                        int i5 = extras.getInt("redirect_type");
                        Integer num = i5 != 1 ? i5 != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01;
                        A00(intent4, num, num != C0RG.A01 ? 335544320 : 0);
                    }
                    NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(string2, iIntValue);
                    }
                }
                i2 = 334143836;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -185845374;
            }
            C0DX.A0A(i, iA04);
            throw illegalStateExceptionA0P;
        }
        i2 = -1641965837;
        C0DX.A0A(i2, iA04);
    }
}
