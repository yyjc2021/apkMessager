package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.20J */
/* loaded from: classes2.dex */
public final class C20J {
    public static final void A00(C29G c29g, C20J c20j, Exception exc, String str) {
        Iterator it = c29g.A0u.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AnonymousClass260 anonymousClass260 = (AnonymousClass260) it.next();
            C41681s6 c41681s6 = anonymousClass260.A05;
            if (C24750yX.areEqual(c41681s6.A0O(), str)) {
                C82753sd.A01(anonymousClass260.A04, c41681s6, exc);
                break;
            }
        }
        int size = c29g.A0h.size();
        for (int i = 0; i < size; i++) {
            C29G c29g2 = (C29G) c29g.A0h.get(i);
            List list = c29g2.A0u;
            if (AbstractC18140lj.A0d(str, ((AnonymousClass260) list.get(AnonymousClass001.A05(list))).A05.A0O(), false)) {
                A00(c29g2, c20j, exc, str);
            }
        }
    }

    public static final void A01(C20I c20i) {
        Map map = c20i.A07;
        if (map.isEmpty()) {
            return;
        }
        HashSet hashSet = c20i.A02;
        Iterator it = new ArrayList(map.keySet()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!hashSet.contains(next)) {
                map.remove(next);
            }
        }
    }
}
