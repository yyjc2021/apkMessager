package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.5JV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5JV {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final C0M4 A06 = new C271818c(66068);
    public final C0M4 A07 = new C271818c(65687);

    public static Long A00(FbUserSession fbUserSession) {
        if (!C18P.A1Q(98344)) {
            return null;
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str = fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04) {
            return null;
        }
        return C18O.A0c(str);
    }

    public static String A01(Map map) {
        return map.containsKey("notif_type") ? (String) map.get("notif_type") : "";
    }

    @NeverInline
    public static void A02(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, FbUserSession fbUserSession) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", A00(fbUserSession));
        c62112rg.Beo();
    }

    public static void A03(AbstractC09640Lv abstractC09640Lv, C5JV c5jv, String str) {
        abstractC09640Lv.A07("notification_tray_action", str);
        abstractC09640Lv.A07("notification_state", "success");
        abstractC09640Lv.A03("notification_has_quick_action", Boolean.valueOf(((C2AO) c5jv.A06.get()).A0D()));
    }

    @NeverInline
    public static boolean A04(C5JV c5jv) {
        return ((C2AO) c5jv.A06.get()).A09();
    }

    public static boolean A05(C5JV c5jv, String str) {
        Boolean bool = (Boolean) AbstractC272018e.A05(98344);
        if (NotificationType.A5m.A00(str)) {
            return true;
        }
        return NotificationType.A5e.A00(str) && bool.booleanValue() && C18N.A1X(C18N.A0N(((C2AO) c5jv.A06.get()).A00), 18298927209389081L);
    }

    public void A06(FbUserSession fbUserSession, PushProperty pushProperty) {
        String str;
        String str2;
        String str3;
        String str4;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_notification_tray_action_impression");
        if (pushProperty == null || (str = pushProperty.A0D) == null) {
            str = "";
        }
        if (A04(this) && A05(this, str) && c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_notification");
            C7DI c7di = new C7DI();
            if (pushProperty == null || (str2 = pushProperty.A0A) == null) {
                str2 = "";
            }
            c7di.A07("notification_message_id", str2);
            if (pushProperty == null || (str3 = pushProperty.A0H) == null) {
                str3 = "";
            }
            c7di.A07("notification_sender_id", str3);
            if (pushProperty == null || (str4 = pushProperty.A08) == null) {
                str4 = "";
            }
            c7di.A07("notification_delivery_id", str4);
            c7di.A07("notification_type", str);
            A03(c7di, this, "add");
            A02(c7di, c62112rgA0A, fbUserSession);
        }
    }

    public void A07(FbUserSession fbUserSession, PushProperty pushProperty, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_notif_push_handler_impression");
        if (A04(this)) {
            String str3 = pushProperty.A0D;
            if (A05(this, str3 != null ? str3 : "") && c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, "business_inbox_notification");
                C7DF c7df = new C7DF();
                c7df.A07("notification_push_handler", AbstractC10760Rg.A0k(str, "_", str2));
                String str4 = pushProperty.A0A;
                if (str4 == null) {
                    str4 = "";
                }
                c7df.A07("notification_message_id", str4);
                if (str3 == null) {
                    str3 = "";
                }
                c7df.A07("notification_type", str3);
                String str5 = pushProperty.A08;
                if (str5 == null) {
                    str5 = "";
                }
                c7df.A07("notification_delivery_id", str5);
                c7df.A07("notification_state", "abnormal");
                A02(c7df, c62112rgA0A, fbUserSession);
            }
        }
    }

    public void A08(PushProperty pushProperty) {
        String str;
        String str2;
        String str3;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_sync_notification_impression");
        if (A04(this)) {
            if (pushProperty == null || (str = pushProperty.A0D) == null) {
                str = "";
            }
            if (A05(this, str) && c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, "business_inbox_notification");
                C7DK c7dk = new C7DK();
                if (pushProperty == null || (str2 = pushProperty.A0A) == null) {
                    str2 = "";
                }
                c7dk.A07("notification_message_id", str2);
                if (pushProperty == null || (str3 = pushProperty.A0D) == null) {
                    str3 = "";
                }
                c7dk.A07("notification_type", str3);
                c62112rgA0A.A7h(c7dk, "event_data");
                c62112rgA0A.Beo();
            }
        }
    }
}
