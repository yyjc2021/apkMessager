package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGE implements InterfaceC22022AeK {
    public String A00;

    @Override // p000X.InterfaceC22022AeK
    public String AXF() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("tap_source", this.A00);
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException e) {
            C18960nH.A05(C8Pz.class, "Error serializing action params as string: %s", e);
            return "";
        }
    }
}
