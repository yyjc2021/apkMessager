package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C251810b {
    public long A01;
    public C10l A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public UUID A08;
    public List A07 = AnonymousClass001.A0u(50);
    public int A00 = 0;

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("seq", this.A00);
            jSONObjectA15.put("time", C10W.A00(this.A01));
            jSONObjectA15.putOpt("app_id", this.A03);
            jSONObjectA15.putOpt("app_ver", this.A04);
            jSONObjectA15.putOpt("build_num", this.A05);
            jSONObjectA15.putOpt("device_id", this.A02.get());
            jSONObjectA15.putOpt("session_id", this.A08);
            jSONObjectA15.putOpt("uid", this.A06);
            List list = this.A07;
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C10U) it.next()).A02());
            }
            jSONObjectA15.put("data", jSONArray);
            jSONObjectA15.put("log_type", "client_event");
            return jSONObjectA15.toString();
        } catch (JSONException e) {
            C18960nH.A0R("AnalyticsSession", e, "Failed to serialize");
            return "";
        }
    }
}
