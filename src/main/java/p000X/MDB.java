package p000X;

import java.util.Set;

/* loaded from: classes9.dex */
public abstract class MDB extends AbstractC50298OKt implements Set {
    public transient MD9 A00;

    @Override // p000X.AbstractC50298OKt
    public MD9 A09() {
        MD9 md9 = this.A00;
        if (md9 != null) {
            return md9;
        }
        MD9 md9A0A = A0A();
        this.A00 = md9A0A;
        return md9A0A;
    }

    public MD9 A0A() {
        Object[] array = toArray();
        return MD9.A02(array, array.length);
    }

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
        return AbstractC47433Mi3.A00(this);
    }
}
