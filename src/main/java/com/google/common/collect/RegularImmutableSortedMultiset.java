package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import p000X.C1TD;
import p000X.InterfaceC56189Rxn;
import p000X.QRh;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    public transient RegularImmutableSortedSet A02;
    public static final long[] A05 = {0};
    public static final ImmutableSortedMultiset A04 = new RegularImmutableSortedMultiset(NaturalOrdering.A02);
    public transient long[] A03 = A05;
    public transient int A01 = 0;
    public transient int A00 = 0;

    public RegularImmutableSortedMultiset(Comparator comparator) {
        this.A02 = ImmutableSortedSet.A0C(comparator);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ImmutableSortedMultiset A00(RegularImmutableSortedMultiset regularImmutableSortedMultiset, int i, int i2) {
        int i3 = regularImmutableSortedMultiset.A00;
        Preconditions.checkPositionIndexes(i, i2, i3);
        if (i == i2) {
            Comparator comparator = regularImmutableSortedMultiset.A0Q().comparator();
            return NaturalOrdering.A02.equals(comparator) ? A04 : new RegularImmutableSortedMultiset(comparator);
        }
        if (i == 0 && i2 == i3) {
            return regularImmutableSortedMultiset;
        }
        RegularImmutableSortedSet regularImmutableSortedSetA0a = regularImmutableSortedMultiset.A02.A0a(i, i2);
        long[] jArr = regularImmutableSortedMultiset.A03;
        int i4 = regularImmutableSortedMultiset.A01 + i;
        RegularImmutableSortedMultiset regularImmutableSortedMultiset2 = new RegularImmutableSortedMultiset();
        regularImmutableSortedMultiset2.A02 = regularImmutableSortedSetA0a;
        regularImmutableSortedMultiset2.A03 = jArr;
        regularImmutableSortedMultiset2.A01 = i4;
        regularImmutableSortedMultiset2.A00 = i2 - i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return regularImmutableSortedMultiset2;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return this.A01 > 0 || this.A00 < this.A03.length - 1;
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        if (element == null) {
            return 0;
        }
        try {
            int iBinarySearch = Collections.binarySearch(regularImmutableSortedSet.A00, element, regularImmutableSortedSet.A01);
            if (iBinarySearch < 0) {
                return 0;
            }
            long[] jArr = this.A03;
            int i = this.A01 + iBinarySearch;
            return (int) (jArr[i + 1] - jArr[i]);
        } catch (ClassCastException unused) {
            return 0;
        }
    }

    @Override // p000X.InterfaceC56189Rxn
    /* renamed from: AQH */
    public /* bridge */ /* synthetic */ NavigableSet AQI() {
        return this.A02;
    }

    @Override // p000X.InterfaceC83833ut
    public /* bridge */ /* synthetic */ Set AQI() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh AUr() {
        if (isEmpty()) {
            return null;
        }
        return A0M(0);
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn BS7(BoundType upperBound, Object boundType) {
        return A0O(upperBound, boundType);
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Bd2() {
        if (isEmpty()) {
            return null;
        }
        return A0M(this.A00 - 1);
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn DEZ(BoundType lowerBound, Object boundType) {
        return A0P(lowerBound, boundType);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        long[] jArr = this.A03;
        int i = this.A01;
        return C1TD.A01(jArr[this.A00 + i] - jArr[i]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
