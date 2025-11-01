package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0nw */
/* loaded from: classes.dex */
public final class C19360nw {
    public static final List A01 = Collections.unmodifiableList(Arrays.asList("scheme", "authority", "path", "query"));
    public Map A00;

    public static C19360nw A00(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator it = A01.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (jSONObject.has(strA0h)) {
                        mapA0w.put(strA0h, C19480o8.A00(jSONObject.get(strA0h)));
                    }
                }
                if (!mapA0w.isEmpty()) {
                    C19360nw c19360nw = new C19360nw();
                    c19360nw.A00 = mapA0w;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c19360nw;
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }
}
