package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0D4 {
    public final Map A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap A00(String str) throws JSONException {
        boolean z;
        HashMap map = new HashMap();
        if (str == null) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2.has("enforce_scheme")) {
                    z = jSONObject2.getBoolean("enforce_scheme");
                }
                boolean z2 = jSONObject2.has("enforce_scheme_and_authority") && jSONObject2.getBoolean("enforce_scheme_and_authority");
                JSONObject jSONObject3 = jSONObject2.getJSONObject("whitelist");
                Iterator<String> itKeys2 = jSONObject3.keys();
                HashMap map2 = new HashMap();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map2.put(next2, Pattern.compile(jSONObject3.getString(next2)));
                }
                map.put(next, new C0D4(z, z2, map2));
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public Integer A01(String str, String str2) {
        boolean z;
        if (str != null) {
            Map map = this.A00;
            if (map.containsKey(str)) {
                if (str2 == null) {
                    str2 = "";
                }
                if (!((Pattern) map.get(str)).matcher(str2).matches()) {
                    z = this.A01;
                }
            } else {
                z = this.A02;
            }
            return z ? C0RG.A0C : C0RG.A01;
        }
        return C0RG.A00;
    }

    public C0D4(boolean z, boolean z2, Map map) {
        this.A02 = z;
        this.A01 = z2;
        this.A00 = map;
    }
}
