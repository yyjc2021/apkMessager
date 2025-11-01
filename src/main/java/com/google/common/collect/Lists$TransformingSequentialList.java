package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import p000X.POj;

/* loaded from: classes10.dex */
public class Lists$TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
    public static final long serialVersionUID = 0;
    public final List fromList;
    public final Function function;

    @NeverInline
    public Lists$TransformingSequentialList(Function fromList, List function) {
        Preconditions.checkNotNull(function);
        this.fromList = function;
        Preconditions.checkNotNull(fromList);
        this.function = fromList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator listIterator(final int index) {
        return new POj(this, this.fromList.listIterator(index));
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
