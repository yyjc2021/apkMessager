package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.Cut;
import java.io.Serializable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC119365jy;
import p000X.AbstractC40221pF;
import p000X.AnonymousClass001;

/* loaded from: classes3.dex */
public final class Range extends RangeGwtSerializationDependencies implements Predicate, Serializable {
    public static final Range A00 = new Range(Cut.BelowAll.A00, Cut.AboveAll.A00);
    public static final long serialVersionUID = 0;
    public final Cut lowerBound;
    public final Cut upperBound;

    /* loaded from: classes10.dex */
    public class RangeLexOrdering extends AbstractC40221pF implements Serializable {
        public static final AbstractC40221pF A00 = new RangeLexOrdering();
        public static final long serialVersionUID = 0;

        @Override // p000X.AbstractC40221pF, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object left, Object right) {
            Range range = (Range) left;
            Range range2 = (Range) right;
            return AbstractC119365jy.A00.A02(range.lowerBound, range2.lowerBound).A02(range.upperBound, range2.upperBound).A00();
        }
    }

    public Range(Cut lowerBound, Cut upperBound) {
        Preconditions.checkNotNull(lowerBound);
        this.lowerBound = lowerBound;
        Preconditions.checkNotNull(upperBound);
        this.upperBound = upperBound;
        if (lowerBound.A00(upperBound) > 0 || lowerBound == Cut.AboveAll.A00 || upperBound == Cut.BelowAll.A00) {
            StringBuilder sbA0l = AnonymousClass001.A0l(16);
            lowerBound.A04(sbA0l);
            sbA0l.append("..");
            upperBound.A05(sbA0l);
            throw AbstractC10760Rg.A04("Invalid range: ", sbA0l.toString());
        }
    }

    public static Range A00(BoundType lower, BoundType lowerType, Comparable upper, Comparable upperType) {
        Preconditions.checkNotNull(lower);
        Preconditions.checkNotNull(lowerType);
        BoundType boundType = BoundType.OPEN;
        return new Range(lower == boundType ? new Cut.AboveValue(upper) : new Cut.BelowValue(upper), lowerType == boundType ? new Cut.BelowValue(upperType) : new Cut.AboveValue(upperType));
    }

    public static Range A01(BoundType endpoint, Comparable boundType) {
        Cut aboveValue;
        int iOrdinal = endpoint.ordinal();
        if (iOrdinal == 0) {
            aboveValue = new Cut.AboveValue(boundType);
        } else {
            if (iOrdinal != 1) {
                throw new AssertionError();
            }
            aboveValue = new Cut.BelowValue(boundType);
        }
        return new Range(aboveValue, Cut.AboveAll.A00);
    }

    public static Range A02(BoundType endpoint, Comparable boundType) {
        Cut.BelowAll belowAll;
        Cut belowValue;
        int iOrdinal = endpoint.ordinal();
        if (iOrdinal == 0) {
            belowAll = Cut.BelowAll.A00;
            belowValue = new Cut.BelowValue(boundType);
        } else {
            if (iOrdinal != 1) {
                throw new AssertionError();
            }
            belowAll = Cut.BelowAll.A00;
            belowValue = new Cut.AboveValue(boundType);
        }
        return new Range(belowAll, belowValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Range A03(Range connectedRange) {
        Cut cut;
        Cut cut2;
        int iA00 = this.lowerBound.A00(connectedRange.lowerBound);
        int iA002 = this.upperBound.A00(connectedRange.upperBound);
        if (iA00 < 0) {
            if (iA002 < 0) {
                cut = connectedRange.lowerBound;
                cut2 = this.upperBound;
                Preconditions.checkArgument(cut.A00(cut2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, connectedRange);
                return new Range(cut, cut2);
            }
            return connectedRange;
        }
        if (iA002 <= 0) {
            return this;
        }
        if (iA00 > 0) {
            cut = this.lowerBound;
            cut2 = connectedRange.upperBound;
            Preconditions.checkArgument(cut.A00(cut2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, connectedRange);
            return new Range(cut, cut2);
        }
        return connectedRange;
    }

    @Override // com.google.common.base.Predicate
    @Deprecated
    public /* bridge */ /* synthetic */ boolean apply(Object input) {
        Comparable comparable = (Comparable) input;
        Preconditions.checkNotNull(comparable);
        return this.lowerBound.A06(comparable) && !this.upperBound.A06(comparable);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object object) {
        if (!(object instanceof Range)) {
            return false;
        }
        Range range = (Range) object;
        return this.lowerBound.equals(range.lowerBound) && this.upperBound.equals(range.upperBound);
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    public Object readResolve() {
        Range range = A00;
        return equals(range) ? range : this;
    }

    public String toString() {
        Cut cut = this.lowerBound;
        Cut cut2 = this.upperBound;
        StringBuilder sbA0l = AnonymousClass001.A0l(16);
        cut.A04(sbA0l);
        sbA0l.append("..");
        cut2.A05(sbA0l);
        return sbA0l.toString();
    }
}
