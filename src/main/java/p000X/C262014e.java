package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C262014e {
    public int A00;
    public String A01 = "";
    public String A02 = "";
    public String A03 = "";
    public String A04 = "";
    public String A05 = "";

    public static C262014e A00(String str) {
        C262014e c262014e = new C262014e();
        if (str == null || str.isEmpty()) {
            return c262014e;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c262014e.A01 = jSONObject.optString("ck");
            c262014e.A02 = jSONObject.optString("cs");
            c262014e.A00 = jSONObject.optInt("sr", 0);
            c262014e.A03 = jSONObject.optString("di");
            c262014e.A04 = jSONObject.optString("ds");
            c262014e.A05 = jSONObject.optString("rc");
            return c262014e;
        } catch (JSONException unused) {
            return new C262014e();
        }
    }

    public String toString() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.putOpt("ck", this.A01);
            jSONObjectA15.putOpt("cs", this.A02);
            jSONObjectA15.putOpt("di", this.A03);
            jSONObjectA15.putOpt("ds", this.A04);
            jSONObjectA15.put("sr", this.A00);
            jSONObjectA15.putOpt("rc", this.A05);
            return jSONObjectA15.toString();
        } catch (JSONException e) {
            C18960nH.A0R("ConnAckPayload", e, "failed to serialize");
            return "";
        }
    }
}
