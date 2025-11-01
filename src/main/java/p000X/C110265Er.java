package p000X;

import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5Er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110265Er {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public static C110265Er A00(JSONObject jSONObject) throws JSONException {
        List listAsList;
        if (jSONObject == null) {
            return null;
        }
        C110265Er c110265Er = new C110265Er();
        c110265Er.A00 = jSONObject.optString("name", null);
        c110265Er.A02 = jSONObject.optString("type", null);
        jSONObject.optBoolean("callsite");
        if (jSONObject.isNull("buckets")) {
            listAsList = null;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("buckets");
            int length = jSONArray.length();
            C110275Es[] c110275EsArr = new C110275Es[length];
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                C110275Es c110275Es = new C110275Es();
                c110275Es.A00 = jSONObject2.optString("name", null);
                c110275Es.A01 = jSONObject2.optString("strategy", null);
                c110275Es.A02 = AbstractC49132Ep.A02("values", jSONObject2);
                c110275EsArr[i] = c110275Es;
            }
            listAsList = Arrays.asList(c110275EsArr);
        }
        c110265Er.A03 = listAsList;
        c110265Er.A01 = jSONObject.optString("override", null);
        return c110265Er;
    }
}
