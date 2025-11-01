package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONObject;

/* renamed from: X.4IW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4IW {
    public final InterfaceC12540aG A00;
    public final FbUserSession A01;
    public final C126315ww A02;

    public C4IW(InterfaceC12540aG interfaceC12540aG, FbUserSession fbUserSession, C126315ww c126315ww) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC12540aG, 2);
        C24750yX.A0G(c126315ww, 3);
        this.A01 = fbUserSession;
        this.A00 = interfaceC12540aG;
        this.A02 = c126315ww;
    }

    public void A00(Integer num, String str, String str2, String str3, JSONObject jSONObject) {
        String str4;
        String string = null;
        C24750yX.A0G(num, 3);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) this.A00, C1OD.A02, "tincan_notifications_sync");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f(TraceFieldType.MsgId, null);
            c62112rgA00.A7f("push_notif_id", str);
            c62112rgA00.A7f("wa_push_id", str2);
            switch (num.intValue()) {
                case 0:
                    str4 = "ARMADILLO_NOTIFICATIONS_PUSH_PAYLOAD_RECEIVED";
                    break;
                case 1:
                    str4 = "ARMADILLO_NOTIFICATIONS_PUSH_PAYLOAD_IGNORED";
                    break;
                case 2:
                    str4 = "ARMADILLO_NOTIFICATIONS_PUSH_PAYLOAD_WARNING";
                    break;
                case 3:
                    str4 = "ARMADILLO_NOTIFICATIONS_PUSH_PAYLOAD_ERROR";
                    break;
                case 4:
                    str4 = "ARMADILLO_NOTIFICATIONS_SERVICE_LAUNCHER_INITIATED";
                    break;
                case 5:
                    str4 = "ARMADILLO_NOTIFICATIONS_STOP_SERVICE";
                    break;
                default:
                    str4 = "ARMADILLO_NOTIFICATIONS_RECEIVED_WRONG_USER_NOTIFICATION";
                    break;
            }
            c62112rgA00.A7f("event_type", str4);
            c62112rgA00.A7f("error_info", str3);
            c62112rgA00.A7f("exception_type", null);
            if (num != C0RG.A00) {
                if (jSONObject != null) {
                }
                c62112rgA00.A7f("extra_info", string);
                c62112rgA00.A6X("client_skew_time", Long.valueOf(System.currentTimeMillis()));
                c62112rgA00.Beo();
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C126315ww c126315ww = this.A02;
            jSONObject.put(TraceFieldType.NetworkType, c126315ww.A01());
            jSONObject.put("is_connection_slow", c126315ww.A02());
            string = jSONObject.toString();
            c62112rgA00.A7f("extra_info", string);
            c62112rgA00.A6X("client_skew_time", Long.valueOf(System.currentTimeMillis()));
            c62112rgA00.Beo();
        }
    }

    public final void A01(String str, String str2, String str3) {
        C24750yX.A0G(str3, 2);
        A00(C0RG.A0N, str, str2, str3, null);
    }

    public C4IW() {
    }
}
