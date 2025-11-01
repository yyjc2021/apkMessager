package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultiset;
import com.google.common.collect.ConcurrentHashMultiset;
import com.google.common.collect.GeneralRange;
import com.google.common.collect.TreeMultiset;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oij */
/* loaded from: classes10.dex */
public abstract class AbstractC51025Oij<E> extends AbstractCollection<E> implements InterfaceC83833ut<E> {
    public transient Set A00;
    public transient Set A01;

    public int A02() {
        if (!(this instanceof TreeMultiset)) {
            return this instanceof ConcurrentHashMultiset ? ((ConcurrentHashMultiset) this).A00.size() : ((AbstractMapBasedMultiset) this).A01.A01;
        }
        TreeMultiset treeMultiset = (TreeMultiset) this;
        TreeMultiset.Aggregate aggregate = TreeMultiset.Aggregate.A00;
        C54077Qnw c54077Qnw = (C54077Qnw) treeMultiset.A02.A00;
        long jA00 = aggregate.A00(c54077Qnw);
        GeneralRange generalRange = treeMultiset.A00;
        if (generalRange.hasLowerBound) {
            jA00 -= TreeMultiset.A01(aggregate, c54077Qnw, treeMultiset);
        }
        if (generalRange.hasUpperBound) {
            jA00 -= TreeMultiset.A00(aggregate, c54077Qnw, treeMultiset);
        }
        return C1TD.A01(jA00);
    }

    public Iterator A03() {
        if (this instanceof TreeMultiset) {
            return new POg(new RXH((TreeMultiset) this, 0));
        }
        if (this instanceof ConcurrentHashMultiset) {
            throw AnonymousClass001.A0J("should never be called");
        }
        return new PNV((AbstractMapBasedMultiset) this);
    }

    public Iterator A04() {
        if (this instanceof TreeMultiset) {
            return new RXH((TreeMultiset) this, 0);
        }
        if (!(this instanceof ConcurrentHashMultiset)) {
            return new PNW((AbstractMapBasedMultiset) this);
        }
        ConcurrentHashMultiset concurrentHashMultiset = (ConcurrentHashMultiset) this;
        return new PO2(concurrentHashMultiset, new C37W(concurrentHashMultiset));
    }

