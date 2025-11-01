package p000X;

import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85673ys {
    public static C85683yu A00(String str) throws JSONException, IOException {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            String strOptString = null;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.has("matcher") && jSONObject.has("replacer")) {
                    String strOptString2 = jSONObject.optString("matcher");
                    if (strOptString2.contains("chatd_e2ee")) {
                        strOptString = jSONObject.optString("replacer");
                    }
                    ZeroUrlRewriteRule zeroUrlRewriteRule = new ZeroUrlRewriteRule(strOptString2, jSONObject.optString("replacer"));
                    if (jSONObject.has("name")) {
                        zeroUrlRewriteRule.A00 = jSONObject.optString("name");
                    }
                    builder.add((Object) zeroUrlRewriteRule);
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C85683yu c85683yu = new C85683yu();
            c85683yu.A00 = immutableListBuild;
            c85683yu.A01 = strOptString;
            return c85683yu;
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }
}
