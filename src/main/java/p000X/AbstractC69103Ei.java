package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.3Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69103Ei {
    public static final C30441Nv A00(Collection collection) {
        C24750yX.A0G(collection, 0);
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = collection.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            c30441Nv.A00(it.next());
        }
        return c30441Nv;
    }
}
