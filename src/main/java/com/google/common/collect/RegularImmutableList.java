package com.google.common.collect;

import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class RegularImmutableList<E> extends ImmutableList<E> {
    public static final ImmutableList A02 = new RegularImmutableList(new Object[0], 0);
    public final transient Object[] A00;
    public final transient int A01;

    public RegularImmutableList(Object[] array, int size) {
        this.A00 = array;
        this.A01 = size;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int A0G() {
        return this.A01;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int A0H() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] A0J() {
        return this.A00;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int dstOff) {
        Object[] objArr = this.A00;
        int i = this.A01;
        System.arraycopy(objArr, 0, dst, dstOff, i);
        return dstOff + i;
    }

    @Override // java.util.List
    public Object get(int index) {
        int i = this.A01;
        if (index < 0 || index >= i) {
            Preconditions.checkElementIndex(index, i);
        }
        Object obj = this.A00[index];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A01;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
