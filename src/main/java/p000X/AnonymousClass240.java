package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* renamed from: X.240 */
/* loaded from: classes2.dex */
public final class AnonymousClass240 {
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ConcurrentHashMap A02 = new ConcurrentHashMap();
    public final ConcurrentSkipListSet A03 = new ConcurrentSkipListSet();
    public final List A00 = new ArrayList();

    public void A00(int i) {
        ConcurrentSkipListSet concurrentSkipListSet = this.A03;
        Integer numValueOf = Integer.valueOf(i);
        concurrentSkipListSet.add(numValueOf);
        AbstractCollection abstractCollection = (AbstractCollection) this.A02.remove(numValueOf);
        if (abstractCollection == null || abstractCollection.isEmpty()) {
            return;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ConcurrentHashMap concurrentHashMap = this.A01;
            AbstractCollection abstractCollection2 = (AbstractCollection) concurrentHashMap.get(next);
            if (abstractCollection2 != null) {
                abstractCollection2.remove(numValueOf);
                if (abstractCollection2.isEmpty()) {
                    concurrentHashMap.remove(next);
                    for (C467823z c467823z : this.A00) {
                        synchronized (c467823z) {
                            AnonymousClass258 anonymousClass258 = (AnonymousClass258) c467823z.A00.remove(next);
                            if (anonymousClass258 != null) {
                                C467423v c467423v = ((C3CU) c467823z).A00.A00;
                                c467423v.A01.addFirst(anonymousClass258);
                                c467423v.A01();
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }
}
