package p000X;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Mc3 */
/* loaded from: classes9.dex */
public abstract class AbstractC47085Mc3 {
    public static Bundle A00(EnumC56811SWt enumC56811SWt, String str, String str2, String str3) throws JSONException {
        int iOrdinal;
        String str4;
        JSONObject jSONObjectA18;
        Bundle bundleA09 = AbstractC44814L6t.A09(str);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("status", enumC56811SWt);
            iOrdinal = enumC56811SWt.ordinal();
        } catch (JSONException e) {
            C18960nH.A0Q(str2, e, "Exception serializing return params!");
        }
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                jSONObjectA15.put("shippingOption", str3);
            } else if (iOrdinal == 2) {
                str4 = "chargeRequest";
                jSONObjectA18 = C18N.A18(str3);
            }
            AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
            return bundleA09;
        }
        str4 = "shippingAddress";
        jSONObjectA18 = C18N.A18(str3);
        jSONObjectA15.put(str4, jSONObjectA18);
        AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
        return bundleA09;
    }
}
