package p000X;

import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3MS, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3MS {
    public static final C0M4 A00 = C273518x.A00(131090);

    public static int A00() {
        if (C18N.A1X(C18N.A0N(A00), 2324154482021587765L)) {
            return ((C44955LEa) C271918d.A00(131282).get()).A01(MJG.A0I);
        }
        return -1;
    }

    public static List A01(String str) throws JSONException {
        if (str != null) {
            try {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayListA0t.add(new ZeroUrlRewriteRule(jSONObject.getString("matcher"), jSONObject.getString("replacer")));
                }
                return arrayListA0t;
            } catch (PatternSyntaxException | JSONException e) {
                ((C0NH) C272118f.A01(65727)).softReport("ZeroUrlRewriter parse exception", e);
            }
        }
        return ImmutableList.m410of();
    }

    public static boolean A02() {
        if (AnonymousClass001.A1O(((C44955LEa) C271918d.A00(131282).get()).A01(MJG.A0H))) {
            return false;
        }
        C0M4 c0m4 = A00;
        return C18N.A1X(C18N.A0N(c0m4), 18311472807500593L) || C18N.A1X(C18N.A0N(c0m4), 18311472807762740L);
    }
}
