package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Ep */
/* loaded from: classes2.dex */
public abstract class AbstractC49132Ep {
    public static List A00(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.isNull(str)) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        int length = jSONArray.length();
        C110265Er[] c110265ErArr = new C110265Er[length];
        for (int i = 0; i < length; i++) {
            c110265ErArr[i] = C110265Er.A00(jSONArray.getJSONObject(i));
        }
        return Arrays.asList(c110265ErArr);
    }

    public static List A01(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.isNull(str)) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        int length = jSONArray.length();
        C49152Er[] c49152ErArr = new C49152Er[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            C49152Er c49152Er = new C49152Er();
            c49152Er.A00 = jSONObject2.optString("name", null);
            c49152Er.A01 = jSONObject2.optString("value", null);
            c49152ErArr[i] = c49152Er;
        }
        return Arrays.asList(c49152ErArr);
    }

    @NeverInline
    public static List A02(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.isNull(str)) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArray.getString(i);
        }
        return Arrays.asList(strArr);
    }

    public static List A03(JSONObject jSONObject) throws JSONException {
        C110275Es c110275Es;
        if (jSONObject.isNull("outputs")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("outputs");
        int length = jSONArray.length();
        C49142Eq[] c49142EqArr = new C49142Eq[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            C49142Eq c49142Eq = new C49142Eq();
            c49142Eq.A01 = jSONObject2.optString("name", null);
            c49142Eq.A02 = jSONObject2.optString("type", null);
            if (jSONObject2.isNull("range")) {
                c110275Es = null;
            } else {
                c110275Es = new C110275Es();
                c110275Es.A00 = jSONObject2.optString("name", null);
                c110275Es.A01 = jSONObject2.optString("strategy", null);
                c110275Es.A02 = A02("values", jSONObject2);
            }
            c49142Eq.A00 = c110275Es;
            c49142EqArr[i] = c49142Eq;
        }
        return Arrays.asList(c49142EqArr);
    }
}
