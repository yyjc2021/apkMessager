package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC1072852c;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C1TD;
import p000X.C4GG;
import p000X.PNj;
import p000X.QGW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RegularContiguousSet<C extends Comparable> extends ContiguousSet<C> {
    public static final long serialVersionUID = 0;
    public Range range;

    /* renamed from: com.google.common.collect.RegularContiguousSet$3 */
    public class C04143 extends ImmutableAsList<C> {
        public C04143() {
        }

        @Override // com.google.common.collect.ImmutableAsList
        /* renamed from: A00 */
        public RegularContiguousSet A0K() {
            return RegularContiguousSet.this;
        }

        @Override // java.util.List
        /* renamed from: A01 */
        public Integer get(int i) {
            Preconditions.checkElementIndex(i, size());
            Object objA03 = RegularContiguousSet.this.range.lowerBound.A03();
            objA03.getClass();
            long j = i;
            Number number = (Number) objA03;
            if (j >= 0) {
                return Integer.valueOf(C1TD.A00(number.longValue() + j));
            }
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0Y("distance", j, " cannot be negative but was: "));
        }

        @Override // com.google.common.collect.ImmutableAsList, com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class SerializedForm implements Serializable {
        public QGW domain;
        public Range range;

        private Object readResolve() {
            Range range = this.range;
            QGW qgw = this.domain;
            RegularContiguousSet regularContiguousSet = new RegularContiguousSet(NaturalOrdering.A02);
            regularContiguousSet.domain = qgw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            regularContiguousSet.range = range;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return regularContiguousSet;
        }
    }

    public static ContiguousSet A0E(Range range, RegularContiguousSet regularContiguousSet) {
        Range range2 = regularContiguousSet.range;
        if (range2.lowerBound.A00(range.upperBound) <= 0 && range.lowerBound.A00(range2.upperBound) <= 0) {
            return ContiguousSet.A0F(regularContiguousSet.domain, regularContiguousSet.range.A03(range));
        }
        QGW qgw = regularContiguousSet.domain;
        EmptyContiguousSet emptyContiguousSet = new EmptyContiguousSet(NaturalOrdering.A02);
        emptyContiguousSet.domain = qgw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return emptyContiguousSet;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList A0K() {
        return this.domain.supportsFastOffset ? new ImmutableAsList<C>() { // from class: com.google.common.collect.RegularContiguousSet.3
            public C04143() {
            }

            @Override // com.google.common.collect.ImmutableAsList
            /* renamed from: A00 */
            public RegularContiguousSet A0K() {
                return RegularContiguousSet.this;
            }

            @Override // java.util.List
            /* renamed from: A01 */
            public Integer get(int i) {
                Preconditions.checkElementIndex(i, size());
                Object objA03 = RegularContiguousSet.this.range.lowerBound.A03();
                objA03.getClass();
                long j = i;
                Number number = (Number) objA03;
                if (j >= 0) {
                    return Integer.valueOf(C1TD.A00(number.longValue() + j));
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0Y("distance", j, " cannot be negative but was: "));
            }

            @Override // com.google.common.collect.ImmutableAsList, com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        } : super.A0K();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0S(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        return A0Y((Comparable) fromElement, (Comparable) fromInclusive, toElement, toInclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0U(Object toElement, boolean inclusive) {
        return A0Z((Comparable) toElement, inclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public /* bridge */ /* synthetic */ ImmutableSortedSet A0W(Object fromElement, boolean inclusive) {
        return A0a((Comparable) fromElement, inclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0X */
    public C4GG descendingIterator() {
        return new PNj(this, AbstractC50866Og1.A0i(this), 1);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        if (object != null) {
            try {
                Comparable comparable = (Comparable) object;
                Range range = this.range;
                Preconditions.checkNotNull(comparable);
                if (range.lowerBound.A06(comparable)) {
                    if (!range.upperBound.A06(comparable)) {
                        return true;
                    }
                }
            } catch (ClassCastException unused) {
                return false;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection targets) {
        return AbstractC1072852c.A01(this, targets);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object != this) {
            if (object instanceof RegularContiguousSet) {
                RegularContiguousSet regularContiguousSet = (RegularContiguousSet) object;
                if (this.domain.equals(regularContiguousSet.domain)) {
                    Comparable comparableA03 = this.range.lowerBound.A03();
                    comparableA03.getClass();
                    Comparable comparableA032 = regularContiguousSet.range.lowerBound.A03();
                    comparableA032.getClass();
                    if (!comparableA03.equals(comparableA032) || !AbstractC50866Og1.A0i(this).equals(AbstractC50866Og1.A0i(regularContiguousSet))) {
                        return false;
                    }
                }
            }
            return super.equals(object);
        }
        return true;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object first() {
        Comparable comparableA03 = this.range.lowerBound.A03();
        comparableA03.getClass();
        return comparableA03;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        Comparable comparableA03 = this.range.lowerBound.A03();
        comparableA03.getClass();
        return new PNj(this, comparableA03, 0);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object last() {
        return AbstractC50866Og1.A0i(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        this.range.lowerBound.A03().getClass();
        long jA01 = AnonymousClass001.A01(AbstractC50866Og1.A0i(this)) - ((Number) r1).intValue();
        if (jA01 >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jA01) + 1;
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        Range range = this.range;
        QGW qgw = this.domain;
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.range = range;
        serializedForm.domain = qgw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
