package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGN implements InterfaceC22022AeK {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public AGN(String str, String str2, String str3, String str4, String str5) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("effect_id", this.A00);
            jSONObjectA15.put("effect_intent", this.A01);
            jSONObjectA15.put("effect_name", this.A02);
            jSONObjectA15.put("effect_type", this.A03);
            jSONObjectA15.put("effect_trigger", this.A04);
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException e) {
            C18960nH.A0H("CoExperiencesLogger", "Error serializing action params as string: %s", e);
            return "";
        }
    }
}
