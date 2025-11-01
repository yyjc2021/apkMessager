package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Mab, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47008Mab {
    public static final LinkedHashMap A00(JSONObject jSONObject) throws JSONException {
        C24750yX.A0G(jSONObject, 0);
        Iterator<String> itKeys = jSONObject.keys();
        C24750yX.A0C(itKeys);
        C07990De c07990DeA0C = C0K9.A0C(itKeys);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = c07990DeA0C.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object objA00 = jSONObject.get((String) next);
            if (objA00 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objA00;
                C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it2 = c066307bA09.iterator();
                while (it2.hasNext()) {
                    arrayListA1R.add(jSONArray.get(AbstractC22352AkD.A03(it2)));
                }
                objA00 = arrayListA1R;
            } else if (objA00 instanceof JSONObject) {
                objA00 = A00((JSONObject) objA00);
            } else if (C24750yX.areEqual(objA00, JSONObject.NULL)) {
                objA00 = null;
            }
            linkedHashMapA10.put(next, objA00);
        }
        return linkedHashMapA10;
    }
}
