package p000X;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.MiV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47461MiV {
    public static final C57L A00(String str) throws JSONException {
        JSONObject jSONObjectA18 = C18N.A18(str);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (jSONObjectA18.has("generic_data")) {
            jSONObjectA15 = jSONObjectA18.getJSONObject("generic_data");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator<String> itKeys = jSONObjectA15.keys();
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            mapA0w.put(strA0h, jSONObjectA15.getString(strA0h));
        }
        return new C57L(AbstractC44810L6p.A0r("user_id", jSONObjectA18), AbstractC44810L6p.A0r("auth_token", jSONObjectA18), AbstractC44810L6p.A0r("account_type", jSONObjectA18), mapA0w, EnumC1081956b.valueOf(AbstractC44810L6p.A0r("app_source", jSONObjectA18)), EnumC1082056c.valueOf(AbstractC44810L6p.A0r("credential_source", jSONObjectA18)));
    }
}
