package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Hfh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36931Hfh extends AbstractC36874Hej {
    public final void A04(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            A03((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void A05(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            A02((String) entry.getKey(), ((Number) entry.getValue()).longValue());
        }
    }
}
