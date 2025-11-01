package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGK implements InterfaceC22022AeK {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;

    public AGK(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("topic", this.A01);
            jSONObjectA15.put("data", this.A00);
        } catch (JSONException e) {
            C18960nH.A0Q("RtcInCallActionLogger", e, "There was a problem setting the params for logging state sync message received");
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
