package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.10U, reason: invalid class name */
/* loaded from: classes.dex */
public class C10U {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Map A07 = AnonymousClass001.A0w();

    public C10U(String str, String str2, String str3, String str4, String str5) {
        C11M.A01(str2);
        this.A00 = System.currentTimeMillis();
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A02 = str4;
        this.A01 = str5;
        this.A06 = "Unknown";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C10U c10u, JSONObject jSONObject) throws JSONException {
        jSONObject.put("name", c10u.A05);
        jSONObject.put("time", C10W.A00(c10u.A00));
    }

    public static void A01(C10U c10u, JSONObject jSONObject, boolean z) throws JSONException {
        jSONObject.put("is_emp", z);
        jSONObject.put("d_model", c10u.A02);
        jSONObject.put("d_manuf", c10u.A01);
        jSONObject.put("locale", c10u.A03);
        JSONObject jSONObjectA00 = C16S.A00(c10u.A07);
        if (jSONObjectA00 != null) {
            jSONObject.put("extra_info", jSONObjectA00);
        }
    }

    public void A03(String str) {
        this.A07.put("pk", str);
    }

    public JSONObject A02() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            A00(this, jSONObjectA15);
            jSONObjectA15.put("locale", this.A03);
            jSONObjectA15.put("d_model", this.A02);
            jSONObjectA15.put("d_manuf", this.A01);
            jSONObjectA15.put("net_type", this.A06);
            jSONObjectA15.putOpt("module", this.A04);
            Map map = this.A07;
            if (!map.isEmpty()) {
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    jSONObjectA152.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                }
                jSONObjectA15.put("extra", jSONObjectA152);
            }
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A0R("AnalyticsEvent", e, "Failed to serialize");
            return jSONObjectA15;
        }
    }

    public void A04(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            this.A07.put(entryA13.getKey().toString(), entryA13.getValue() == null ? "" : entryA13.getValue().toString());
        }
    }

    public String toString() {
        return A02().toString();
    }
}
