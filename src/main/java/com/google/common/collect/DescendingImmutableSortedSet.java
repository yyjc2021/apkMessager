package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;
import p000X.AnonymousClass001;
import p000X.C4GG;

/* loaded from: classes10.dex */
public final class DescendingImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    public ImmutableSortedSet forward;

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return this.forward.A0I();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet A0M() {
        throw AnonymousClass001.A0J("should never be called");
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0N */
    public ImmutableSortedSet descendingSet() {
        return this.forward;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet A0S(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        return this.forward.subSet(fromInclusive, fromElement, toInclusive, toElement).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet A0U(Object toElement, boolean inclusive) {
        return this.forward.tailSet(toElement, inclusive).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet A0W(Object fromElement, boolean inclusive) {
        return this.forward.headSet(fromElement, inclusive).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0X */
    public C4GG descendingIterator() {
        return this.forward.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object ceiling(Object element) {
        return this.forward.floor(element);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return this.forward.contains(object);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return this.forward.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet descendingSet() {
        return this.forward;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object floor(Object element) {
        return this.forward.ceiling(element);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object higher(Object element) {
        return this.forward.lower(element);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return this.forward.descendingIterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object lower(Object element) {
        return this.forward.higher(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.forward.size();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return this.forward.descendingIterator();
    }
}
