package p000X;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5Ep */
/* loaded from: classes4.dex */
public abstract class AbstractC110245Ep {
    public static C110255Eq A00(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C110255Eq c110255Eq = new C110255Eq();
            C49112En.A00(c110255Eq, jSONObject);
            c110255Eq.A00 = AbstractC49132Ep.A00("contexts", jSONObject);
            c110255Eq.A01 = AbstractC49132Ep.A00("monitors", jSONObject);
            c110255Eq.A02 = AbstractC49132Ep.A03(jSONObject);
            c110255Eq.A03 = AbstractC49132Ep.A02("vector", jSONObject);
            c110255Eq.A04 = AbstractC49132Ep.A02("vectorDefaults", jSONObject);
            return c110255Eq;
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    public static C5FR A01(String str) {
        List listAsList;
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            C5FR c5fr = new C5FR();
            C49112En.A00(c5fr, jSONObjectA18);
            c5fr.A00 = AbstractC49132Ep.A00("contexts", jSONObjectA18);
            c5fr.A02 = AbstractC49132Ep.A00("monitors", jSONObjectA18);
            c5fr.A03 = AbstractC49132Ep.A03(jSONObjectA18);
            if (jSONObjectA18.isNull("table")) {
                listAsList = null;
            } else {
                JSONArray jSONArray = jSONObjectA18.getJSONArray("table");
                int length = jSONArray.length();
                C5FS[] c5fsArr = new C5FS[length];
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C5FS c5fs = new C5FS();
                    c5fs.A00 = jSONObject.optString("bucket", null);
                    c5fs.A01 = AbstractC49132Ep.A01("values", jSONObject);
                    c5fsArr[i] = c5fs;
                }
                listAsList = Arrays.asList(c5fsArr);
            }
            c5fr.A04 = listAsList;
            c5fr.A01 = AbstractC49132Ep.A01("defaults", jSONObjectA18);
            return c5fr;
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }
}
