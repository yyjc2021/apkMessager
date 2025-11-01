package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C4GG;

/* loaded from: classes3.dex */
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {
    public static final Object[] A00 = new Object[0];
    public static final long serialVersionUID = 912559;

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException(C18M.A00(66));
    }

    public int A0G() {
        throw AnonymousClass001.A0p();
    }

    public int A0H() {
        throw AnonymousClass001.A0p();
    }

    public abstract boolean A0I();

    public Object[] A0J() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(Object e) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection newElements) {
        throw AnonymousClass001.A0p();
    }

    public ImmutableList asList() {
        return isEmpty() ? ImmutableList.m410of() : ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object object);

    public int copyIntoArray(Object[] dst, int offset) {
        C4GG it = iterator();
        while (it.hasNext()) {
            dst[offset] = it.next();
            offset++;
        }
        return offset;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract C4GG iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object object) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection oldElements) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection elementsToKeep) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] other) {
        if (other == null) {
            Preconditions.checkNotNull(other);
            throw C0RU.createAndThrow();
        }
        int size = size();
        int length = other.length;
        if (length < size) {
            Object[] objArrA0J = A0J();
            if (objArrA0J != null) {
                return Arrays.copyOfRange(objArrA0J, A0H(), A0G(), other.getClass());
            }
            if (length != 0) {
                other = Arrays.copyOf(other, 0);
            }
            other = Arrays.copyOf(other, size);
        } else if (length > size) {
            other[size] = null;
        }
        copyIntoArray(other, 0);
        return other;
    }

    public Object writeReplace() {
        return new ImmutableList.SerializedForm(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(A00);
    }
}
