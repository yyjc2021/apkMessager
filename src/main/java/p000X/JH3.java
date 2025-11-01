package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class JH3 {
    @NeverInline
    public static final void A00(R7F r7f) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("type", "memu_stop_detector");
        if (r7f != null) {
            ((QN8) r7f.A00.A02.getValue()).A00(jSONObjectA15);
        }
    }
}
