package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* renamed from: X.23z */
/* loaded from: classes2.dex */
public final class C467823z extends C3CU {
    public Map A00;
    public final C0M4 A01;

    public C467823z() {
        C271818c c271818c = new C271818c(16717);
        this.A01 = c271818c;
        this.A00 = Collections.synchronizedMap(new HashMap());
        ((AnonymousClass240) c271818c.get()).A00.add(this);
    }

    @Override // p000X.C3CU
    public synchronized boolean A00(AnonymousClass258 anonymousClass258) {
        AnonymousClass240 anonymousClass240 = (AnonymousClass240) this.A01.get();
        Integer numValueOf = Integer.valueOf(anonymousClass258.A01.A00);
        ConcurrentHashMap concurrentHashMap = anonymousClass240.A01;
        ConcurrentSkipListSet concurrentSkipListSet = (ConcurrentSkipListSet) concurrentHashMap.get(numValueOf);
        if (concurrentSkipListSet != null && !concurrentSkipListSet.isEmpty()) {
            Iterator it = concurrentSkipListSet.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (anonymousClass240.A03.contains(next)) {
                    it.remove();
                    ConcurrentHashMap concurrentHashMap2 = anonymousClass240.A02;
                    ConcurrentSkipListSet concurrentSkipListSet2 = (ConcurrentSkipListSet) concurrentHashMap2.get(next);
                    if (concurrentSkipListSet2 != null) {
                        concurrentSkipListSet2.remove(numValueOf);
                        if (concurrentSkipListSet2.isEmpty()) {
                            concurrentHashMap2.remove(next);
                        }
                    }
                }
            }
            if (!concurrentSkipListSet.isEmpty()) {
                this.A00.put(numValueOf, anonymousClass258);
                return false;
            }
        }
        concurrentHashMap.remove(numValueOf);
        return true;
    }
}
