package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGI implements InterfaceC22022AeK {
    public final /* synthetic */ int A00;

    public AGI(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("incorrect_user_key_count", this.A00);
        } catch (JSONException e) {
            C18960nH.A0Q("RtcInCallActionLogger", e, "There was a problem setting the params for logging SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_INCORRECT_USERKEY_COUNT");
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
