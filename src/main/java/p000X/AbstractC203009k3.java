package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.9k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203009k3 {
    public static final JSONObject A00(boolean z) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("type", "avatar_edit_event");
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("mode", z ? "HEAD" : "HALF");
        jSONObjectA15.put("data", jSONObjectA152);
        return jSONObjectA15;
    }
}
