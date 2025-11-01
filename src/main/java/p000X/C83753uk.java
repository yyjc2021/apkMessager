package p000X;

import java.io.Serializable;
import java.util.Set;

/* renamed from: X.3uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83753uk implements Serializable {
    public static final C83753uk A00 = new C83753uk(null);
    public static final long serialVersionUID = 1;
    public final Set _included;

    public C83753uk(Set set) {
        this._included = set;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                Set set = this._included;
                Set set2 = ((C83753uk) obj)._included;
                if (set == null) {
                    if (set2 == null) {
                    }
                } else if (set.equals(set2)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Set set = this._included;
        if (set == null) {
            return 0;
        }
        return set.size();
    }

    public String toString() {
        return String.format("JsonIncludeProperties.Value(included=%s)", this._included);
    }
}
