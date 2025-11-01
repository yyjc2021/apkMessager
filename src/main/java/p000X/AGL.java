package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGL implements InterfaceC22022AeK {

    /* renamed from: $t */
    public final int f805$t;
    public final int A00;
    public final String A01;

    public AGL(String str, int i, int i2) {
        this.f805$t = i2;
        this.A01 = str;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        String str;
        int i = this.f805$t;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (i != 0) {
            try {
                jSONObjectA15.put("topic", this.A01);
                jSONObjectA15.put("length_in_bytes", this.A00);
            } catch (JSONException e) {
                e = e;
                str = "There was a problem setting the params for logging a transacted data message send";
                C18960nH.A0Q("RtcInCallActionLogger", e, str);
                return C24750yX.A03(jSONObjectA15);
            }
        } else {
            try {
                jSONObjectA15.put("topic", this.A01);
                jSONObjectA15.put("length_in_bytes", this.A00);
            } catch (JSONException e2) {
                e = e2;
                str = "There was a problem setting the params for logging a data message send";
                C18960nH.A0Q("RtcInCallActionLogger", e, str);
                return C24750yX.A03(jSONObjectA15);
            }
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
