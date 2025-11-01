package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class A5Q {
    public static final A5Q A00 = new A5Q();
    public static final String[] A01;

    static {
        String[] strArr = new String[128];
        int i = 0;
        do {
            strArr[i] = StringFormatUtil.formatStrLocaleSafe("\\u%04x", Integer.valueOf(i));
            i++;
        } while (i < 32);
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        strArr[60] = "\\u003c";
        strArr[62] = "\\u003e";
        strArr[38] = "\\u0026";
        strArr[61] = "\\u003d";
        strArr[39] = "\\u0027";
        A01 = strArr;
    }

    public static final Object A00(A5Q a5q, Object obj) throws JSONException {
        if (!(obj instanceof JSONObject)) {
            if (!(obj instanceof JSONArray)) {
                return ((obj instanceof Integer) || (obj instanceof Boolean)) ? obj : A01(obj.toString(), true);
            }
            JSONArray jSONArray = (JSONArray) obj;
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    Object obj2 = jSONArray.get(i);
                    C24750yX.A0C(obj2);
                    jSONArray2.put(A00(a5q, obj2));
                } catch (JSONException unused) {
                }
            }
            return jSONArray2;
        }
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator<String> itKeys = jSONObject.keys();
        C24750yX.A0C(itKeys);
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            try {
                A5Q a5q2 = A00;
                C24750yX.A0F(strA0h);
                String strA01 = A01(strA0h, true);
                Object obj3 = jSONObject.get(strA0h);
                C24750yX.A0C(obj3);
                jSONObjectA15.put(strA01, A00(a5q2, obj3));
            } catch (JSONException unused2) {
            }
        }
        return jSONObjectA15;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(String str, boolean z) {
        String strValueOf;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\') {
                if (z) {
                    strValueOf = "\\\\\\\\";
                } else {
                    strValueOf = A01[cCharAt];
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(cCharAt);
                    }
                }
            } else if (cCharAt >= '\u0080') {
                if (cCharAt == '\u2028') {
                    strValueOf = "\\u2028";
                } else if (cCharAt == '\u2029') {
                    strValueOf = "\\u2029";
                }
            }
            sbA0k.append(strValueOf);
        }
        return C24750yX.A03(sbA0k);
    }
}
