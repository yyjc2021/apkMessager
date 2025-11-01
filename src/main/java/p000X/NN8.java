package p000X;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class NN8 {
    public static final NN8 A00 = new NN8();

    public static final C58472je A00(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        if (bundle.get("ad_id") == null) {
            return null;
        }
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(172);
        c58472jeA0H.A0A("key", "ad_id");
        c58472jeA0H.A0A("value", String.valueOf(bundle.get("ad_id")));
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(172);
        c58472jeA0H2.A0A("key", "iab_session_id");
        c58472jeA0H2.A0A("value", String.valueOf(bundle.get("iab_session_id")));
        C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(171);
        c58472jeA0H3.A0B("data", AbstractC16250gj.A1H(c58472jeA0H, c58472jeA0H2));
        return c58472jeA0H3;
    }

    public static final void A01(Activity activity, Integer num) {
        int i;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E != 0) {
            i = R.string._name_removed__res_0x7f140083;
            if (iA0E != 1) {
                i = R.string._name_removed__res_0x7f14007f;
            }
        } else {
            i = R.string._name_removed__res_0x7f140082;
        }
        AbstractC165607oQ.A1D(activity.getApplicationContext(), i, 1);
    }

    public final void A02(Bundle bundle, InterfaceC12540aG interfaceC12540aG, Integer num, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        AbstractC93764aE.A13(interfaceC12540aG, num, bundle);
        String string = bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        str4 = "";
        if (string == null) {
            string = "";
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(Property.SYMBOL_Z_ORDER_SOURCE, string));
        String string2 = bundle.getString("token_source");
        if (string2 == null) {
            string2 = "";
        }
        linkedHashMapA07.put("token_source", string2);
        long jA06 = AnonymousClass001.A06();
        long j = bundle.getLong("expiry_time");
        switch ((j == 0 ? C0RG.A00 : j < jA06 ? C0RG.A01 : C0RG.A0C).intValue()) {
            case 0:
                str5 = "UNAUTHENTICATED";
                break;
            case 1:
                str5 = "AUTH_EXPIRED";
                break;
            default:
                str5 = "AUTHENTICATED";
                break;
        }
        linkedHashMapA07.put("auth_state", str5);
        String string3 = bundle.getString("entry_point");
        if (string3 == null) {
            string3 = "";
        }
        linkedHashMapA07.put("entry_point", string3);
        String string4 = bundle.getString("experience_id");
        if (string4 == null) {
            string4 = "";
        }
        linkedHashMapA07.put("experience_id", string4);
        String string5 = bundle.getString("operation_type");
        linkedHashMapA07.put("operation_type", string5 != null ? string5 : "");
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "externally_linked_account_authentication_interactions");
        String string6 = bundle.getString("ad_id");
        if (string6 == null) {
            string6 = str4;
        }
        String string7 = bundle.getString("iab_session_id");
        if (string7 == null) {
            string7 = str4;
        }
        String string8 = bundle.getString("entry_point");
        String str7 = (string8 != null ? string8 : "").equals("universal_link") ? "BUY_WITH_PRIME_UNIVERSAL_LINK" : "BUY_WITH_PRIME";
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 1:
                    str6 = "LOGIN_URL_RECEIVED";
                    break;
                case 2:
                    str6 = "LOGIN_AUTH_CODE_RECEIVED";
                    break;
                case 3:
                    str6 = "LOGIN_ACCESS_TOKEN_RECEIVED";
                    break;
                case 4:
                    str6 = "LOGIN_CANCELED_BY_USER";
                    break;
                default:
                    str6 = "LOGIN_INTERNAL_ERROR";
                    break;
            }
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str6);
            c62112rgA0A.A7f("flow_name", str7);
            c62112rgA0A.A7f("ad_id", string6);
            c62112rgA0A.A7f("iab_session_id", string7);
            AbstractC22352AkD.A1E(c62112rgA0A, linkedHashMapA07);
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.A7f("error_type", str2);
            c62112rgA0A.A7f("error_stack_trace", str3);
            c62112rgA0A.Beo();
        }
    }
}
