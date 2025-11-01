package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.FdS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32855FdS {
    public long A00;
    public String A01;

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("message_id", this.A01);
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
