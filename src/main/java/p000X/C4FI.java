package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4FI, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4FI {
    public static long A00 = -1;
    public static final RealtimeSinceBootClock A01;

    static {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        A01 = realtimeSinceBootClock;
    }

    public static final HashMap A00(C4IW c4iw, PushInfraMetaData pushInfraMetaData, Boolean bool, Boolean bool2, Integer num, String str, String str2, String str3, Map map) {
        JSONObject jSONObject;
        String str4;
        String str5;
        long j = A00;
        long jNow = j != -1 ? (A01.now() - j) / 10000 : -1L;
        A00 = A01.now();
        if (str == null) {
            C18960nH.A0E("AdvancedCryptoTransportPushNotificationHandler", "Notification jsonParams string is null. Ignore the push payload.");
            c4iw.A01(null, null, "Notification jsonParams string is null. Ignore the push payload.");
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            C18960nH.A0H("AdvancedCryptoTransportPushNotificationHandler", "Unable to parse json string", e);
            jSONObject = null;
            c4iw.A01(null, null, "Unable to parse json string");
        }
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("PushNotifID");
        String strOptString2 = jSONObject.optString("wa_push_id");
        if (strOptString == null || strOptString.length() == 0) {
            C18960nH.A0E("AdvancedCryptoTransportPushNotificationHandler", "PushNotifId param is invalid.");
            c4iw.A00(C0RG.A0C, strOptString, strOptString2, "PushNotifId param is invalid.", null);
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            C18960nH.A0E("AdvancedCryptoTransportPushNotificationHandler", "wa_push_id param is invalid.");
            c4iw.A00(C0RG.A0C, strOptString, null, "wa_push_id param is invalid.", null);
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_silent", false);
        String strOptString3 = jSONObject.optString("tid");
        String strOptString4 = jSONObject.optString("atid");
        String strOptString5 = jSONObject.optString("payload");
        HashMap map2 = new HashMap();
        if (strOptString5 == null || strOptString5.length() == 0) {
            C18960nH.A0F("AdvancedCryptoTransportPushNotificationHandler", "payload is missing.");
            c4iw.A00(C0RG.A0C, strOptString, strOptString2, "payload is missing.", null);
        } else {
            A01(c4iw, strOptString5, strOptString, strOptString2, map2);
        }
        map2.put("wa_push_id", strOptString2);
        map2.put("push_notif_id", strOptString);
        map2.put("silent_push", String.valueOf(zOptBoolean));
        if (jSONObject.has("envelope_type")) {
            map2.put("envelope_type", jSONObject.getString("envelope_type"));
        }
        if (strOptString4 != null && strOptString4.length() != 0) {
            map2.put("atid", strOptString4);
        }
        if (strOptString3 != null && strOptString3.length() != 0) {
            map2.put("thread_id", strOptString3);
        }
        if (jSONObject.has("usecase")) {
            map2.put("usecase", jSONObject.getString("usecase"));
        }
        if (pushInfraMetaData != null && (str5 = pushInfraMetaData.A0E) != null) {
            map2.put("pinid", str5);
        }
        if (str2 != null) {
            String str6 = str2;
            int iHashCode = str2.hashCode();
            if (iHashCode != 2046232) {
                if (iHashCode != 2151297) {
                    str4 = iHashCode == 65705644 ? "FBNS_LITE" : "FBNS";
                }
                if (str2.equals(str4)) {
                    str6 = "fbns";
                }
            } else if (str2.equals("C2DM")) {
                str6 = "fcm";
            }
            map2.put("push_source", str6);
        }
        if (bool2 != null) {
            map2.put("is_notif_cold_start", bool2.toString());
        }
        map2.toString();
        String strOptString6 = jSONObject.optString("shh");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("silent_push", zOptBoolean);
            if (str2 != null) {
                jSONObject2.put("push_source", str2);
            }
            jSONObject2.put("received_time_bucket", jNow);
            if (num != null) {
                jSONObject2.put("priority_diff", num.intValue());
            }
            if (bool != null) {
                jSONObject2.put("is_background", bool.booleanValue());
            }
            if (strOptString6 != null && strOptString6.length() != 0) {
                jSONObject2.put("is_vanish_mode", strOptString6);
            }
            if (strOptString4 != null && strOptString4.length() != 0) {
                jSONObject2.put("atid", strOptString4);
            }
            String str7 = pushInfraMetaData != null ? pushInfraMetaData.A0E : null;
            if (str7 != null && str7.length() != 0) {
                jSONObject2.put("push_infra_notif_id", str7);
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e2) {
            C18960nH.A0R("AdvancedCryptoTransportPushNotificationHandler", e2, "Failed to add extraInfo");
        }
        jSONObject2.toString();
        c4iw.A00(C0RG.A00, strOptString, strOptString2, null, jSONObject2);
        String strOptString7 = jSONObject.optString("u");
        if (strOptString7 != null && strOptString7.length() != 0 && str3 != null && !strOptString7.equals(str3)) {
            c4iw.A00(C0RG.A0u, strOptString, strOptString2, null, jSONObject2);
        }
        return map2;
    }

    public static final void A01(C4IW c4iw, String str, String str2, String str3, HashMap map) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                C24750yX.A0C(itKeys);
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    String strOptString = jSONObject.optString(strA0h);
                    C24750yX.A0C(strOptString);
                    if (strA0h != null && strA0h.length() != 0 && strOptString.length() != 0) {
                        map.put(strA0h, strOptString);
                    }
                }
            } catch (JSONException e) {
                String strA0Z = AbstractC10760Rg.A0Z("Failed to parse payload: ", str);
                C18960nH.A0H("AdvancedCryptoTransportPushNotificationHandler", strA0Z, e);
                if (c4iw != null) {
                    c4iw.A01(str2, str3, strA0Z);
                }
            }
        }
    }
}
