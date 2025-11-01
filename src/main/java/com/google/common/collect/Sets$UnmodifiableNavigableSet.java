package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import p000X.AnonymousClass001;
import p000X.C27C;
import p000X.C4GG;
import p000X.C678937q;
import p000X.PO6;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Sets$UnmodifiableNavigableSet<E> extends PO6<E> implements NavigableSet<E>, Serializable {
    public static final long serialVersionUID = 0;
    public transient Sets$UnmodifiableNavigableSet A00;
    public NavigableSet delegate;
    public SortedSet unmodifiableDelegate;

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.unmodifiableDelegate;
    }

    @Override // p000X.C44M
    public /* bridge */ /* synthetic */ Collection A02() {
        return this.unmodifiableDelegate;
    }

    @Override // p000X.C46Y
    public /* bridge */ /* synthetic */ Set A03() {
        return this.unmodifiableDelegate;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object e) {
        return this.delegate.ceiling(e);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        Iterator<E> itDescendingIterator = this.delegate.descendingIterator();
        Preconditions.checkNotNull(itDescendingIterator);
        return itDescendingIterator instanceof C4GG ? itDescendingIterator : new C678937q(itDescendingIterator);
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        Sets$UnmodifiableNavigableSet sets$UnmodifiableNavigableSet = this.A00;
        if (sets$UnmodifiableNavigableSet != null) {
            return sets$UnmodifiableNavigableSet;
        }
        NavigableSet<E> navigableSetDescendingSet = this.delegate.descendingSet();
        Sets$UnmodifiableNavigableSet sets$UnmodifiableNavigableSet2 = new Sets$UnmodifiableNavigableSet();
        Preconditions.checkNotNull(navigableSetDescendingSet);
        sets$UnmodifiableNavigableSet2.delegate = navigableSetDescendingSet;
        sets$UnmodifiableNavigableSet2.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSetDescendingSet);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = sets$UnmodifiableNavigableSet2;
        sets$UnmodifiableNavigableSet2.A00 = this;
        return sets$UnmodifiableNavigableSet2;
    }

    @Override // java.util.NavigableSet
    public Object floor(Object e) {
        return this.delegate.floor(e);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object toElement, boolean inclusive) {
        return C27C.A06(this.delegate.headSet(toElement, inclusive));
    }

    @Override // java.util.NavigableSet
    public Object higher(Object e) {
        return this.delegate.higher(e);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object e) {
        return this.delegate.lower(e);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive) {
        return C27C.A06(this.delegate.subSet(fromElement, fromInclusive, toElement, toInclusive));
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object fromElement, boolean inclusive) {
        return C27C.A06(this.delegate.tailSet(fromElement, inclusive));
    }
}
