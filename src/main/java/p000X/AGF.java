package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGF implements InterfaceC22022AeK {
    public final /* synthetic */ int A00;

    public AGF(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("retries", this.A00);
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException e) {
            C18960nH.A05(C8Pz.class, "Error serializing action params as string: %s", e);
            return "";
        }
    }
}
