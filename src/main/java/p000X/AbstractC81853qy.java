package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.3qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC81853qy {
    public static final C2JQ A00(Map map, Set set, boolean z) {
        AbstractC56240Ryp abstractC56240Ryp;
        C2JQ c2jq = C2JP.A00;
        C2JQ c2jq2 = new C2JQ(6);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C2JH c2jh = (C2JH) it.next();
            if (c2jh.A01 == -1 && z) {
                c2jq2.A0C(c2jh.A03);
            }
            if (map != null && (abstractC56240Ryp = (AbstractC56240Ryp) map.get(c2jh)) != null) {
                c2jq2.A08(abstractC56240Ryp);
            }
        }
        return c2jq2;
    }
}
