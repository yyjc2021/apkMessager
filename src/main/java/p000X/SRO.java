package p000X;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SRO extends AbstractC58556TRv {
    public final List A01 = AnonymousClass001.A0t();
    public final List A00 = AnonymousClass001.A0t();
    public final Map A02 = AnonymousClass001.A0w();

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        List list = this.A01;
        if (!list.isEmpty()) {
            mapA0w.put("products", list);
        }
        List list2 = this.A00;
        if (!list2.isEmpty()) {
            mapA0w.put("promotions", list2);
        }
        Map map = this.A02;
        if (!map.isEmpty()) {
            mapA0w.put("impressions", map);
        }
        return AbstractC58556TRv.A01("productAction", null, mapA0w);
    }
}
