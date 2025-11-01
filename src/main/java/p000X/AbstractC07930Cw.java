package p000X;

import android.content.Context;

/* renamed from: X.0Cw */
/* loaded from: classes.dex */
public abstract class AbstractC07930Cw {
    public static C11T A00(Context context, C07870Cq c07870Cq, Integer num) {
        return c07870Cq.A00(context, AbstractC10760Rg.A0Z("rti.mqtt.", A01(num)));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "analytics";
            case 2:
                return "fbns_notification_store";
            case 3:
                return "fbns_state";
            case 4:
                return "flags";
            case 5:
                return "ids";
            case 6:
                return "keypair";
            case 7:
                return "oxygen_fbns_config";
            case 8:
                return "registrations";
            case 9:
                return "retry";
            case 10:
                return "gk";
            case 11:
                return "mqtt_radio_active_time";
            case 12:
                return "token_store";
            case 13:
                return "runtime_params";
            case 14:
                return "mqtt_debug";
            case 15:
                return "mqtt_config";
            case 16:
                return "mqtt_last_host";
            case 17:
                return "third_party_auth_pn_config";
            case 18:
                return "third_party_auth_sig_config";
            default:
                return "address";
        }
    }
}
