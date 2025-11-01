package p000X;

import java.util.regex.Pattern;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19480o8 {
    public Pattern A00 = Pattern.compile("");
    public boolean A01 = false;

    public C19480o8() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C19480o8 A00(Object obj) {
        Pattern patternCompile = Pattern.compile("");
        boolean z = false;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject.has("pattern")) {
                patternCompile = Pattern.compile(jSONObject.getString("pattern"), 32);
                if (jSONObject.has("negation") && jSONObject.getString("negation").equalsIgnoreCase("true")) {
                    z = true;
                }
            }
        } else if (obj instanceof String) {
            patternCompile = Pattern.compile((String) obj, 32);
        }
        C19480o8 c19480o8 = new C19480o8();
        c19480o8.A00 = patternCompile;
        c19480o8.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c19480o8;
    }

    public static boolean A01(C19480o8 c19480o8, CharSequence charSequence) {
        return c19480o8.A00.matcher(charSequence).matches() ^ c19480o8.A01;
    }
}
