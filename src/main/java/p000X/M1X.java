package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class M1X extends C5PR implements InterfaceC50483OUu {
    public M1X(C5PR c5pr) {
        super(c5pr.A00, c5pr.A02, c5pr.A01);
    }

    @Override // p000X.InterfaceC50483OUu
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("bytes", this.A00);
        jSONObjectA15.put("ondisk", this.A02);
        jSONObjectA15.put("entries", this.A01);
        return jSONObjectA15;
    }
}
