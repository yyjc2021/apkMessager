package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C101614od;
import p000X.C4GG;
import p000X.QGW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class EmptyContiguousSet<C extends Comparable> extends ContiguousSet<C> {

    public final class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public QGW domain;

        private Object readResolve() {
            QGW qgw = this.domain;
            EmptyContiguousSet emptyContiguousSet = new EmptyContiguousSet(NaturalOrdering.A02);
            emptyContiguousSet.domain = qgw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return emptyContiguousSet;
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    public boolean A0L() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0S(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        return this;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0U(Object toElement, boolean inclusive) {
        return this;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0W(Object fromElement, boolean fromInclusive) {
        return this;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0X */
    public C4GG descendingIterator() {
        return C101614od.A01;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        return ImmutableList.m410of();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return C101614od.A01;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object instanceof Set) {
            return ((Set) object).isEmpty();
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object first() {
        throw AnonymousClass001.A14();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return C101614od.A01;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object last() {
        throw AnonymousClass001.A14();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // com.google.common.collect.ContiguousSet, java.util.AbstractCollection
    public String toString() {
        return "[]";
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        QGW qgw = this.domain;
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.domain = qgw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return C101614od.A01;
    }
}
