package p000X;

import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.7Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156537Vn {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[Catch: JSONException -> 0x0078, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0078, blocks: (B:4:0x0006, B:6:0x000c, B:8:0x0028, B:10:0x0031, B:11:0x0044, B:13:0x004d, B:14:0x005f, B:15:0x0063, B:16:0x0067), top: B:22:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C57K A00(Integer num, String str) {
        Integer numA00;
        Integer numA002;
        C24750yX.A0G(num, 1);
        if (str != null) {
            try {
                if (str.length() != 0) {
                    JSONObject jSONObjectA18 = C18N.A18(str);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jSONObjectA18.optLong("timestamp", jCurrentTimeMillis) <= TimeUnit.DAYS.toMillis(45L)) {
                        JSONObject jSONObjectOptJSONObject = jSONObjectA18.optJSONObject("sso_eligibility");
                        if (jSONObjectOptJSONObject != null) {
                            numA002 = C0RG.A0C;
                            String strOptString = jSONObjectOptJSONObject.optString("3", C57J.A01(numA002));
                            C24750yX.A0C(strOptString);
                            numA00 = C57J.A00(strOptString);
                        } else {
                            numA00 = C0RG.A0C;
                            numA002 = numA00;
                        }
                    } else {
                        numA00 = C0RG.A0C;
                        numA002 = numA00;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectA18.optJSONObject("nta_eligibility");
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("3", C57J.A01(numA002));
                        C24750yX.A0C(strOptString2);
                        numA002 = C57J.A00(strOptString2);
                    }
                } else {
                    numA00 = C0RG.A0C;
                    numA002 = numA00;
                }
            } catch (JSONException e) {
                throw new OK8(e);
            }
        }
        return new C57K(C57J.A01(numA00), C57J.A01(numA002));
    }
}