    public void A05(Object obj) {
        int i;
        if (this instanceof TreeMultiset) {
            TreeMultiset treeMultiset = (TreeMultiset) this;
            if (treeMultiset.A00.A01(obj)) {
                C53523QMk c53523QMk = treeMultiset.A02;
                C54077Qnw c54077Qnw = (C54077Qnw) c53523QMk.A00;
                if (c54077Qnw != null) {
                    c53523QMk.A00(c54077Qnw, c54077Qnw.A09(obj, treeMultiset.comparator, new int[1]));
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof ConcurrentHashMultiset) {
            Preconditions.checkNotNull(obj);
            ConcurrentMap concurrentMap = ((ConcurrentHashMultiset) this).A00;
            AtomicInteger atomicInteger = (AtomicInteger) AnonymousClass272.A03(obj, concurrentMap);
            if (atomicInteger == null) {
                return;
            }
            do {
                i = atomicInteger.get();
                if (i == 0) {
                    return;
                }
            } while (!atomicInteger.compareAndSet(i, 0));
            concurrentMap.remove(obj, atomicInteger);
            return;
        }
        if (this instanceof AbstractMapBasedMultiset) {
            ((AbstractMapBasedMultiset) this).A00 += -C1284763i.A00(r4.A01, obj, C1AH.A02(obj));
            return;
        }
        int i2 = -AIk(obj);
        if (i2 > 0) {
            A06(obj, i2);
        } else if (i2 < 0) {
            Cnu(obj, -i2);
        }
    }

    public void A06(Object element, int occurrences) {
        long j;
        ConcurrentMap concurrentMap;
        AtomicInteger atomicInteger;
        int i;
        AtomicInteger atomicIntegerA18;
        C54077Qnw c54077QnwA0A;
        if (this instanceof TreeMultiset) {
            TreeMultiset treeMultiset = (TreeMultiset) this;
            L76.A00(occurrences, "occurrences");
            if (occurrences == 0) {
                treeMultiset.AIk(element);
                return;
            }
            Preconditions.checkArgument(treeMultiset.A00.A01(element));
            C53523QMk c53523QMk = treeMultiset.A02;
            C54077Qnw c54077Qnw = (C54077Qnw) c53523QMk.A00;
            if (c54077Qnw == null) {
                treeMultiset.comparator.compare(element, element);
                c54077QnwA0A = new C54077Qnw(element, occurrences);
                C54077Qnw c54077Qnw2 = treeMultiset.A01;
                c54077Qnw2.A07 = c54077QnwA0A;
                c54077QnwA0A.A05 = c54077Qnw2;
                c54077QnwA0A.A07 = c54077Qnw2;
                c54077Qnw2.A05 = c54077QnwA0A;
            } else {
                c54077QnwA0A = c54077Qnw.A0A(element, treeMultiset.comparator, new int[1], occurrences);
            }
            c53523QMk.A00(c54077Qnw, c54077QnwA0A);
            return;
        }
        if (this instanceof ConcurrentHashMultiset) {
            ConcurrentHashMultiset concurrentHashMultiset = (ConcurrentHashMultiset) this;
            Preconditions.checkNotNull(element);
            if (occurrences == 0) {
                concurrentHashMultiset.AIk(element);
                return;
            }
            if (occurrences <= 0) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0h("occurrences", " must be positive but was: ", occurrences));
            }
            do {
                concurrentMap = concurrentHashMultiset.A00;
                atomicInteger = (AtomicInteger) AnonymousClass272.A03(element, concurrentMap);
                if (atomicInteger == null && (atomicInteger = (AtomicInteger) concurrentMap.putIfAbsent(element, AbstractC50863Ofy.A18(occurrences))) == null) {
                    return;
                }
                do {
                    i = atomicInteger.get();
                    if (i != 0) {
                        try {
                        } catch (ArithmeticException unused) {
                            throw AbstractC50864Ofz.A0p("Overflow adding ", " occurrences to a count of ", occurrences, i);
                        }
                    } else {
                        atomicIntegerA18 = AbstractC50863Ofy.A18(occurrences);
                        if (concurrentMap.putIfAbsent(element, atomicIntegerA18) == null) {
                            return;
                        }
                    }
                } while (!atomicInteger.compareAndSet(i, AbstractC29171Hy.A00(i, occurrences)));
                return;
            } while (!concurrentMap.replace(element, atomicInteger, atomicIntegerA18));
            return;
        }
        if (!(this instanceof AbstractMapBasedMultiset)) {
            throw AnonymousClass001.A0p();
        }
        AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this;
        if (occurrences == 0) {
            abstractMapBasedMultiset.AIk(element);
            return;
        }
        Preconditions.checkArgument(C18O.A1T(occurrences), "occurrences cannot be negative: %s", occurrences);
        int iA06 = abstractMapBasedMultiset.A01.A06(element);
        if (iA06 == -1) {
            abstractMapBasedMultiset.A01.A0C(element, occurrences);
            j = abstractMapBasedMultiset.A00 + occurrences;
        } else {
            C1284763i c1284763i = abstractMapBasedMultiset.A01;
            Preconditions.checkElementIndex(iA06, c1284763i.A01);
            long j2 = c1284763i.A03[iA06];
            long j3 = occurrences;
            long j4 = j2 + j3;
            Preconditions.checkArgument(j4 <= 2147483647L, "too many occurrences: %s", j4);
            C1284763i c1284763i2 = abstractMapBasedMultiset.A01;
            Preconditions.checkElementIndex(iA06, c1284763i2.A01);
            c1284763i2.A03[iA06] = (int) j4;
            j = abstractMapBasedMultiset.A00 + j3;
        }
        abstractMapBasedMultiset.A00 = j;
    }

    public Set AQI() {
        Set pow;
        Set set = this.A00;
        if (set != null) {
            return set;
        }
        if (this instanceof ConcurrentHashMultiset) {
            ConcurrentHashMultiset concurrentHashMultiset = (ConcurrentHashMultiset) this;
            pow = new PO4(concurrentHashMultiset, concurrentHashMultiset.A00.keySet());
        } else if (this instanceof AbstractC51922PNe) {
            POX pox = new POX();
            pox.A00 = (AbstractC51922PNe) this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            pow = pox;
        } else {
            pow = new POW(this);
        }
        this.A00 = pow;
        return pow;
    }

