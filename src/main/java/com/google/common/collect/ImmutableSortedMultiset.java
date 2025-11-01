package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import p000X.AbstractC40221pF;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C63j;
import p000X.ECH;
import p000X.InterfaceC56189Rxn;
import p000X.QRh;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableMultiset<E> implements InterfaceC56189Rxn<E> {
    public static final long serialVersionUID = 912559;
    public transient ImmutableSortedMultiset A00;

    public final class SerializedForm implements Serializable {
        public Comparator comparator;
        public int[] counts;
        public Object[] elements;

        public Object readResolve() {
            int length = this.elements.length;
            C63j c63j = new C63j(this.comparator);
            for (int i = 0; i < length; i++) {
                c63j.A06(this.elements[i], this.counts[i]);
            }
            return c63j.build();
        }
    }

    private ImmutableSortedMultiset A0N() {
        ImmutableSortedMultiset regularImmutableSortedMultiset;
        if (this instanceof DescendingImmutableSortedMultiset) {
            return ((DescendingImmutableSortedMultiset) this).A00;
        }
        ImmutableSortedMultiset immutableSortedMultiset = this.A00;
        if (immutableSortedMultiset != null) {
            return immutableSortedMultiset;
        }
        if (isEmpty()) {
            AbstractC40221pF abstractC40221pFA03 = AbstractC40221pF.A00(A0Q().comparator()).A03();
            regularImmutableSortedMultiset = NaturalOrdering.A02.equals(abstractC40221pFA03) ? RegularImmutableSortedMultiset.A04 : new RegularImmutableSortedMultiset(abstractC40221pFA03);
        } else {
            DescendingImmutableSortedMultiset descendingImmutableSortedMultiset = new DescendingImmutableSortedMultiset();
            descendingImmutableSortedMultiset.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            regularImmutableSortedMultiset = descendingImmutableSortedMultiset;
        }
        this.A00 = regularImmutableSortedMultiset;
        return regularImmutableSortedMultiset;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableSortedMultiset A0O(BoundType upperBound, Object boundType) {
        if (!(this instanceof RegularImmutableSortedMultiset)) {
            return ((DescendingImmutableSortedMultiset) this).A00.A0P(upperBound, boundType).A0N();
        }
        RegularImmutableSortedMultiset regularImmutableSortedMultiset = (RegularImmutableSortedMultiset) this;
        RegularImmutableSortedSet regularImmutableSortedSet = regularImmutableSortedMultiset.A02;
        Preconditions.checkNotNull(upperBound);
        return RegularImmutableSortedMultiset.A00(regularImmutableSortedMultiset, 0, regularImmutableSortedSet.A0Y(boundType, C18O.A1W(upperBound, BoundType.CLOSED)));
    }

    public ImmutableSortedMultiset A0P(BoundType lowerBound, Object boundType) {
        if (!(this instanceof RegularImmutableSortedMultiset)) {
            return ((DescendingImmutableSortedMultiset) this).A00.A0O(lowerBound, boundType).A0N();
        }
        RegularImmutableSortedMultiset regularImmutableSortedMultiset = (RegularImmutableSortedMultiset) this;
        RegularImmutableSortedSet regularImmutableSortedSet = regularImmutableSortedMultiset.A02;
        Preconditions.checkNotNull(lowerBound);
        return RegularImmutableSortedMultiset.A00(regularImmutableSortedMultiset, regularImmutableSortedSet.A0Z(boundType, C18O.A1W(lowerBound, BoundType.CLOSED)), regularImmutableSortedMultiset.A00);
    }

    public ImmutableSortedSet A0Q() {
        return this instanceof RegularImmutableSortedMultiset ? ((RegularImmutableSortedMultiset) this).A02 : ((DescendingImmutableSortedMultiset) this).A00.A0Q().descendingSet();
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn ANr() {
        return this instanceof DescendingImmutableSortedMultiset ? ((DescendingImmutableSortedMultiset) this).A00 : A0N();
    }

    @Override // p000X.InterfaceC56189Rxn
    @Deprecated
    public final QRh Chb() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56189Rxn
    @Deprecated
    public final QRh Chc() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56189Rxn
    public /* bridge */ /* synthetic */ InterfaceC56189Rxn DDi(BoundType lowerBound, BoundType lowerBoundType, Object upperBound, Object upperBoundType) {
        Preconditions.checkArgument(ECH.A1Z(A0Q().comparator().compare(upperBound, upperBoundType)), "Expected lowerBound <= upperBound but %s > %s", upperBound, upperBoundType);
        return A0P(lowerBound, upperBound).A0O(lowerBoundType, upperBoundType);
    }

    @Override // p000X.InterfaceC56189Rxn, p000X.InterfaceC165577oE
    public final Comparator comparator() {
        return A0Q().comparator();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.comparator = A0Q().comparator();
        int size = entrySet().size();
        serializedForm.elements = new Object[size];
        serializedForm.counts = new int[size];
        int i = 0;
        for (QRh qRh : entrySet()) {
            serializedForm.elements[i] = qRh.A01();
            serializedForm.counts[i] = qRh.A00();
            i++;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
