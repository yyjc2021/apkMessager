package p000X;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5QZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5QZ extends EEM {
    public C5QZ() {
        super(new JSONObject());
    }

    public /* bridge */ /* synthetic */ void A09(Iterable iterable) {
        Object obj;
        JSONObject jSONObject;
        try {
            if (iterable == null) {
                jSONObject = this.A00;
                obj = JSONObject.NULL;
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toString());
                }
                jSONObject = this.A00;
                obj = jSONArray;
            }
            jSONObject.put("feature_tags", obj);
        } catch (JSONException unused) {
        }
    }
}
