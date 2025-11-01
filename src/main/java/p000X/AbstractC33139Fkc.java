package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Fkc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33139Fkc {
    public static final String A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        JSONObject jSONObjectA153 = AnonymousClass001.A15();
        try {
            jSONObjectA153.put("is_magic_thread", true);
        } catch (JSONException unused) {
        }
        try {
            jSONObjectA152.put("product_extras", new EZP("XMSGMagicMessengerExtras", jSONObjectA153).A00);
        } catch (JSONException unused2) {
        }
        try {
            jSONObjectA152.put("product_type", PiB.A0O.toString());
        } catch (JSONException unused3) {
        }
        try {
            jSONObjectA15.put("product_params", jSONObjectA152);
        } catch (JSONException unused4) {
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
