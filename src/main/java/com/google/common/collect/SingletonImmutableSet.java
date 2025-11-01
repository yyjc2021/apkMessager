package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C28141Cr;
import p000X.C4GG;

/* loaded from: classes2.dex */
public final class SingletonImmutableSet<E> extends ImmutableSet<E> {
    public final transient Object A00;

    public SingletonImmutableSet(Object element) {
        if (element != null) {
            this.A00 = element;
        } else {
            Preconditions.checkNotNull(element);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        return ImmutableList.m411of(this.A00);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object target) {
        return this.A00.equals(target);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        dst[offset] = this.A00;
        return offset + 1;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.A00.hashCode();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return new C28141Cr(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractC10760Rg.A0O(this.A00.toString(), '[', ']');
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return new C28141Cr(this.A00);
    }
}
