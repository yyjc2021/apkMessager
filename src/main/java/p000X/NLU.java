package p000X;

import com.google.common.base.MoreObjects;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NLU {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public static NLU A00(JSONObject jSONObject) throws JSONException {
        ArrayList arrayListA0u;
        NLU nlu = new NLU();
        nlu.A01 = A01("appsite", jSONObject);
        nlu.A02 = A01("appsite_url", jSONObject);
        nlu.A06 = A01("package", jSONObject);
        if (jSONObject.has("key_hashes")) {
            JSONArray jSONArray = jSONObject.getJSONArray("key_hashes");
            arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                AbstractC44813L6s.A1B(arrayListA0u, jSONArray, i);
            }
        } else {
            arrayListA0u = AnonymousClass001.A0t();
        }
        nlu.A07 = arrayListA0u;
        nlu.A05 = A01("market_uri", jSONObject);
        nlu.A03 = A01("fallback_url", jSONObject);
        nlu.A00 = A01("app_name", jSONObject);
        nlu.A04 = A01("is_app_link", jSONObject);
        return nlu;
    }

    public static String A01(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("appsite", this.A01);
        stringHelper.add("appsite_url", this.A02);
        stringHelper.add("package", this.A06);
        stringHelper.add("market_uri", this.A05);
        stringHelper.add("fallback_url", this.A03);
        stringHelper.add("app_name", this.A00);
        return AbstractC44813L6s.A0e(stringHelper, this.A04, "is_app_link");
    }
}
