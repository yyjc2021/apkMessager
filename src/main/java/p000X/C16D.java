package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16D {
    public String A01 = "";
    public String A02 = "";
    public String A03 = "";
    public Long A00 = 0L;
    public boolean A04 = false;

    public static C16D A00(String str) {
        C16D c16d = new C16D();
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            c16d.A01 = jSONObject.optString("app_id");
            c16d.A02 = jSONObject.optString("pkg_name");
            c16d.A03 = jSONObject.optString("token");
            c16d.A00 = Long.valueOf(jSONObject.optLong("time"));
            c16d.A04 = jSONObject.optBoolean("invalid");
        }
        return c16d;
    }

    public String A01() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.putOpt("app_id", this.A01);
        jSONObjectA15.putOpt("pkg_name", this.A02);
        jSONObjectA15.putOpt("token", this.A03);
        jSONObjectA15.putOpt("time", this.A00);
        jSONObjectA15.putOpt("invalid", Boolean.valueOf(this.A04));
        return jSONObjectA15.toString();
    }
}
