package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class O0F implements InterfaceC50483OUu {
    public long A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC50483OUu
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("available_space", this.A00);
        jSONObjectA15.put("free_space", this.A01);
        jSONObjectA15.put("total_space", this.A02);
        return jSONObjectA15;
    }
}
