package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import p000X.AbstractC53412Zr;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C1AF;
import p000X.C4GG;
import p000X.C678337e;
import p000X.InterfaceC165577oE;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public abstract class ImmutableSortedSet<E> extends ImmutableSet<E> implements NavigableSet<E>, InterfaceC165577oE<E> {
    public static final long serialVersionUID = 912559;
    public transient ImmutableSortedSet A00;
    public final transient Comparator A01;

    /* loaded from: classes2.dex */
    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public Comparator comparator;
        public Object[] elements;

        public Object readResolve() {
            C678337e c678337e = new C678337e(this.comparator);
            c678337e.A0C(this.elements);
            return c678337e.build();
        }
    }

    public ImmutableSortedSet(Comparator comparator) {
        this.A01 = comparator;
    }

    public static RegularImmutableSortedSet A0C(Comparator comparator) {
        if (NaturalOrdering.A02.equals(comparator)) {
            return RegularImmutableSortedSet.A01;
        }
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        return new RegularImmutableSortedSet(ImmutableList.m410of(), comparator);
    }

    public static RegularImmutableSortedSet A0D(Comparator comparator, Object[] n, int contents) {
        if (contents == 0) {
            return A0C(comparator);
        }
        C1AF.A00(n, contents);
        Arrays.sort(n, 0, contents, comparator);
        int i = 1;
        for (int i2 = 1; i2 < contents; i2++) {
            Object obj = n[i2];
            if (comparator.compare(obj, n[i - 1]) != 0) {
                n[i] = obj;
                i++;
            }
        }
        Arrays.fill(n, i, contents, (Object) null);
        if (i < n.length / 2) {
            n = Arrays.copyOf(n, i);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(n, i), comparator);
    }

    private void readObject(ObjectInputStream unused) throws InvalidObjectException {
        throw new InvalidObjectException(C18M.A00(66));
    }

    public ImmutableSortedSet A0M() {
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        Comparator comparatorReverseOrder = Collections.reverseOrder(regularImmutableSortedSet.A01);
        return regularImmutableSortedSet.isEmpty() ? A0C(comparatorReverseOrder) : new RegularImmutableSortedSet(regularImmutableSortedSet.A00.reverse(), comparatorReverseOrder);
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0N */
    public ImmutableSortedSet descendingSet() {
        ImmutableSortedSet immutableSortedSet = this.A00;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet immutableSortedSetA0M = A0M();
        this.A00 = immutableSortedSetA0M;
        immutableSortedSetA0M.A00 = this;
        return immutableSortedSetA0M;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: A0O */
    public ImmutableSortedSet headSet(Object toElement) {
        return headSet(toElement, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: A0P */
    public ImmutableSortedSet tailSet(Object fromElement) {
        return tailSet(fromElement, true);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: A0Q */
    public ImmutableSortedSet subSet(Object fromElement, Object toElement) {
        return subSet(fromElement, toElement, true, false);
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0R */
    public ImmutableSortedSet subSet(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(fromInclusive);
        Preconditions.checkArgument(this.A01.compare(fromElement, fromInclusive) <= 0);
        return A0S(fromElement, fromInclusive, toElement, toInclusive);
    }

    public ImmutableSortedSet A0S(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        return A0W(fromElement, toElement).A0U(fromInclusive, toInclusive);
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0T */
    public ImmutableSortedSet headSet(Object toElement, boolean inclusive) {
        Preconditions.checkNotNull(toElement);
        return A0U(toElement, inclusive);
    }

    public ImmutableSortedSet A0U(Object toElement, boolean inclusive) {
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.A0a(0, regularImmutableSortedSet.A0Y(toElement, inclusive));
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0V */
    public ImmutableSortedSet tailSet(Object fromElement, boolean inclusive) {
        Preconditions.checkNotNull(fromElement);
        return A0W(fromElement, inclusive);
    }

    public ImmutableSortedSet A0W(Object fromElement, boolean inclusive) {
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.A0a(regularImmutableSortedSet.A0Z(fromElement, inclusive), regularImmutableSortedSet.size());
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0X */
    public C4GG descendingIterator() {
        return ((RegularImmutableSortedSet) this).A00.reverse().iterator();
    }

    public Object ceiling(Object e) {
        if (!(this instanceof RegularImmutableSortedSet)) {
            return AbstractC53412Zr.A09(tailSet(e, true), null);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        int iA0Z = regularImmutableSortedSet.A0Z(e, true);
        if (iA0Z == regularImmutableSortedSet.size()) {
            return null;
        }
        return regularImmutableSortedSet.A00.get(iA0Z);
    }

    @Override // java.util.SortedSet, p000X.InterfaceC165577oE
    public Comparator comparator() {
        return this.A01;
    }

    public Object first() {
        if (!(this instanceof RegularImmutableSortedSet)) {
            return iterator().next();
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        if (regularImmutableSortedSet.isEmpty()) {
            throw new NoSuchElementException();
        }
        return C18N.A0p(regularImmutableSortedSet.A00);
    }

    public Object floor(Object e) {
        if (!(this instanceof RegularImmutableSortedSet)) {
            C4GG c4ggDescendingIterator = headSet(e, true).descendingIterator();
            if (c4ggDescendingIterator.hasNext()) {
                return c4ggDescendingIterator.next();
            }
            return null;
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        int iA0Y = regularImmutableSortedSet.A0Y(e, true) - 1;
        if (iA0Y == -1) {
            return null;
        }
        return regularImmutableSortedSet.A00.get(iA0Y);
    }

    public Object higher(Object e) {
        if (!(this instanceof RegularImmutableSortedSet)) {
            return AbstractC53412Zr.A09(tailSet(e, false), null);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        int iA0Z = regularImmutableSortedSet.A0Z(e, false);
        if (iA0Z == regularImmutableSortedSet.size()) {
            return null;
        }
        return regularImmutableSortedSet.A00.get(iA0Z);
    }

    public Object last() {
        if (!(this instanceof RegularImmutableSortedSet)) {
            return descendingIterator().next();
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        if (regularImmutableSortedSet.isEmpty()) {
            throw new NoSuchElementException();
        }
        return regularImmutableSortedSet.A00.get(regularImmutableSortedSet.size() - 1);
    }

    public Object lower(Object e) {
        if (!(this instanceof RegularImmutableSortedSet)) {
            C4GG c4ggDescendingIterator = headSet(e, false).descendingIterator();
            if (c4ggDescendingIterator.hasNext()) {
                return c4ggDescendingIterator.next();
            }
            return null;
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        int iA0Y = regularImmutableSortedSet.A0Y(e, false) - 1;
        if (iA0Y == -1) {
            return null;
        }
        return regularImmutableSortedSet.A00.get(iA0Y);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw AnonymousClass001.A0p();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        Comparator comparator = this.A01;
        Object[] array = toArray();
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.comparator = comparator;
        serializedForm.elements = array;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
