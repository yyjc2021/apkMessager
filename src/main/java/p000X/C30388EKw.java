package p000X;

import android.content.Intent;
import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.EKw */
/* loaded from: classes7.dex */
public final class C30388EKw {
    public static final void A00(String str, String str2, String str3, String str4, String str5) throws JSONException {
        C24750yX.A0C(GHE.A00.A01(C34773Gf5.A00));
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
        C24750yX.A0G(interfaceC12540aGA00, 1);
        C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) interfaceC12540aGA00, C1OD.A02, "wearable_foa_notification_delivery"), 222);
        if (c56332fO.A00.isSampled()) {
            c56332fO.A0C("action", str);
            c56332fO.A0B("client_timestamp_ms", Long.valueOf(jCurrentTimeMillis));
            c56332fO.A0C("push_id", str2);
            c56332fO.A0C("message_id", str3);
            c56332fO.A0C("error", str4);
            JSONObject jSONObject = new JSONObject();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                jSONObject.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
            }
            String string = jSONObject.toString();
            C24750yX.A0C(string);
            c56332fO.A0C(Location.EXTRAS, string);
            c56332fO.A0C("uuid", str5);
            c56332fO.Beo();
        }
    }

    public final void A01(Intent intent, String str) throws JSONException {
        C24750yX.A0G(str, 2);
        String action = intent.getAction();
        if (action != null && action.hashCode() == 1142886164 && action.equals("com.facebook.stella.ipc.messenger.ACTION_INCOMING_MESSAGE")) {
            A00("foa_send_notif_failed", intent.getStringExtra("push_id"), intent.getStringExtra("messenger_message_id"), str, intent.getStringExtra("logging_uuid"));
        } else {
            A02(intent, str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Intent intent, String str) throws JSONException {
        String action;
        String str2;
        String action2 = intent.getAction();
        if (action2 != null) {
            switch (action2.hashCode()) {
                case -1551326476:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_REVOKE_MESSAGE")) {
                        A00("foa_revoke_notif", intent.getStringExtra("messenger_thread_id"), intent.getStringExtra("messenger_message_id"), str, null);
                        return;
                    }
                    break;
                case -1549350201:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_GROUP_THREADS_CHANGE_EVENT")) {
                        str2 = null;
                        action = "foa_group_threads_change";
                        break;
                    }
                    break;
                case -814812433:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_CALL_ENGINE_STATE")) {
                        A00("foa_call_engine_state", null, intent.getStringExtra(TraceFieldType.RequestID), str, null);
                        return;
                    }
                    break;
                case -747763178:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_CALL_STATE")) {
                        str2 = null;
                        action = "foa_call_state";
                        break;
                    }
                    break;
                case -137035184:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_CONTACT_CHANGE_EVENT")) {
                        str2 = null;
                        action = "foa_contact_change";
                        break;
                    }
                    break;
                case 1076397649:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_INCOMING_CALL")) {
                        str2 = null;
                        action = "foa_incoming_call";
                        break;
                    }
                    break;
                case 1142886164:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_INCOMING_MESSAGE")) {
                        A00("foa_send_notif", intent.getStringExtra("push_id"), intent.getStringExtra("messenger_message_id"), str, intent.getStringExtra("logging_uuid"));
                        return;
                    }
                    break;
                case 2050355068:
                    if (action2.equals("com.facebook.stella.ipc.messenger.ACTION_MISSED_CALL")) {
                        str2 = null;
                        action = "foa_missed_call";
                        break;
                    }
                    break;
            }
            action = intent.getAction();
            if (action != null) {
                return;
            }
            C18960nH.A0F("WearableMessageAnalyticsEventLogger", AbstractC10760Rg.A0Z("unknown action is logged: ", action));
            str2 = null;
        } else {
            action = intent.getAction();
            if (action != null) {
            }
        }
        A00(action, str2, str2, str, str2);
    }
}
