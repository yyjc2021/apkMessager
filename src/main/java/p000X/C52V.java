package p000X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: X.52V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52V extends WeakReference {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C52V)) {
            return false;
        }
        T t = get();
        Object obj2 = ((Reference) obj).get();
        if (t == 0 || obj2 == null) {
            return false;
        }
        return t.equals(obj2);
    }

    public int hashCode() {
        T t = get();
        if (t != 0) {
            return t.hashCode();
        }
        return 0;
    }
}
