package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGG implements InterfaceC22022AeK {
    public final /* synthetic */ long A00;

    public AGG(long j) {
        this.A00 = j;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        long j = this.A00;
        String strA03 = "";
        if (j == -1) {
            return "";
        }
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("mode_duration_ms", j);
            strA03 = C24750yX.A03(jSONObjectA15);
            return strA03;
        } catch (JSONException e) {
            C18960nH.A05(C8Pz.class, "Error serializing action params as string: %s", e);
            return strA03;
        }
    }
}
