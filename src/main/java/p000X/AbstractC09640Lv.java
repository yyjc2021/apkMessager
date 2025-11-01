package p000X;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09640Lv {
    public Map A00 = new HashMap();

    public void A01(AnonymousClass088 anonymousClass088, String str) {
        Map map = this.A00;
        Object value = anonymousClass088;
        if (anonymousClass088 != null) {
            value = anonymousClass088.getValue();
        }
        map.put(str, value);
    }

    public void A02(AbstractC09640Lv abstractC09640Lv, String str) {
        if (abstractC09640Lv == null) {
            this.A00.put(str, abstractC09640Lv);
        } else {
            A09(str, abstractC09640Lv.A00);
        }
    }

    public void A03(String str, Boolean bool) {
        this.A00.put(str, bool);
    }

    public void A04(String str, Double d) {
        this.A00.put(str, d);
    }

    public void A05(String str, Integer num) {
        this.A00.put(str, num);
    }

    public void A06(String str, Long l) {
        this.A00.put(str, l);
    }

    public void A07(String str, String str2) {
        this.A00.put(str, str2);
    }

    public void A08(String str, List list) {
        this.A00.put(str, list);
    }

    public void A09(String str, Map map) {
        this.A00.put(str, map);
    }
}
