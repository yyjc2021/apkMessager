package p000X;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RXB implements Comparator, InterfaceC165517o7 {
    public final float A00;
    public final long A01;
    public final Map A02;
    public final int A03;
    public final Map A04;
    public final NavigableSet A05;
    public final AtomicLong A06 = new AtomicLong(0);

    public RXB(long j, int i, double d) {
        j = j <= 0 ? 104857600L : j;
        d = d <= 0.0d ? 0.10000000149011612d : d;
        this.A02 = AnonymousClass001.A0w();
        this.A04 = AnonymousClass001.A0w();
        this.A05 = new TreeSet(this);
        this.A01 = j;
        this.A03 = i;
        this.A00 = (float) d;
    }

    private final void A00(InterfaceC165007nB interfaceC165007nB, String str, long j) {
        NavigableSet navigableSet;
        try {
            AbstractC115865ce.A01("perVideoLRUEvict");
            String strA00 = AbstractC116855eM.A00(str);
            if (strA00 != null && (navigableSet = (NavigableSet) this.A04.get(strA00)) != null) {
                while (true) {
                    if (((Long) this.A02.get(strA00)) == null || r0.longValue() / this.A01 < this.A00 || navigableSet.isEmpty()) {
                        break;
                    } else if (interfaceC165007nB instanceof C116325dU) {
                        ((C116325dU) interfaceC165007nB).A06((C116825eJ) navigableSet.first(), "lru_policy");
                    } else {
                        interfaceC165007nB.Cpa((C116825eJ) navigableSet.first());
                    }
                }
            }
            while (this.A06.get() + j > this.A01) {
                try {
                    C116825eJ c116825eJ = (C116825eJ) this.A05.first();
                    if (c116825eJ != null) {
                        interfaceC165007nB.Cpa(c116825eJ);
                    }
                } catch (NoSuchElementException unused) {
                    AbstractC103564sq.A02("PerVideoLruCacheEvictor", "mLeastRecentlyUsed is empty while trying global eviction", new Object[0]);
                }
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0I(interfaceC165007nB, c116825eJ);
        this.A05.add(c116825eJ);
        AtomicLong atomicLong = this.A06;
        long j = c116825eJ.A03;
        atomicLong.addAndGet(j);
        String str = c116825eJ.A06;
        String strA00 = AbstractC116855eM.A00(str);
        Map map = this.A02;
        Number numberA0m = C18N.A0m(strA00, map);
        map.put(strA00, numberA0m != null ? Long.valueOf(numberA0m.longValue() + j) : Long.valueOf(j));
        if (c116825eJ.A04 > this.A03) {
            Map map2 = this.A04;
            Collection collection = (Collection) map2.get(strA00);
            if (collection != null) {
                collection.add(c116825eJ);
            } else {
                TreeSet treeSet = new TreeSet(this);
                treeSet.add(c116825eJ);
                map2.put(strA00, treeSet);
            }
        }
        if (str != null) {
            A00(interfaceC165007nB, str, 0L);
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(c116825eJ, 1);
        String strA00 = AbstractC116855eM.A00(c116825eJ.A06);
        if (strA00 != null) {
            Map map = this.A02;
            Number numberA0m = C18N.A0m(strA00, map);
            if (numberA0m != null) {
                long jLongValue = numberA0m.longValue() - c116825eJ.A03;
                Long lValueOf = Long.valueOf(jLongValue);
                if (jLongValue <= 0) {
                    map.remove(strA00);
                } else {
                    map.put(strA00, lValueOf);
                }
            }
            Map map2 = this.A04;
            Collection collection = (Collection) map2.get(strA00);
            if (collection != null) {
                collection.remove(c116825eJ);
                if (collection.isEmpty()) {
                    map2.remove(strA00);
                }
            }
        }
        this.A05.remove(c116825eJ);
        this.A06.addAndGet(-c116825eJ.A03);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        CVO(interfaceC165007nB, c116825eJ);
        CVN(interfaceC165007nB, c116825eJ2);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        CVO(interfaceC165007nB, c116825eJ);
        CVN(interfaceC165007nB, c116825eJ2);
    }

    @Override // p000X.InterfaceC165517o7
    public void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
        C24750yX.A0I(interfaceC165007nB, str);
        A00(interfaceC165007nB, str, j2);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C116825eJ c116825eJ = (C116825eJ) obj;
        C116825eJ c116825eJ2 = (C116825eJ) obj2;
        boolean zA0V = C24750yX.A0V(c116825eJ, c116825eJ2);
        long j = c116825eJ.A02;
        long j2 = c116825eJ2.A02;
        if (j - j2 == 0) {
            return c116825eJ.compareTo(c116825eJ2);
        }
        if (j < j2) {
            return -1;
        }
        return zA0V ? 1 : 0;
    }
}
