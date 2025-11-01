package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Pwo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52986Pwo {
    public static final C174378Ce A00(List list, int i, int i2) {
        int iAbs;
        if (list != null) {
            Iterator it = list.iterator();
            int i3 = Integer.MAX_VALUE;
            C174378Ce c174378Ce = null;
            while (it.hasNext()) {
                C174378Ce c174378Ce2 = (C174378Ce) it.next();
                if (c174378Ce2.A01 >= c174378Ce2.A00 && i3 > (iAbs = (int) Math.abs((r1 * r0) - (i * i2)))) {
                    c174378Ce = c174378Ce2;
                    i3 = iAbs;
                }
            }
            if (c174378Ce != null) {
                return c174378Ce;
            }
        }
        return new C174378Ce(i, i2);
    }
}
