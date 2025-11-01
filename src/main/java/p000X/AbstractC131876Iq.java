package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.6Iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC131876Iq {
    public static final void A00(C6IC c6ic, C6IC c6ic2, List list) {
        C24750yX.A0G(list, 2);
        if (c6ic2 != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c6ic2.A0B((AbstractC1521779z) it.next());
            }
        }
        if (c6ic != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                c6ic.Cm7((AbstractC1521779z) it2.next());
            }
        }
    }
}
