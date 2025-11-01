package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class MCu extends AbstractC50296OKr implements Set {
    public transient AbstractC46518MCz A00;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            try {
                if (size() != set.size()) {
                    return false;
                }
                if (!containsAll(set)) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }
}
