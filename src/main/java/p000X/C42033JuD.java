package p000X;

import android.content.res.Resources;
import android.os.Handler;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.JuD */
/* loaded from: classes8.dex */
public final class C42033JuD {
    public static final Handler A00 = AnonymousClass001.A09();

    static {
        Resources.getSystem().getDisplayMetrics();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A00(Object obj) {
        Object map;
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            map = AnonymousClass001.A0u(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                map.add(A00(jSONArray.get(i)));
            }
        } else {
            if (!(obj instanceof JSONObject)) {
                if (obj == JSONObject.NULL) {
                    return null;
                }
                return obj;
            }
            JSONObject jSONObject = (JSONObject) obj;
            map = new HashMap(jSONObject.length());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                map.put(strA0h, A00(jSONObject.get(strA0h)));
            }
        }
        return map;
    }

    public static String A01(String str) throws UnsupportedEncodingException {
        String strDecode = "";
        if (str == null) {
            return "";
        }
        try {
            strDecode = URLDecoder.decode(str, Charset.forName("UTF-8").name());
            return strDecode;
        } catch (UnsupportedEncodingException e) {
            C18960nH.A09(C42033JuD.class, "Could not decode url parameter", e, C18N.A1Z());
            return strDecode;
        }
    }

    public static String A02(String str) throws UnsupportedEncodingException {
        String strEncode = "";
        if (str == null) {
            return "";
        }
        try {
            strEncode = URLEncoder.encode(str, Charset.forName("UTF-8").name());
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            C18960nH.A09(C42033JuD.class, "Could not encode url parameter", e, C18N.A1Z());
            return strEncode;
        }
    }

    public static String A03(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        String strA0k = AbstractC10760Rg.A0k(str, ":", str2);
        int length = strA0k.length();
        return length < 803 ? strA0k : AbstractC10760Rg.A0k(strA0k.substring(0, 400), "...", strA0k.substring(length - 400));
    }

    public static Map A04(String str) {
        if (str == null || str.equals("")) {
            return Collections.emptyMap();
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            HashMap map = new HashMap(jSONObjectA18.length());
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                map.put(strA0h, A00(jSONObjectA18.get(strA0h)));
            }
            return map;
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    public static void A05() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != A00.getLooper().getThread()) {
            throw AnonymousClass001.A0P(String.format("Expected to be run on thread %s not %s", AbstractC36437HSs.A15().getName(), threadCurrentThread.getName()));
        }
    }

    public static void A06(Object obj, String str) {
        Object[] objArr = {obj};
        if (obj == null) {
            throw AnonymousClass001.A0R(C0CO.A00(str, objArr));
        }
    }

    public static void A07(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = A00;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static void A08(boolean z) {
        C0CO.A01(Boolean.valueOf(z));
    }
}
