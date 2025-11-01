package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.19J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C19J extends C19I {
    @Override // p000X.AbstractC62972t5
    public /* bridge */ /* synthetic */ boolean A06(Object obj, Set set) {
        C4JC c4jc = (C4JC) obj;
        C24750yX.A0G(set, 0);
        C24750yX.A0G(c4jc, 1);
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (c4jc.A03((C4JC) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