    public int Cnu(Object element, int occurrences) {
        int i;
        int iMax;
        if (this instanceof ConcurrentHashMultiset) {
            ConcurrentHashMultiset concurrentHashMultiset = (ConcurrentHashMultiset) this;
            if (occurrences == 0) {
                return concurrentHashMultiset.AIk(element);
            }
            if (occurrences <= 0) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0h("occurrences", " must be positive but was: ", occurrences));
            }
            ConcurrentMap concurrentMap = concurrentHashMultiset.A00;
            AtomicInteger atomicInteger = (AtomicInteger) AnonymousClass272.A03(element, concurrentMap);
            if (atomicInteger != null) {
                do {
                    i = atomicInteger.get();
                    if (i != 0) {
                        iMax = Math.max(0, i - occurrences);
                    }
                } while (!atomicInteger.compareAndSet(i, iMax));
                if (iMax != 0) {
                    return i;
                }
                concurrentMap.remove(element, atomicInteger);
                return i;
            }
            return 0;
        }
        AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this;
        if (occurrences == 0) {
            return abstractMapBasedMultiset.AIk(element);
        }
        Preconditions.checkArgument(C18O.A1T(occurrences), "occurrences cannot be negative: %s", occurrences);
        int iA06 = abstractMapBasedMultiset.A01.A06(element);
        if (iA06 == -1) {
            return 0;
        }
        C1284763i c1284763i = abstractMapBasedMultiset.A01;
        Preconditions.checkElementIndex(iA06, c1284763i.A01);
        int i2 = c1284763i.A03[iA06];
        if (i2 > occurrences) {
            C1284763i c1284763i2 = abstractMapBasedMultiset.A01;
            Preconditions.checkElementIndex(iA06, c1284763i2.A01);
            c1284763i2.A03[iA06] = i2 - occurrences;
        } else {
            C1284763i c1284763i3 = abstractMapBasedMultiset.A01;
            C1284763i.A00(c1284763i3, c1284763i3.A05[iA06], (int) (c1284763i3.A04[iA06] >>> 32));
            occurrences = i2;
        }
        abstractMapBasedMultiset.A00 -= occurrences;
        return i2;
    }

    @Override // p000X.InterfaceC83833ut
    public boolean Cxu(int i, Object obj) {
        int i2;
        if (this instanceof ConcurrentHashMultiset) {
            Preconditions.checkNotNull(obj);
            L76.A00(i, "oldCount");
            ConcurrentMap concurrentMap = ((ConcurrentHashMultiset) this).A00;
            AtomicInteger atomicInteger = (AtomicInteger) AnonymousClass272.A03(obj, concurrentMap);
            if (atomicInteger == null || (i2 = atomicInteger.get()) != i || !atomicInteger.compareAndSet(i2, 0)) {
                return false;
            }
            concurrentMap.remove(obj, atomicInteger);
        } else if (this instanceof AbstractMapBasedMultiset) {
            AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this;
            L76.A00(i, "oldCount");
            int iA06 = abstractMapBasedMultiset.A01.A06(obj);
            if (iA06 == -1) {
                return false;
            }
            C1284763i c1284763i = abstractMapBasedMultiset.A01;
            Preconditions.checkElementIndex(iA06, c1284763i.A01);
            if (c1284763i.A03[iA06] != i) {
                return false;
            }
            C1284763i c1284763i2 = abstractMapBasedMultiset.A01;
            C1284763i.A00(c1284763i2, c1284763i2.A05[iA06], (int) (c1284763i2.A04[iA06] >>> 32));
            abstractMapBasedMultiset.A00 -= i;
        } else {
            L76.A00(i, "oldCount");
            if (AIk(obj) != i) {
                return false;
            }
            A05(obj);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public final boolean add(Object element) {
        A06(element, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        Preconditions.checkNotNull(collection);
        if (!(collection instanceof InterfaceC83833ut)) {
            if (collection.isEmpty()) {
                return false;
            }
            return AbstractC29311Iu.A04(this, collection.iterator());
        }
        InterfaceC83833ut interfaceC83833ut = (InterfaceC83833ut) collection;
        if (!(interfaceC83833ut instanceof AbstractMapBasedMultiset)) {
            if (interfaceC83833ut.isEmpty()) {
                return false;
            }
            for (QRh qRh : interfaceC83833ut.entrySet()) {
                A06(qRh.A01(), qRh.A00());
            }
            return true;
        }
        AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) interfaceC83833ut;
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        C1284763i c1284763i = abstractMapBasedMultiset.A01;
        int iA03 = c1284763i.A03();
        while (iA03 >= 0) {
            Preconditions.checkElementIndex(iA03, c1284763i.A01);
            Object obj = c1284763i.A05[iA03];
            C1284763i c1284763i2 = abstractMapBasedMultiset.A01;
            Preconditions.checkElementIndex(iA03, c1284763i2.A01);
            A06(obj, c1284763i2.A03[iA03]);
            c1284763i = abstractMapBasedMultiset.A01;
            iA03 = c1284763i.A04(iA03);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public boolean contains(Object element) {
        return AIk(element) > 0;
    }

    @Override // p000X.InterfaceC83833ut
    public Set entrySet() {
        Set c51921PNd = this.A01;
        if (c51921PNd == null) {
            c51921PNd = this instanceof ConcurrentHashMultiset ? new C51921PNd((ConcurrentHashMultiset) this) : new POY(this);
            this.A01 = c51921PNd;
        }
        return c51921PNd;
    }

    @Override // java.util.Collection, p000X.InterfaceC83833ut
    public final boolean equals(Object object) {
        return QTY.A01(this, object);
    }

    @Override // java.util.Collection, p000X.InterfaceC83833ut
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public final boolean remove(Object element) {
        return Cnu(element, 1) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection elementsToRemove) {
        if (elementsToRemove instanceof InterfaceC83833ut) {
            elementsToRemove = ((InterfaceC83833ut) elementsToRemove).AQI();
        }
        return AQI().removeAll(elementsToRemove);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection elementsToRetain) {
        Preconditions.checkNotNull(elementsToRetain);
        if (elementsToRetain instanceof InterfaceC83833ut) {
            elementsToRetain = ((InterfaceC83833ut) elementsToRetain).AQI();
        }
        return AQI().retainAll(elementsToRetain);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
