package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Cut;
import java.lang.Comparable;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import p000X.AbstractC40221pF;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECH;
import p000X.QGW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    public QGW domain;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ContiguousSet A0F(QGW qgw, Range range) {
        EmptyContiguousSet emptyContiguousSet;
        Preconditions.checkNotNull(range);
        Preconditions.checkNotNull(qgw);
        try {
            Cut cut = range.lowerBound;
            Cut.BelowAll belowAll = Cut.BelowAll.A00;
            Range rangeA03 = cut != belowAll ? range : range.A03(new Range(new Cut.BelowValue(Integer.MIN_VALUE), Cut.AboveAll.A00));
            if (range.upperBound == Cut.AboveAll.A00) {
                rangeA03 = rangeA03.A03(new Range(belowAll, new Cut.AboveValue(Integer.MAX_VALUE)));
            }
            if (!rangeA03.lowerBound.equals(rangeA03.upperBound)) {
                Comparable comparableA03 = range.lowerBound.A03();
                comparableA03.getClass();
                Comparable comparableA02 = range.upperBound.A02();
                comparableA02.getClass();
                if (comparableA03.compareTo(comparableA02) <= 0) {
                    RegularContiguousSet regularContiguousSet = new RegularContiguousSet(NaturalOrdering.A02);
                    regularContiguousSet.domain = qgw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    regularContiguousSet.range = rangeA03;
                    emptyContiguousSet = regularContiguousSet;
                } else {
                    EmptyContiguousSet emptyContiguousSet2 = new EmptyContiguousSet(NaturalOrdering.A02);
                    emptyContiguousSet2.domain = qgw;
                    emptyContiguousSet = emptyContiguousSet2;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return emptyContiguousSet;
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet A0M() {
        if (this instanceof EmptyContiguousSet) {
            return ImmutableSortedSet.A0C(ReverseNaturalOrdering.A00);
        }
        DescendingImmutableSortedSet descendingImmutableSortedSet = new DescendingImmutableSortedSet(AbstractC40221pF.A00(comparator()).A03());
        descendingImmutableSortedSet.forward = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return descendingImmutableSortedSet;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0O */
    public /* bridge */ /* synthetic */ ImmutableSortedSet headSet(Object toElement) {
        Comparable comparable = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        return A0Z(comparable, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0P */
    public /* bridge */ /* synthetic */ ImmutableSortedSet tailSet(Object fromElement) {
        Comparable comparable = (Comparable) fromElement;
        Preconditions.checkNotNull(comparable);
        return A0a(comparable, true);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0Q */
    public /* bridge */ /* synthetic */ ImmutableSortedSet subSet(Object fromElement, Object toElement) {
        Comparable comparable = (Comparable) fromElement;
        Comparable comparable2 = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        Preconditions.checkArgument(ECH.A1Z(comparator().compare(comparable, comparable2)));
        return A0Y(comparable, comparable2, true, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0R */
    public /* bridge */ /* synthetic */ ImmutableSortedSet subSet(Object fromElement, Object fromInclusive, boolean toElement, boolean toInclusive) {
        Comparable comparable = (Comparable) fromElement;
        Comparable comparable2 = (Comparable) fromInclusive;
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        Preconditions.checkArgument(ECH.A1Z(comparator().compare(comparable, comparable2)));
        return A0Y(comparable, comparable2, toElement, toInclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0T */
    public /* bridge */ /* synthetic */ ImmutableSortedSet headSet(Object toElement, boolean inclusive) {
        Comparable comparable = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        return A0Z(comparable, inclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: A0V */
    public /* bridge */ /* synthetic */ ImmutableSortedSet tailSet(Object fromElement, boolean inclusive) {
        Comparable comparable = (Comparable) fromElement;
        Preconditions.checkNotNull(comparable);
        return A0a(comparable, inclusive);
    }

    public ContiguousSet A0Y(Comparable fromElement, Comparable fromInclusive, boolean toElement, boolean toInclusive) {
        BoundType boundType;
        if (!(this instanceof RegularContiguousSet)) {
            return this;
        }
        RegularContiguousSet regularContiguousSet = (RegularContiguousSet) this;
        if (fromElement.compareTo(fromInclusive) == 0) {
            if (!toElement) {
                if (!toInclusive) {
                    QGW qgw = regularContiguousSet.domain;
                    EmptyContiguousSet emptyContiguousSet = new EmptyContiguousSet(NaturalOrdering.A02);
                    emptyContiguousSet.domain = qgw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return emptyContiguousSet;
                }
            }
        } else {
            boundType = toElement ? BoundType.CLOSED : BoundType.OPEN;
        }
        return RegularContiguousSet.A0E(Range.A00(boundType, toInclusive ? BoundType.CLOSED : BoundType.OPEN, fromElement, fromInclusive), regularContiguousSet);
    }

    public ContiguousSet A0Z(Comparable toElement, boolean inclusive) {
        if (this instanceof RegularContiguousSet) {
            return RegularContiguousSet.A0E(Range.A02(inclusive ? BoundType.CLOSED : BoundType.OPEN, toElement), (RegularContiguousSet) this);
        }
        return this;
    }

    public ContiguousSet A0a(Comparable fromElement, boolean inclusive) {
        if (this instanceof RegularContiguousSet) {
            return RegularContiguousSet.A0E(Range.A01(inclusive ? BoundType.CLOSED : BoundType.OPEN, fromElement), (RegularContiguousSet) this);
        }
        return this;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet headSet(Object toElement) {
        Comparable comparable = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        return A0Z(comparable, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet subSet(Object fromElement, Object toElement) {
        Comparable comparable = (Comparable) fromElement;
        Comparable comparable2 = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        Preconditions.checkArgument(ECH.A1Z(comparator().compare(comparable, comparable2)));
        return A0Y(comparable, comparable2, true, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet tailSet(Object fromElement) {
        Comparable comparable = (Comparable) fromElement;
        Preconditions.checkNotNull(comparable);
        return A0a(comparable, true);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        Integer numValueOf;
        Integer numValueOf2;
        if (!(this instanceof RegularContiguousSet)) {
            throw AnonymousClass001.A14();
        }
        RegularContiguousSet regularContiguousSet = (RegularContiguousSet) this;
        Cut belowValue = regularContiguousSet.range.lowerBound;
        if (!(belowValue instanceof Cut.BelowValue)) {
            if (belowValue instanceof Cut.BelowAll) {
                throw AbstractC50863Ofy.A0g();
            }
            if (!(belowValue instanceof Cut.AboveValue)) {
                throw AnonymousClass001.A0J("this statement should be unreachable");
            }
            int iA01 = AnonymousClass001.A01(belowValue.endpoint);
            belowValue = (iA01 == Integer.MAX_VALUE || (numValueOf2 = Integer.valueOf(iA01 + 1)) == null) ? Cut.BelowAll.A00 : new Cut.BelowValue(numValueOf2);
        }
        Cut aboveValue = regularContiguousSet.range.upperBound;
        if (aboveValue instanceof Cut.BelowValue) {
            int iA012 = AnonymousClass001.A01(aboveValue.endpoint);
            aboveValue = (iA012 == Integer.MIN_VALUE || (numValueOf = Integer.valueOf(iA012 + (-1))) == null) ? Cut.AboveAll.A00 : new Cut.AboveValue(numValueOf);
        } else {
            if (aboveValue instanceof Cut.BelowAll) {
                throw AnonymousClass001.A0J("this statement should be unreachable");
            }
            if (!(aboveValue instanceof Cut.AboveValue)) {
                throw AbstractC50863Ofy.A0g();
            }
        }
        return new Range(belowValue, aboveValue).toString();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        throw C0RU.createAndThrow();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet headSet(Object toElement, boolean inclusive) {
        Comparable comparable = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        return A0Z(comparable, inclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive) {
        Comparable comparable = (Comparable) fromElement;
        Comparable comparable2 = (Comparable) toElement;
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        Preconditions.checkArgument(ECH.A1Z(comparator().compare(comparable, comparable2)));
        return A0Y(comparable, comparable2, fromInclusive, toInclusive);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet tailSet(Object fromElement, boolean inclusive) {
        Comparable comparable = (Comparable) fromElement;
        Preconditions.checkNotNull(comparable);
        return A0a(comparable, inclusive);
    }
}
