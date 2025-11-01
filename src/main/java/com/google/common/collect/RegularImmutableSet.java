package com.google.common.collect;

import java.util.Iterator;
import p000X.C1AH;
import p000X.C4GG;

/* loaded from: classes2.dex */
public final class RegularImmutableSet<E> extends ImmutableSet<E> {
    public static final RegularImmutableSet A05;
    public static final Object[] A06;
    public final transient Object[] A00;
    public final transient Object[] A01;
    public final transient int A02;
    public final transient int A03;
    public final transient int A04;

    static {
        Object[] objArr = new Object[0];
        A06 = objArr;
        A05 = new RegularImmutableSet(objArr, objArr, 0, 0, 0);
    }

    public RegularImmutableSet(Object[] elements, Object[] hashCode, int table, int mask, int size) {
        this.A00 = elements;
        this.A02 = table;
        this.A01 = hashCode;
        this.A03 = mask;
        this.A04 = size;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int A0G() {
        return this.A04;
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

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList A0K() {
        return ImmutableList.asImmutableList(this.A00, this.A04);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object target) {
        Object[] objArr = this.A01;
        if (target == null || objArr.length == 0) {
            return false;
        }
        int iA01 = C1AH.A01(target.hashCode());
        while (true) {
            int i = iA01 & this.A03;
            Object obj = objArr[i];
            if (obj == null) {
                return false;
            }
            if (obj.equals(target)) {
                return true;
            }
            iA01 = i + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        Object[] objArr = this.A00;
        int i = this.A04;
        System.arraycopy(objArr, 0, dst, offset, i);
        return offset + i;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.A02;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return asList().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A04;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return asList().iterator();
    }
}
