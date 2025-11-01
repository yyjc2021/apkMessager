package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class O0H implements InterfaceC50483OUu {
    public final long A00;
    public final long A01;
    public final long A02;
    public final /* synthetic */ O0J A03;

    public O0H(O0J o0j, long j, long j2, long j3) {
        this.A03 = o0j;
        this.A01 = j;
        this.A02 = j2;
        this.A00 = j3;
    }

    @Override // p000X.InterfaceC50483OUu
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("code", this.A01);
        jSONObjectA15.put("data", this.A02);
        jSONObjectA15.put("cache", this.A00);
        return jSONObjectA15;
    }
}
