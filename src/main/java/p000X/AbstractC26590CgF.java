package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.CgF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26590CgF {
    public static final int A00(Long l, List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return 0;
        }
        int i = l == null ? 1 : 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jA07 = AnonymousClass001.A07(it.next());
            if (l != null && jA07 != l.longValue()) {
                i++;
            }
            l = Long.valueOf(jA07);
        }
        return i;
    }
}
