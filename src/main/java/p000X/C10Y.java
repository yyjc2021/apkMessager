package p000X;

import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Y */
/* loaded from: classes.dex */
public final class C10Y {
    public C10X A00;
    public List A01;
    public final String A02;
    public final long A03 = System.currentTimeMillis();

    public static String A00(C10Y c10y) {
        List list = c10y.A01;
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
            sbA0k.append("_");
        }
        sbA0k.setLength(sbA0k.length() - 1);
        return sbA0k.toString();
    }

    public C10Y(String str, long j) {
        this.A02 = str;
        C10X c10x = new C10X();
        c10x.A00 = 1L;
        c10x.A02 = j;
        c10x.A01 = j;
        this.A00 = c10x;
    }

    public JSONObject A01() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("name", "fbns_counters");
            jSONObjectA15.put("time", C10W.A00(this.A03));
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("key", this.A02);
            jSONObjectA152.put("dims", A00(this));
            C10X c10x = this.A00;
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            jSONObjectA153.put("cnt", c10x.A00);
            jSONObjectA153.put("avg", c10x.A02 / c10x.A00);
            jSONObjectA153.put("max", c10x.A01);
            Iterator<String> itKeys = jSONObjectA153.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                jSONObjectA152.put(strA0h, jSONObjectA153.get(strA0h));
            }
            jSONObjectA15.put("extra", jSONObjectA152);
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A0R("CounterEvent", e, "Failed to serialize");
            return jSONObjectA15;
        }
    }

    public String toString() {
        return A01().toString();
    }
}
