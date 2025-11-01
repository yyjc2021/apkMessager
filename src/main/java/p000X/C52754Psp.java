package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Psp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52754Psp {
    public float A00;
    public C9YK A01;

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("level", Float.valueOf(this.A00));
            jSONObjectA15.put("chargeState", this.A01);
        } catch (JSONException unused) {
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
