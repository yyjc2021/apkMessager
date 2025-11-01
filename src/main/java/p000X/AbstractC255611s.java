package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC255611s {
    public static JSONObject A00(C255911v c255911v, AnonymousClass122 anonymousClass122, AnonymousClass124 anonymousClass124, AnonymousClass126 anonymousClass126, AnonymousClass128 anonymousClass128, C12A c12a, C12B c12b, C12C c12c, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.putOpt(anonymousClass126.A00, anonymousClass126.A02(z2));
        if (c12a != null) {
            jSONObjectA15.putOpt(c12a.A00, c12a.A02(z2));
        }
        if (anonymousClass122 != null) {
            jSONObjectA15.putOpt(anonymousClass122.A00, anonymousClass122.A02(z2));
        }
        if (anonymousClass128 != null) {
            jSONObjectA15.putOpt(anonymousClass128.A00, anonymousClass128.A02(z2));
        }
        if (c255911v != null) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.putOpt("ssr", c255911v.A03);
            jSONObjectA152.putOpt("mcd", Long.valueOf(c255911v.A00));
            jSONObjectA152.putOpt("mfcl", Long.valueOf(c255911v.A02));
            jSONObjectA152.putOpt("mcg", Long.valueOf(c255911v.A01));
            jSONObjectA15.putOpt("ss", jSONObjectA152);
        }
        if (anonymousClass124 != null) {
            jSONObjectA15.putOpt(anonymousClass124.A03, anonymousClass124.A02(z));
        }
        if (c12c != null) {
            jSONObjectA15.putOpt(c12c.A03, c12c.A02(z));
        }
        if (c12b != null) {
            jSONObjectA15.putOpt(c12b.A03, c12b.A02(z));
        }
        return jSONObjectA15;
    }
}
