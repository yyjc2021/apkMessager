package p000X;

import com.google.common.collect.BoundType;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class POX<E> extends SortedMultisets.ElementSet<E> implements NavigableSet<E>, SortedSet {
    public InterfaceC56189Rxn A00;

    public /* bridge */ /* synthetic */ InterfaceC83833ut A00() {
        return this.A00;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object e) {
        QRh qRhAUr = this.A00.DEZ(BoundType.CLOSED, e).AUr();
        if (qRhAUr == null) {
            return null;
        }
        return qRhAUr.A01();
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return this.A00.comparator();
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        InterfaceC56189Rxn interfaceC56189RxnANr = this.A00.ANr();
        POX pox = new POX();
        pox.A00 = interfaceC56189RxnANr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pox;
    }

    @Override // java.util.SortedSet
    public Object first() {
        QRh qRhAUr = this.A00.AUr();
        if (qRhAUr != null) {
            return qRhAUr.A01();
        }
        throw AnonymousClass001.A14();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object e) {
        QRh qRhBd2 = this.A00.BS7(BoundType.CLOSED, e).Bd2();
        if (qRhBd2 == null) {
            return null;
        }
        return qRhBd2.A01();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        return this.A00.BS7(BoundType.OPEN, toElement).AQH();
    }

    @Override // java.util.NavigableSet
    public Object higher(Object e) {
        QRh qRhAUr = this.A00.DEZ(BoundType.OPEN, e).AUr();
        if (qRhAUr == null) {
            return null;
        }
        return qRhAUr.A01();
    }

    @Override // java.util.NavigableSet, java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new POg(this.A00.entrySet().iterator());
    }

    @Override // java.util.SortedSet
    public Object last() {
        QRh qRhBd2 = this.A00.Bd2();
        if (qRhBd2 != null) {
            return qRhBd2.A01();
        }
        throw AnonymousClass001.A14();
    }

    @Override // java.util.NavigableSet
    public Object lower(Object e) {
        QRh qRhBd2 = this.A00.BS7(BoundType.OPEN, e).Bd2();
        if (qRhBd2 == null) {
            return null;
        }
        return qRhBd2.A01();
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        QRh qRhChb = this.A00.Chb();
        if (qRhChb == null) {
            return null;
        }
        return qRhChb.A01();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        QRh qRhChc = this.A00.Chc();
        if (qRhChc == null) {
            return null;
        }
        return qRhChc.A01();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        return this.A00.DDi(BoundType.CLOSED, BoundType.OPEN, fromElement, toElement).AQH();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        return this.A00.DEZ(BoundType.CLOSED, fromElement).AQH();
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object toElement, boolean inclusive) {
        BoundType boundType;
        InterfaceC56189Rxn interfaceC56189Rxn = this.A00;
        if (inclusive) {
            boundType = BoundType.CLOSED;
        } else {
            boundType = BoundType.OPEN;
        }
        InterfaceC56189Rxn interfaceC56189RxnBS7 = interfaceC56189Rxn.BS7(boundType, toElement);
        POX pox = new POX();
        pox.A00 = interfaceC56189RxnBS7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pox;
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive) {
        BoundType boundType;
        BoundType boundType2;
        InterfaceC56189Rxn interfaceC56189Rxn = this.A00;
        if (fromInclusive) {
            boundType = BoundType.CLOSED;
        } else {
            boundType = BoundType.OPEN;
        }
        if (toInclusive) {
            boundType2 = BoundType.CLOSED;
        } else {
            boundType2 = BoundType.OPEN;
        }
        InterfaceC56189Rxn interfaceC56189RxnDDi = interfaceC56189Rxn.DDi(boundType, boundType2, fromElement, toElement);
        POX pox = new POX();
        pox.A00 = interfaceC56189RxnDDi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pox;
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object fromElement, boolean inclusive) {
        BoundType boundType;
        InterfaceC56189Rxn interfaceC56189Rxn = this.A00;
        if (inclusive) {
            boundType = BoundType.CLOSED;
        } else {
            boundType = BoundType.OPEN;
        }
        InterfaceC56189Rxn interfaceC56189RxnDEZ = interfaceC56189Rxn.DEZ(boundType, fromElement);
        POX pox = new POX();
        pox.A00 = interfaceC56189RxnDEZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pox;
    }
}
