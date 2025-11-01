package p000X;

import android.content.Context;
import android.net.Uri;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.Mag, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47013Mag {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v3, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    public static final void A00(Context context, Uri uri) {
        boolean z;
        boolean zOptBoolean;
        InterfaceC50500OVr interfaceC50500OVrA00;
        ArrayList arrayListA0t;
        String strOptString = null;
        String queryParameter = uri.getQueryParameter("app_id");
        if (queryParameter == null) {
            C1E6.A06();
            return;
        }
        String queryParameter2 = uri.getQueryParameter("bloks_screen_options");
        String queryParameter3 = uri.getQueryParameter(AbstractC76793hO.A00(388));
        if (queryParameter3 != null) {
            String strDecode = URLDecoder.decode(queryParameter3, "UTF-8");
            C24750yX.A0C(strDecode);
            JSONObject jSONObjectA18 = C18N.A18(strDecode);
            if (jSONObjectA18.has("server_params")) {
                jSONObjectA18.getString("server_params");
            }
            String strA00 = AbstractC36434HSp.A00(291);
            string = jSONObjectA18.has(strA00) ? jSONObjectA18.getString(strA00) : null;
            if (jSONObjectA18.has("bloks_cache_override_key")) {
                jSONObjectA18.getString("bloks_cache_override_key");
            }
            string = jSONObjectA18.has("preloaded_params") ? jSONObjectA18.getString("preloaded_params") : null;
            strOptString = jSONObjectA18.has("container_config") ? jSONObjectA18.optString("container_config") : null;
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMapA00 = null;
        if (z && string != null) {
            linkedHashMapA00 = AbstractC47008Mab.A00(C18N.A18(string));
        }
        ?? A0E = 0;
        A0E = 0;
        A0E = 0;
        if (z) {
            if (string != null) {
                JSONArray jSONArray = new JSONArray(string);
                arrayListA0t = AnonymousClass001.A0t();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    AbstractC44810L6p.A1J(obj);
                    arrayListA0t.add(obj);
                }
            } else {
                arrayListA0t = null;
            }
            if (linkedHashMapA00 != null && arrayListA0t != null) {
                A0E = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA00);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (arrayListA0t.contains(entryA13.getKey())) {
                        AbstractC93754aD.A1P(A0E, entryA13);
                    }
                }
            }
        }
        JSONObject jSONObjectA182 = (!z || strOptString == null) ? null : C18N.A18(strOptString);
        long jOptLong = 0;
        String strOptString2 = null;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        boolean zOptBoolean2 = true;
        int iOptInt = 719983200;
        new BitSet(0);
        if (queryParameter2 != null) {
            JSONObject jSONObjectA183 = C18N.A18(URLDecoder.decode(queryParameter2, "UTF-8"));
            jOptLong = jSONObjectA183.optLong("cache_ttl", 0L);
            zOptBoolean2 = jSONObjectA183.optBoolean("disk_cache_enabled", true);
            iOptInt = jSONObjectA183.optInt(AbstractC93724aA.A00(485), 719983200);
            strOptString2 = jSONObjectA183.optString("screen_id", null);
            zOptBoolean = jSONObjectA183.optBoolean("is_push", true);
        } else {
            zOptBoolean = true;
        }
        HXU.A00(context);
        if (jSONObjectA182 == null) {
            interfaceC50500OVrA00 = new LFO(null, null, null, null, null, false);
        } else {
            C36537HXq c36537HXqA00 = MaF.A00(jSONObjectA182);
            interfaceC50500OVrA00 = AbstractC33121bL.A00(c36537HXqA00, c36537HXqA00.A05);
            C24750yX.A0F(interfaceC50500OVrA00);
        }
        if (linkedHashMapA00 == null) {
            linkedHashMapA00 = linkedHashMapA10;
        }
        if (A0E == 0) {
            A0E = C05A.A0E();
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, queryParameter, strOptString2, linkedHashMapA00, A0E, iOptInt, jOptLong, zOptBoolean2);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, false);
        if (zOptBoolean) {
            c48944Ndo.Cjr(context, interfaceC50500OVrA00, hyaA00);
        } else {
            c48944Ndo.A01(context, interfaceC50500OVrA00, hyaA00);
        }
    }
}
