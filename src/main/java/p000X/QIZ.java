package p000X;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class QIZ {
    public final String A00;
    public final String A01;
    public final String A02;

    public QIZ(JSONObject jSONObject) {
        this.A02 = AbstractC44810L6p.A0r("generic_click_description", jSONObject);
        this.A00 = AbstractC44810L6p.A0r("accessibility_label", jSONObject);
        this.A01 = jSONObject.has("allowlist") ? AbstractC44810L6p.A0r("allowlist", jSONObject) : "";
    }
}
