package p000X;

import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.5JW */
/* loaded from: classes4.dex */
public final class C5JW {
    public static final C5JX A01 = new C5JX();
    public final C273418w A00 = C273518x.A00(16518);

    public static final void A00(C5JW c5jw, CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c5jw.A00), C18M.A00(1173));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(communityMessagingNotificationsLoggerModel.A01, "action");
            String str = communityMessagingNotificationsLoggerModel.A09;
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("event", str);
            String str2 = communityMessagingNotificationsLoggerModel.A0A;
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("mid", str2);
            String str3 = communityMessagingNotificationsLoggerModel.A08;
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA0A.A7f("community_notification_id", str3);
            String str4 = communityMessagingNotificationsLoggerModel.A0C;
            if (str4 == null) {
                str4 = "";
            }
            c62112rgA0A.A7f("notification_id", str4);
            String str5 = communityMessagingNotificationsLoggerModel.A0B;
            if (str5 == null) {
                str5 = "";
            }
            c62112rgA0A.A7f("notification_type", str5);
            c62112rgA0A.A5q(communityMessagingNotificationsLoggerModel.A02, "surface");
            Map mapA0E = communityMessagingNotificationsLoggerModel.A00;
            if (mapA0E == null) {
                mapA0E = C05A.A0E();
            }
            c62112rgA0A.A6Z("extra", mapA0E);
            c62112rgA0A.A6X("thread_id", Long.valueOf(AbstractC93754aD.A0A(communityMessagingNotificationsLoggerModel.A07)));
            c62112rgA0A.A6X("community_id", Long.valueOf(AbstractC93754aD.A0A(communityMessagingNotificationsLoggerModel.A04)));
            c62112rgA0A.A6X("group_id", Long.valueOf(AbstractC93754aD.A0A(communityMessagingNotificationsLoggerModel.A05)));
            Long l = communityMessagingNotificationsLoggerModel.A06;
            c62112rgA0A.A6X("sender_id", Long.valueOf(l != null ? l.longValue() : 0L));
            String str6 = communityMessagingNotificationsLoggerModel.A0D;
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str6 != null ? str6 : "");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(MessagingNotification messagingNotification) {
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA00;
        if (!(messagingNotification instanceof CommunityMessagingNotification) || (communityMessagingNotificationsLoggerModelA00 = CommunityMessagingNotificationsLoggerModel.A0E.A00(messagingNotification.A03())) == null) {
            return;
        }
        String str = communityMessagingNotificationsLoggerModelA00.A0D;
        CNX cnx = communityMessagingNotificationsLoggerModelA00.A02;
        Long l = communityMessagingNotificationsLoggerModelA00.A04;
        Long l2 = communityMessagingNotificationsLoggerModelA00.A05;
        A00(this, new CommunityMessagingNotificationsLoggerModel(communityMessagingNotificationsLoggerModelA00.A01, cnx, null, l, communityMessagingNotificationsLoggerModelA00.A07, l2, communityMessagingNotificationsLoggerModelA00.A06, "notification_rendering_request_success", str, communityMessagingNotificationsLoggerModelA00.A0B, communityMessagingNotificationsLoggerModelA00.A08, communityMessagingNotificationsLoggerModelA00.A0C, communityMessagingNotificationsLoggerModelA00.A0A, communityMessagingNotificationsLoggerModelA00.A00));
    }
}
