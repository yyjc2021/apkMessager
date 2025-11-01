package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import p000X.C4GG;
import p000X.InterfaceC165577oE;
import p000X.InterfaceC83833ut;

/* loaded from: classes4.dex */
public final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    public static final RegularImmutableSortedSet A01 = new RegularImmutableSortedSet(ImmutableList.m410of(), NaturalOrdering.A02);
    public final transient ImmutableList A00;

    public RegularImmutableSortedSet(ImmutableList elements, Comparator comparator) {
        super(comparator);
        this.A00 = elements;
    }

    public static boolean A0E(Iterable comparator, Comparator elements) {
        Comparator<? super E> comparator2;
        Preconditions.checkNotNull(elements);
        Preconditions.checkNotNull(comparator);
        if (comparator instanceof SortedSet) {
            comparator2 = ((SortedSet) comparator).comparator();
            if (comparator2 == null) {
                comparator2 = NaturalOrdering.A02;
            }
        } else {
            if (!(comparator instanceof InterfaceC165577oE)) {
                return false;
            }
            comparator2 = ((InterfaceC165577oE) comparator).comparator();
        }
        return elements.equals(comparator2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int A0G() {
        return this.A00.A0G();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int A0H() {
        return this.A00.A0H();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return this.A00.A0I();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] A0J() {
        return this.A00.A0J();
    }

    public int A0Y(Object toElement, boolean inclusive) {
        ImmutableList immutableList = this.A00;
        Preconditions.checkNotNull(toElement);
        int iBinarySearch = Collections.binarySearch(immutableList, toElement, comparator());
        return iBinarySearch >= 0 ? inclusive ? iBinarySearch + 1 : iBinarySearch : iBinarySearch ^ (-1);
    }

    public int A0Z(Object fromElement, boolean inclusive) {
        ImmutableList immutableList = this.A00;
        Preconditions.checkNotNull(fromElement);
        int iBinarySearch = Collections.binarySearch(immutableList, fromElement, comparator());
        return iBinarySearch >= 0 ? !inclusive ? iBinarySearch + 1 : iBinarySearch : iBinarySearch ^ (-1);
    }

    public RegularImmutableSortedSet A0a(int newFromIndex, int newToIndex) {
        return (newFromIndex == 0 && newToIndex == size()) ? this : newFromIndex < newToIndex ? new RegularImmutableSortedSet(this.A00.subList(newFromIndex, newToIndex), this.A01) : ImmutableSortedSet.A0C(this.A01);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        return this.A00;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o != null) {
            try {
                if (Collections.binarySearch(this.A00, o, this.A01) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection targets) {
        if (targets instanceof InterfaceC83833ut) {
            targets = ((InterfaceC83833ut) targets).AQI();
        }
        if (!A0E(targets, comparator()) || targets.size() <= 1) {
            return super.containsAll(targets);
        }
        C4GG it = this.A00.iterator();
        Iterator<E> it2 = targets.iterator();
        if (!it.hasNext()) {
            return false;
        }
        E next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iCompare = this.A01.compare(next2, next);
                if (iCompare >= 0) {
                    if (iCompare != 0) {
                        break;
                    }
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        return this.A00.copyIntoArray(dst, offset);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object != this) {
            if (!(object instanceof Set)) {
                return false;
            }
            Set set = (Set) object;
            if (size() != set.size()) {
                return false;
            }
            if (!isEmpty()) {
                Comparator comparator = this.A01;
                if (!A0E(set, comparator)) {
                    return containsAll(set);
                }
                Iterator<E> it = set.iterator();
                try {
                    C4GG it2 = this.A00.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        E next2 = it.next();
                        if (next2 == null || comparator.compare(next, next2) != 0) {
                            return false;
                        }
                    }
                } catch (ClassCastException | NoSuchElementException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return this.A00.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.size();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return this.A00.iterator();
    }
}
