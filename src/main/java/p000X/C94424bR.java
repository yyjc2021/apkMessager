package p000X;

import com.facebook.proxygen.TraceEventType;

/* renamed from: X.4bR */
/* loaded from: classes4.dex */
public final class C94424bR {
    public final C273418w A00 = C273518x.A00(16518);

    public static final String A00(Integer num) {
        if (num == null) {
            return null;
        }
        switch (num.intValue()) {
            case 0:
                return TraceEventType.Push;
            case 1:
                return "sync";
            case 2:
                return "sync_msg";
            case 3:
                return "push_fcm";
            case 4:
                return "push_fbns";
            case 5:
                return "push_mqtt";
            case 6:
                return "sync_iris";
            default:
                return null;
        }
    }

    public static final void A01(C94424bR c94424bR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c94424bR.A00.A00.get()), C1OD.A02, "messaging_notification_event");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("notif_id", str5);
            c62112rgA00.A7f("message_id", str3);
            c62112rgA00.A7f("notif_event", str2);
            c62112rgA00.A7f("carrier", null);
            c62112rgA00.A7f("channel", str6);
            c62112rgA00.A7f("notif_type", str);
            c62112rgA00.A7f("extra_info", str10);
            c62112rgA00.A7f("message_type_id", str7);
            c62112rgA00.A7f("unified_notif_type", str8);
            c62112rgA00.A7f("pi_nid", str9);
            c62112rgA00.A7f("recipient_id", str4);
            c62112rgA00.Beo();
        }
    }

    public final void A02(Integer num, String str, String str2, String str3, String str4) {
        A01(this, str, "notif_engine_processing_app_layer_stage", str2, null, str3, A00(num), null, null, null, str4);
    }

    public final void A03(Integer num, String str, String str2, String str3, String str4, String str5) {
        A04(num, str, str2, str3, null, str4, null, null, null, str5);
    }

    public final void A04(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        A01(this, str, str2, str3, str4, str5, A00(num), str6, str7, str8, str9);
    }

    public final void A05(String str) {
        A01(this, "notes", "notif_rich_status_note_loading", null, null, null, TraceEventType.Push, null, null, null, str);
    }
}
