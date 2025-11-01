package p000X;

import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.Ptu */
/* loaded from: classes10.dex */
public final class C52816Ptu {
    public InterfaceC56076RvQ A00;
    public String A01;

    public final void A00(P12 p12, Integer num, String str, String str2, Throwable th, Map map) {
        Long lValueOf;
        String str3;
        C24750yX.A0G(num, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (p12 != null) {
            if (map != null) {
                linkedHashMapA10.putAll(map);
            }
            linkedHashMapA10.put("snapshot_type", Q8Y.A00(p12.A02));
            str3 = p12.A05;
            lValueOf = Long.valueOf(p12.A00);
        } else {
            lValueOf = null;
            str3 = null;
        }
        A01(num, null, lValueOf, str3, str, str2, th, null, linkedHashMapA10);
    }

    public final void A01(Integer num, Integer num2, Long l, String str, String str2, String str3, Throwable th, Map map, Map map2) {
        String str4;
        C24750yX.A0G(num, 0);
        InterfaceC56076RvQ interfaceC56076RvQ = this.A00;
        if (interfaceC56076RvQ != null) {
            try {
                HashMap mapA0w = AnonymousClass001.A0w();
                String str5 = this.A01;
                if (str5 != null) {
                    mapA0w.put("waterfall_id", str5);
                }
                if (str2 != null) {
                    mapA0w.put("uploaded_media_id", str2);
                }
                if (str != null) {
                    mapA0w.put("player_session_id", str);
                }
                JSONObject jSONObjectA15 = map2 == null ? AnonymousClass001.A15() : new JSONObject(map2);
                if (l != null) {
                    jSONObjectA15.put("timestamp_us", String.valueOf(l.longValue()));
                }
                if (num2 != null) {
                    jSONObjectA15.put("snapshot_type", Q8Y.A00(num2));
                }
                if (jSONObjectA15.length() > 0) {
                    AbstractC93744aC.A1M(jSONObjectA15, "snapshot_reference", mapA0w);
                }
                if (th != null) {
                    String message = th.getMessage();
                    if (message != null) {
                        mapA0w.put("error_message", message);
                    }
                    mapA0w.put("error_stack_trace", Log.getStackTraceString(th));
                }
                if (str3 != null) {
                    String str6 = (String) mapA0w.get("error_message");
                    if (str6 != null) {
                        str3 = AbstractC10760Rg.A0k(str3, ": ", str6);
                    }
                    mapA0w.put("error_message", str3);
                }
                if (map != null) {
                    AbstractC93744aC.A1M(new JSONObject(map), "error_params", mapA0w);
                }
                switch (num.intValue()) {
                    case 0:
                        str4 = "media_accuracy_client_generic_error";
                        break;
                    case 1:
                        str4 = "media_accuracy_capturer_intermediate";
                        break;
                    case 2:
                        str4 = "media_accuracy_capturer_completed";
                        break;
                    case 3:
                        str4 = "media_accuracy_capturer_failed";
                        break;
                    case 4:
                        str4 = "media_accuracy_effects_burner_completed";
                        break;
                    case 5:
                        str4 = "media_accuracy_effects_burner_failed";
                        break;
                    case 6:
                        str4 = "media_accuracy_uploader_started";
                        break;
                    case 7:
                        str4 = "media_accuracy_uploader_completed";
                        break;
                    case 8:
                        str4 = "media_accuracy_uploader_failed";
                        break;
                    case 9:
                        str4 = "media_accuracy_uploader_cancelled";
                        break;
                    case 10:
                        str4 = "media_accuracy_uploader_skipped";
                        break;
                    case 11:
                        str4 = "media_accuracy_audio_recorder_started";
                        break;
                    case 12:
                        str4 = "media_accuracy_audio_recorder_completed";
                        break;
                    default:
                        str4 = "media_accuracy_audio_recorder_failed";
                        break;
                }
                interfaceC56076RvQ.logEvent(str4, mapA0w);
            } catch (Throwable unused) {
            }
        }
    }
}
