package p000X;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.089, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass089 {
    public static final C0HY A04 = new C0HX().A00();
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public static String A00(AnonymousClass089 anonymousClass089) {
        StringBuilder sb = new StringBuilder();
        String str = anonymousClass089.A03;
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(':');
        }
        String str2 = anonymousClass089.A02;
        if (!TextUtils.isEmpty(str2)) {
            sb.append("//");
            sb.append(str2);
        }
        String str3 = anonymousClass089.A00;
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
        }
        String str4 = anonymousClass089.A01;
        if (!TextUtils.isEmpty(str4)) {
            sb.append('?');
            sb.append(str4);
        }
        return sb.toString();
    }

    public JSONObject A01() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.A03;
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("scheme", str);
            }
            String str2 = this.A02;
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("authority", str2);
            }
            String str3 = this.A00;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("path", str3);
            }
            String str4 = this.A01;
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("query", str4);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public AnonymousClass089(String str, String str2, String str3, String str4) {
        this.A03 = str;
        this.A02 = str2;
        this.A00 = str3;
        this.A01 = str4;
    }
}
