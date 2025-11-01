package p000X;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class MaF {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.HXq] */
    public static final C36537HXq A00(JSONObject jSONObject) throws JSONException, NumberFormatException {
        C24750yX.A0G(jSONObject, 0);
        C36537HXq c36537HXq = new C36537HXq(null, jSONObject.getInt("__style_id"), jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        C24750yX.A0C(itKeys);
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            if (!strA0h.equals("__style_id")) {
                ?? A00 = jSONObject.get(strA0h);
                if (A00 instanceof JSONObject) {
                    A00 = A00((JSONObject) A00);
                } else if (A00 instanceof String) {
                    A00 = (String) A00;
                    try {
                        C51273Op7.A01(A00);
                        throw AnonymousClass001.A0T("Invalid param  -- Deeplinks do not support scripts.");
                    } catch (RuntimeException unused) {
                    }
                }
                c36537HXq.A06.put(Integer.parseInt(strA0h), A00);
            }
        }
        c36537HXq.A0K();
        return c36537HXq;
    }
}
