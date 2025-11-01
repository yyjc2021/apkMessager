package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16M extends C10U {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C10U
    public JSONObject A02() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            C10U.A00(this, jSONObjectA15);
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("event", this.A08);
            jSONObjectA152.put("pnid", this.A09);
            jSONObjectA152.put("dpn", this.A07);
            jSONObjectA152.put("ctnr", super.A04);
            jSONObjectA152.put("exc", this.A06);
            jSONObjectA152.put("d_delay_ms", this.A00);
            jSONObjectA152.put("scn_on", this.A0B);
            jSONObjectA152.put("s_boot", this.A01);
            jSONObjectA152.put("s_mqtt", this.A02);
            jSONObjectA152.put("s_net", this.A03);
            jSONObjectA152.put("s_scn", this.A04);
            jSONObjectA152.put("s_svc", this.A05);
            C10U.A01(this, jSONObjectA152, this.A0A);
            jSONObjectA15.put("extra", jSONObjectA152);
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A0R("FbnsNotifLifecycleEvent", e, "Failed to serialize");
            return jSONObjectA15;
        }
    }

    @Override // p000X.C10U
    public void A03(String str) {
    }
}
