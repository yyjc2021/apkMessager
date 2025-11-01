package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class LF6 {
    public static final String A00(Map map) throws JSONException {
        C24750yX.A0G(map, 0);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = JSONObject.NULL;
            }
            jSONObjectA15.put(str, value);
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
