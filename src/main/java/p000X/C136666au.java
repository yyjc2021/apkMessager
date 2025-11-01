package p000X;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6au */
/* loaded from: classes4.dex */
public final class C136666au implements InterfaceC22039Aeb {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public final void A00(List list, Function1 function1) {
        BTQ btq = new BTQ(20, function1, new CopyOnWriteArraySet(list), new CopyOnWriteArraySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.A00.put(it.next(), btq);
        }
    }

    @Override // p000X.InterfaceC22039Aeb
    public void CgG(String str, List list) {
        BTQ btq = (BTQ) this.A00.remove(str);
        if (btq != null) {
            AbstractCollection abstractCollection = (AbstractCollection) btq.A02;
            AbstractCollection abstractCollection2 = (AbstractCollection) btq.A00;
            if (abstractCollection.isEmpty()) {
                return;
            }
            if (abstractCollection.remove(str)) {
                abstractCollection2.addAll(list);
            }
            if (abstractCollection.isEmpty()) {
                ((Function1) btq.A01).invoke(AbstractC12100Xa.A0m(abstractCollection2));
            }
        }
    }
}
