package p000X;

import com.google.common.collect.Range;
import com.google.common.collect.RegularContiguousSet;

/* loaded from: classes10.dex */
public final class PNj extends AbstractC678837p {

    /* renamed from: $t */
    public final int f3121$t;
    public final Object A00;
    public final Object A01;

    public PNj(RegularContiguousSet regularContiguousSet, Comparable comparable, int i) {
        Comparable comparableA0i;
        this.f3121$t = i;
        this.A01 = regularContiguousSet;
        super.A00 = comparable;
        if (i != 0) {
            comparableA0i = regularContiguousSet.range.lowerBound.A03();
            comparableA0i.getClass();
        } else {
            comparableA0i = AbstractC50866Og1.A0i(regularContiguousSet);
        }
        this.A00 = comparableA0i;
    }

    @Override // p000X.AbstractC678837p
    public /* bridge */ /* synthetic */ Object A00(Object previous) {
        int i;
        int i2 = this.f3121$t;
        Comparable comparable = (Comparable) previous;
        Object obj = this.A00;
        if (i2 != 0) {
            if (obj != null) {
                Range range = Range.A00;
                if (comparable.compareTo(obj) == 0) {
                    return null;
                }
            }
            int iA01 = AnonymousClass001.A01(comparable);
            if (iA01 == Integer.MIN_VALUE) {
                return null;
            }
            i = iA01 - 1;
        } else {
            if (obj != null) {
                Range range2 = Range.A00;
                if (comparable.compareTo(obj) == 0) {
                    return null;
                }
            }
            int iA012 = AnonymousClass001.A01(comparable);
            if (iA012 == Integer.MAX_VALUE) {
                return null;
            }
            i = iA012 + 1;
        }
        return Integer.valueOf(i);
    }
}
