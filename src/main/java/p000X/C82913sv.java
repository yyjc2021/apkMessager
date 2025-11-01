package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.3sv */
/* loaded from: classes3.dex */
public final class C82913sv {
    public final C0M4 A00;
    public final InterfaceC90164Io A03;
    public final boolean A04;
    public final C0M4 A02 = new C271818c(16518);
    public final C0M4 A01 = new C271818c(65570);

    public C82913sv() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A03 = interfaceC90164IoA08;
        this.A04 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36322594256866448L);
        this.A00 = new C271818c(68933);
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 9:
                return "TINCAN_TO_ARMADILLO_MIGRATION_HANDLER_ERROR";
            case 10:
                return "CHAT_HEAD_BUBBLE_NOTIFICATION_CHECKED";
            case 11:
                return "CHAT_HEAD_BUBBLE_NOTIFICATION_RECEIVED";
            case 12:
                return "CHAT_HEAD_BUBBLE_NOTIFICATION_SUPPRESSED";
            case 13:
                return "CHAT_HEAD_BUBBLE_NOTIFICATION_DISPLAYED";
            case 14:
                return "CHAT_HEAD_BUBBLE_NOTIFICATION_ERROR";
            case 15:
                return "ARMADILLO_NOTIFICATIONS_ONE_TO_ONE_SYNC_MESSAGE_RENDERED";
            case 16:
                return "ARMADILLO_NOTIFICATIONS_GROUP_SYNC_MESSAGE_RENDERED";
            case 17:
                return "ARMADILLO_NOTIFICATIONS_ONE_TO_ONE_RENDER_ERROR";
            case 18:
                return "ARMADILLO_NOTIFICATIONS_GROUP_RENDER_ERROR";
            case 19:
                return "ARMADILLO_NOTIFICATIONS_NOT_PRESENTED";
            case 20:
                return "ARMADILLO_NOTIFICATIONS_CLICKED";
            case 21:
                return "ARMADILLO_NOTIFICATIONS_PUSH_PAYLOAD_RECEIVED";
            case 22:
                return "ARMADILLO_NOTIFICATIONS_RECEIVED_WRONG_USER_NOTIFICATION";
            case 23:
                return "ARMADILLO_NOTIFICATIONS_PRESENT_CLIENT_NOTIFICATION_SYNCED";
            case 24:
                return "ARMADILLO_NOTIFICATIONS_SUPPRESSED";
            case 25:
                return "ARMADILLO_NOTIFICATIONS_PRESENT_CLIENT_NOTIFICATION_SUCCESS";
            case 26:
                return "ARMADILLO_NOTIFICATIONS_BG_WORKER_STARTED_SYNC";
            case 27:
                return "ARMADILLO_NOTIFICATIONS_BG_WORKER_SUCCESSFUL_SYNC";
            case 28:
                return "ARMADILLO_NOTIFICATIONS_BG_WORKER_WILL_RETRY_SYNC";
            case 29:
                return "ARMADILLO_NOTIFICATIONS_BG_WORKER_FAILED_SYNC";
            case 30:
                return "ARMADILLO_NOTIFICATIONS_BG_WORKER_CANCELLED_SYNC";
            case 31:
                return "ARMADILLO_NOTIFICATIONS_BG_USER_LOGGED_IN";
            case 32:
                return "ARMADILLO_NOTIFICATIONS_BG_USER_LOGGED_OUT";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "ARMADILLO_NOTIFICATIONS_NOTIFY_NEW_MESSAGE_ASYNC";
            case 34:
                return "ARMADILLO_NOTIFICATIONS_DISPATCH_NOTIFICATION_TO_HANDLER";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "ARMADILLO_NOTIFICATIONS_DEFAULT_MESSAGING_HANDLER_RECEIVED_NOTIF";
            default:
                return "ARMADILLO_NOTIFICATIONS_NOTIF_RENDERING_START";
        }
    }

    public static void A01(ThreadKey threadKey, C82913sv c82913sv, Integer num, String str, String str2, String str3) {
        boolean zA0Y = ThreadKey.A0Y(threadKey);
        if (zA0Y || c82913sv.A04) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c82913sv.A02.get()), C1OD.A02, "tincan_notifications_sync");
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A7f("event_type", A00(num));
                if (!zA0Y) {
                    C2L6 c2l6 = new C2L6(C38941mF.A00);
                    c2l6.A0s("is_om", true);
                    c62112rgA00.A7f("extra_info", c2l6.toString());
                }
                c62112rgA00.A7f(TraceFieldType.MsgId, str);
                c62112rgA00.A7f("error_info", str3);
                c62112rgA00.A7f("push_notif_id", str2);
                c62112rgA00.A6X("chat_head_bubble_type", 1L);
                c62112rgA00.Beo();
            }
        }
    }

    public static void A02(C82913sv c82913sv, AbstractC38141kx abstractC38141kx, Integer num, Long l, String str, String str2, String str3, String str4, String str5) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c82913sv.A02.get()), C1OD.A02, "tincan_notifications_sync");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("event_type", A00(num));
            if ("background_e2ee".equals(C17890lF.A00().A04())) {
                c62112rgA00.A7f("process", "bg-process");
            }
            c62112rgA00.A7f(TraceFieldType.MsgId, str);
            c62112rgA00.A7f("push_notif_id", str2);
            c62112rgA00.A7f("wa_push_id", str3);
            c62112rgA00.A7f("error_info", str4);
            c62112rgA00.A7f("exception_type", null);
            c62112rgA00.A7f("extra_info", abstractC38141kx != null ? abstractC38141kx.toString() : null);
            c62112rgA00.A6X("client_skew_time", Long.valueOf(l == null ? System.currentTimeMillis() : l.longValue()));
            c62112rgA00.A7f("offline_threading_id", str5);
            c62112rgA00.A6X("render_type", null);
            c62112rgA00.A7f("family_device_id", ((C30841Pv) c82913sv.A01.get()).A04(C1QL.A2l));
            c62112rgA00.Beo();
        }
    }

    public static void A03(C82913sv c82913sv, Integer num, String str) {
        if (C18N.A1X(C1CO.A03(), 72342423386006293L)) {
            A02(c82913sv, null, num, null, null, null, null, null, str);
        }
    }
}
