package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4qx */
/* loaded from: classes4.dex */
public final class C102774qx implements OZY {
    public final Map A00 = new LinkedHashMap();

    @Override // p000X.OZY
    public boolean AI1(C103674t1 c103674t1) {
        return this.A00.containsKey(c103674t1);
    }

    @Override // p000X.OZY
    public C5KQ Cnx(C103674t1 c103674t1) {
        C24750yX.A0G(c103674t1, 0);
        return (C5KQ) this.A00.remove(c103674t1);
    }

    @Override // p000X.OZY
    public List Cny(String str) {
        C24750yX.A0G(str, 0);
        Map map = this.A00;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (C24750yX.areEqual(((C103674t1) entryA13.getKey()).A01, str)) {
                AbstractC93754aD.A1P(linkedHashMap, entryA13);
            }
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (it2.hasNext()) {
            map.remove(it2.next());
        }
        return AbstractC12100Xa.A0m(linkedHashMap.values());
    }

    @Override // p000X.OZY
    public C5KQ DFN(C103674t1 c103674t1) {
        Map map = this.A00;
        Object c5kq = map.get(c103674t1);
        if (c5kq == null) {
            c5kq = new C5KQ(c103674t1);
            map.put(c103674t1, c5kq);
        }
        return (C5KQ) c5kq;
    }
}
