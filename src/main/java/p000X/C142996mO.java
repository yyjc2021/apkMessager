package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6mO */
/* loaded from: classes4.dex */
public final class C142996mO {
    public static final C28051Cd A01;
    public final C273418w A00 = C273518x.A00(65663);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("messenger_location_sharing_context");
        C24750yX.A0C(c4jcA06);
        A01 = (C28051Cd) c4jcA06;
    }

    public static final HashMap A00(C142996mO c142996mO, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        C28051Cd c28051Cd = A01;
        C4JC c4jcA06 = c28051Cd.A06(str);
        C24750yX.A0C(c4jcA06);
        C273418w c273418w = c142996mO.A00;
        String strBGH = ((FbSharedPreferences) c273418w.A00.get()).BGH((C28051Cd) c4jcA06);
        if (strBGH == null) {
            strBGH = "";
        }
        if (strBGH.length() != 0) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(strBGH);
                Iterator<String> itKeys = jSONObjectA18.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    long j = jSONObjectA18.getLong(strA0h);
                    if (j > jCurrentTimeMillis || j == -1) {
                        AbstractC93734aB.A1T(strA0h, map, jSONObjectA18.getLong(strA0h));
                    }
                }
            } catch (JSONException unused) {
                C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, str);
                C48c c48cA0A = C273418w.A0A(c273418w);
                c48cA0A.CkF(c28051CdA0K, "");
                c48cA0A.commit();
                map.clear();
                return map;
            }
        }
        return map;
    }

    public final void A01(String str, String str2, long j) {
        C24750yX.A0G(str2, 1);
        C1BN.A09();
        HashMap mapA00 = A00(this, str);
        AbstractC93734aB.A1T(str2, mapA00, j);
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            Iterator itA10 = AnonymousClass001.A10(mapA00);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                jSONObjectA15.put(AnonymousClass001.A0j(entryA13), AnonymousClass001.A07(entryA13.getValue()));
            }
            String strA03 = C24750yX.A03(jSONObjectA15);
            C28051Cd c28051CdA0K = C18O.A0K(A01, str);
            C48c c48cA0A = C273418w.A0A(this.A00);
            c48cA0A.CkF(c28051CdA0K, strA03);
            c48cA0A.commit();
        } catch (JSONException unused) {
        }
    }
}
