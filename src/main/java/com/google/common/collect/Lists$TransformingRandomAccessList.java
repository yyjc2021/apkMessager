package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p000X.AnonymousClass453;
import p000X.C0RU;

/* loaded from: classes2.dex */
public class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
    public static final long serialVersionUID = 0;
    public final List fromList;
    public final Function function;

    public Lists$TransformingRandomAccessList(Function fromList, List function) {
        if (function == null) {
            Preconditions.checkNotNull(function);
            throw C0RU.createAndThrow();
        }
        this.fromList = function;
        this.function = fromList;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        return this.function.apply(this.fromList.get(index));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        return new AnonymousClass453(this.fromList.listIterator(index)) { // from class: X.2Q3
            public C2Q3(ListIterator backingIterator) {
                super(backingIterator);
            }

            @Override // p000X.AbstractC90804Lq
            public Object A00(Object from) {
                return this.A00.function.apply(from);
            }
        };
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int index) {
        return this.function.apply(this.fromList.remove(index));
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        this.fromList.subList(fromIndex, toIndex).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.fromList.size();
    }
}
