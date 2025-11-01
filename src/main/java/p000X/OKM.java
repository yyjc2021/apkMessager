package p000X;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OKM extends RuntimeException {
    public int mCode;

    public static OKM A00(String str) throws JSONException {
        int i = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObjectA18 = C18N.A18(str);
                i = jSONObjectA18.getInt("code");
                str = jSONObjectA18.getString("message");
            }
        } catch (JSONException unused) {
        }
        OKM okm = new OKM(str);
        okm.mCode = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return okm;
    }
}
