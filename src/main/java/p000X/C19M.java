package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.19M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C19M extends C19L {
    @Override // p000X.AbstractC62972t5
    public /* bridge */ /* synthetic */ boolean A06(Object obj, Set set) {
        C4JC c4jc = (C4JC) obj;
        boolean zA0Q = C24750yX.A0Q(0, set, c4jc);
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (c4jc.A03((C4JC) it.next())) {
                    return zA0Q;
                }
            }
        }
        return false;
    }
}
