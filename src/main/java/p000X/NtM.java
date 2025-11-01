package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NtM implements OWY {
    public Set A00;
    public boolean A01;

    @Override // p000X.OWY
    public boolean ASC(String str) {
        C24750yX.A0G(str, 0);
        boolean z = this.A01;
        Set set = this.A00;
        boolean z2 = set instanceof Collection;
        if (z) {
            if (!z2 || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (AnonymousClass001.A0h(it).equals(C24750yX.A04(str))) {
                    }
                }
            }
            return true;
        }
        if (z2 && set.isEmpty()) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (AnonymousClass001.A0h(it2).equals(C24750yX.A04(str))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.OWY
    public /* synthetic */ boolean ASF(List list) {
        return AbstractC47257Mf6.A00(this, list);
    }
}
