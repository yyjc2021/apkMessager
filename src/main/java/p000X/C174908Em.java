package p000X;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174908Em {
    public static final void A00(C174908Em c174908Em, C06T c06t, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            Object obj = jSONObject.get(strA0h);
            if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Long) || (obj instanceof Boolean)) {
                C06T.A00(c06t, obj, strA0h);
            } else if (obj instanceof JSONObject) {
                A00(c174908Em, c06t.A0D(strA0h), (JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                c174908Em.A01(c06t.A0C(strA0h), (JSONArray) obj);
            }
        }
    }

    private final void A01(C066006y c066006y, JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Long) || (obj instanceof Boolean)) {
                C066006y.A00(c066006y, obj);
            } else if (obj instanceof JSONObject) {
                A00(this, c066006y.A0D(), (JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                A01(c066006y.A0C(), (JSONArray) obj);
            }
        }
    }
}
