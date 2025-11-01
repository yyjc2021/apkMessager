package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGH implements InterfaceC22022AeK {
    public final /* synthetic */ String A00;

    public AGH(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("tag_end_session_surface", this.A00);
        } catch (JSONException e) {
            C18960nH.A0Q("RtcInCallActionLogger", e, "There was a problem setting the params for logging a state change");
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
