package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16S */
/* loaded from: classes.dex */
public abstract class C16S {
    public static JSONObject A00(Map map) throws JSONException {
        if (map.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
        }
        return jSONObjectA15;
    }
}
