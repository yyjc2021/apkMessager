package com.google.common.collect;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import p000X.C1AF;

/* loaded from: classes4.dex */
public class CompactLinkedHashSet<E> extends CompactHashSet<E> {
    public transient int[] A00;
    public transient int[] A01;
    public transient int A02;
    public transient int A03;

    private void A00(int pred, int succ) {
        if (pred == -2) {
            this.A02 = succ;
        } else {
            int[] iArr = this.A01;
            iArr.getClass();
            iArr[pred] = succ + 1;
        }
        if (succ == -2) {
            this.A03 = pred;
            return;
        }
        int[] iArr2 = this.A00;
        iArr2.getClass();
        iArr2[succ] = pred + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int A01() {
        int iA01 = super.A01();
        this.A00 = new int[iA01];
        this.A01 = new int[iA01];
        return iA01;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int A02() {
        return this.A02;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int A03(int entry) {
        this.A01.getClass();
        return r0[entry] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int A04(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.CompactHashSet
    public Set A05() {
        Set setA05 = super.A05();
        this.A00 = null;
        this.A01 = null;
        return setA05;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void A06(int expectedSize) {
        super.A06(expectedSize);
        this.A02 = -2;
        this.A03 = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void A07(int newCapacity) {
        super.A07(newCapacity);
        int[] iArr = this.A00;
        iArr.getClass();
        this.A00 = Arrays.copyOf(iArr, newCapacity);
        int[] iArr2 = this.A01;
        iArr2.getClass();
        this.A01 = Arrays.copyOf(iArr2, newCapacity);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void A08(int dstIndex, int mask) {
        int size = size() - 1;
        super.A08(dstIndex, mask);
        this.A00.getClass();
        A00(r0[dstIndex] - 1, A03(dstIndex));
        if (dstIndex < size) {
            this.A00.getClass();
            A00(r0[size] - 1, dstIndex);
            A00(dstIndex, A03(size));
        }
        int[] iArr = this.A00;
        iArr.getClass();
        iArr[size] = 0;
        int[] iArr2 = this.A01;
        iArr2.getClass();
        iArr2[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void A09(Object entryIndex, int object, int hash, int mask) {
        super.A09(entryIndex, object, hash, mask);
        A00(this.A03, object);
        A00(object, -2);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (super.A01 != null) {
            this.A02 = -2;
            this.A03 = -2;
            int[] iArr = this.A00;
            if (iArr != null && this.A01 != null) {
                Arrays.fill(iArr, 0, size(), 0);
                Arrays.fill(this.A01, 0, size(), 0);
            }
            super.clear();
        }
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] a) {
        return C1AF.A01(this, a);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        Iterator<E> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }
}
