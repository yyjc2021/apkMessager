package p000X;

import java.util.Comparator;

/* loaded from: classes9.dex */
public abstract class OGU implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (this instanceof C46507MBy) {
            return ((C46507MBy) this).zza.compare(obj2, obj);
        }
        if (this instanceof MC0) {
            Comparable comparable = (Comparable) obj2;
            if (obj == null) {
                throw null;
            }
            if (obj == comparable) {
                return 0;
            }
            return comparable.compareTo(obj);
        }
        if (!(this instanceof MBz)) {
            return ((C46506MBx) this).zza.compare(obj, obj2);
        }
        Comparable comparable2 = (Comparable) obj;
        if (comparable2 == null || obj2 == null) {
            throw null;
        }
        return comparable2.compareTo(obj2);
    }
}
