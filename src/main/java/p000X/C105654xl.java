package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105654xl implements InterfaceC50483OUu {
    public long A00;
    public long A03;
    public long A04;
    public long A05;
    public long A07;
    public long A09;
    public long A08 = -1;
    public long A06 = -1;
    public long A02 = -1;
    public long A01 = -1;

    @Override // p000X.InterfaceC50483OUu
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("measurement_count", this.A07);
        jSONObject.put("avg_available_space_bytes", this.A00);
        jSONObject.put("min_available_space_bytes", this.A08);
        jSONObject.put("max_available_space_bytes", this.A06);
        jSONObject.put("first_measurement_timestamp", this.A02);
        jSONObject.put("first_measurement_bytes", this.A01);
        jSONObject.put("last_measurement_bytes", this.A09);
        jSONObject.put("less_than_200mib_count", this.A04);
        jSONObject.put("less_than_400mib_count", this.A05);
        jSONObject.put("less_than_1024mib_count", this.A03);
        return jSONObject;
    }
}
