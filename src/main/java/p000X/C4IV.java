package p000X;

import com.facebook.zero.common.ZeroIndicatorData;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.4IV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4IV {
    public static ZeroIndicatorData A00(String str) throws IOException {
        String strOptString;
        String strOptString2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString3 = jSONObject.optString("id", null);
            String strOptString4 = jSONObject.optString("title", null);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text", null) : jSONObject.optString("content");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("action");
            if (jSONObjectOptJSONObject2 != null) {
                strOptString = jSONObjectOptJSONObject2.optString("title", null);
                strOptString2 = jSONObjectOptJSONObject2.optString("url", null);
            } else {
                strOptString = jSONObject.optString(ECE.A00(9));
                strOptString2 = jSONObject.optString("action_url");
            }
            ZeroIndicatorData zeroIndicatorData = new ZeroIndicatorData();
            zeroIndicatorData.A03 = strOptString3;
            zeroIndicatorData.A04 = strOptString4;
            zeroIndicatorData.A02 = strOptString5;
            zeroIndicatorData.A00 = strOptString;
            zeroIndicatorData.A01 = strOptString2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return zeroIndicatorData;
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }
}
