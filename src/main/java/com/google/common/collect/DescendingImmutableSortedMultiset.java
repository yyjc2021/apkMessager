package com.google.common.collect;

import java.util.NavigableSet;
import java.util.Set;
import p000X.InterfaceC56189Rxn;
import p000X.QRh;

/* loaded from: classes10.dex */
public final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    public transient ImmutableSortedMultiset A00;

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return this.A00.A0I();
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        return this.A00.AIk(element);
    }

    @Override // p000X.InterfaceC56189Rxn
    /* renamed from: AQH */
    public /* bridge */ /* synthetic */ NavigableSet AQI() {
        return A0Q();
    }

    @Override // p000X.InterfaceC83833ut
    public /* bridge */ /* synthetic */ Set AQI() {
        return A0Q();
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh AUr() {
        return this.A00.Bd2();
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn BS7(BoundType upperBound, Object boundType) {
        return A0O(upperBound, boundType);
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Bd2() {
        return this.A00.AUr();
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn DEZ(BoundType lowerBound, Object boundType) {
        return A0P(lowerBound, boundType);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        return this.A00.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
