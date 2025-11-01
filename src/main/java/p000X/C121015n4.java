package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121015n4 {
    public Set A00 = C18170lm.A00;

    public final void A00(Map map, Map map2, int i, int i2) {
        C24750yX.A0G(map, 0);
        C24750yX.A0G(map2, 1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = new C066307b(i, i2).iterator();
        while (it.hasNext()) {
            Collection collection = (Collection) map.get(Integer.valueOf(((AbstractC09700Me) it).A00()));
            if (collection != null) {
                linkedHashSet.addAll(collection);
            }
        }
        Set setA0x = AbstractC12100Xa.A0x(linkedHashSet);
        Iterator it2 = AbstractC061104s.A02(this.A00, setA0x).iterator();
        while (it2.hasNext()) {
            map2.get(it2.next());
        }
        this.A00 = setA0x;
    }
}
