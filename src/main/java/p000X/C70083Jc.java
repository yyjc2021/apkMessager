package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70083Jc {
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;
    public Map A08;
    public Map A09 = Collections.synchronizedMap(AnonymousClass001.A0w());

    @NeverInline
    public C70083Jc(String str, String str2, String str3, List list, List list2, Map map, int i, int i2, long j) {
        this.A01 = i;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = j;
        this.A00 = i2;
        this.A08 = map;
        this.A06 = list;
        this.A07 = list2;
        this.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        int i = 0;
        while (true) {
            List list = this.A06;
            if (i >= list.size()) {
                break;
            }
            jSONObjectA15.put(C18N.A0w(list, i), list.get(i + 1));
            i += 2;
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        Map map = this.A08;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            jSONObjectA152.put(strA0h, map.get(strA0h));
        }
        JSONObject jSONObjectA153 = AnonymousClass001.A15();
        Map map2 = this.A09;
        Iterator itA0v2 = C18O.A0v(map2);
        while (itA0v2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(itA0v2);
            jSONObjectA153.put(strA0h2, map2.get(strA0h2));
        }
        JSONObject jSONObjectA154 = AnonymousClass001.A15();
        jSONObjectA154.put("id", this.A01);
        jSONObjectA154.put("event", this.A04);
        jSONObjectA154.put("action", this.A03);
        jSONObjectA154.put("timestamp", this.A02);
        jSONObjectA154.put(TraceFieldType.Duration, this.A00);
        jSONObjectA154.put("metadata", jSONObjectA152);
        jSONObjectA154.put("points", jSONObjectA153);
        jSONObjectA154.put(QplEventsProvider.TAG_IDENTIFIER, this.A07);
        jSONObjectA154.put("extra", jSONObjectA15);
        jSONObjectA154.put(AnonymousClass000.A00(78), this.A05);
        return jSONObjectA154;
    }
}
