package p000X;

import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.6F1, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6F1 {
    public static final void A00(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference == null) {
                collection.hashCode();
            }
            if (reference.get() == null) {
                it.remove();
            }
        }
    }
}
