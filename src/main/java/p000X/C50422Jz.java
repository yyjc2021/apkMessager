package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2Jz */
/* loaded from: classes2.dex */
public final class C50422Jz {
    public final Map A00 = new HashMap();
    public final Map A01 = new HashMap();

    public final void A00() {
        Map map = this.A00;
        Collection collectionValues = map.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((Map) it.next()).values(), arrayListA0t);
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        map.clear();
        Map map2 = this.A01;
        Iterator itA0u = C18O.A0u(map2);
        while (itA0u.hasNext()) {
            itA0u.next();
        }
        map2.clear();
    }
}
