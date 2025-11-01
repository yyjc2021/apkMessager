package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Q7y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53225Q7y {
    public static final String A00(long j, List list) {
        if (!list.isEmpty()) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("currentTimeMs", j);
                jSONObjectA15.put("streamId", ((C52648Pqw) C18N.A0p(list)).A03);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C52648Pqw c52648Pqw = (C52648Pqw) it.next();
                    for (long j2 : c52648Pqw.A04) {
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA152.put("id", j2);
                        jSONObjectA152.put("timeMs", c52648Pqw.A02);
                        Integer numValueOf = Integer.valueOf(c52648Pqw.A01);
                        AbstractC22359AkK.A1T(numValueOf, hashSetA0x);
                        if (c52648Pqw.A00 == 0) {
                            if (!mapA0w.containsKey(numValueOf)) {
                                mapA0w.put(numValueOf, AbstractC44810L6p.A12());
                            }
                            Object obj = mapA0w.get(numValueOf);
                            C24750yX.A0F(obj);
                            ((JSONArray) obj).put(jSONObjectA152);
                        } else {
                            if (!mapA0w2.containsKey(numValueOf)) {
                                mapA0w2.put(numValueOf, AbstractC44810L6p.A12());
                            }
                            Object obj2 = mapA0w2.get(numValueOf);
                            C24750yX.A0F(obj2);
                            ((JSONArray) obj2).put(jSONObjectA152);
                        }
                    }
                }
                Iterator it2 = hashSetA0x.iterator();
                while (it2.hasNext()) {
                    int iA08 = C18P.A08(it2);
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    Integer numValueOf2 = Integer.valueOf(iA08);
                    if (mapA0w.containsKey(numValueOf2)) {
                        jSONObjectA153.put("dl", mapA0w.get(numValueOf2));
                    }
                    if (mapA0w2.containsKey(numValueOf2)) {
                        jSONObjectA153.put("dis", mapA0w2.get(numValueOf2));
                    }
                    jSONObjectA15.put(String.valueOf(iA08), jSONObjectA153);
                }
                return jSONObjectA15.toString();
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
