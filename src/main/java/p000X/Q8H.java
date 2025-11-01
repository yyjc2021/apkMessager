package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class Q8H {
    public static final void A00(C53926Qj3 c53926Qj3, Map map) throws JSONException {
        AbstractC93734aB.A1S(c53926Qj3, "resize_status", map);
        RA2 ra2 = c53926Qj3.A0I;
        if (ra2 != null) {
            Map map2 = ra2.A00;
            if (map2.isEmpty()) {
                return;
            }
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator itA0u = C18O.A0u(map2);
            while (itA0u.hasNext()) {
                C52683Prb c52683Prb = (C52683Prb) itA0u.next();
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    jSONObjectA15.put("error_tag", c52683Prb.A03);
                    jSONObjectA15.put("renderer", c52683Prb.A06);
                    jSONObjectA15.put("error_count", c52683Prb.A02);
                    Integer num = c52683Prb.A04;
                    if (num != null) {
                        jSONObjectA15.put(TraceFieldType.ErrorCode, num);
                    }
                    String str = c52683Prb.A05;
                    if (str != null) {
                        jSONObjectA15.put("error_info", str);
                    }
                    float f = c52683Prb.A01;
                    if (f != -1.0f) {
                        jSONObjectA15.put("rendered_aspect_ratio", f);
                    }
                    float f2 = c52683Prb.A00;
                    if (f2 != -1.0f) {
                        jSONObjectA15.put("original_aspect_ratio", f2);
                    }
                    jSONArrayA12.put(jSONObjectA15);
                } catch (JSONException e) {
                    AbstractC19000nL.A04("GLRendererStatistics", "Failed to build logging info JSON", e);
                }
            }
            String string = jSONArrayA12.toString();
            if (string != null) {
                map.put("glrenderer_statistics", string);
            }
        }
    }
}
