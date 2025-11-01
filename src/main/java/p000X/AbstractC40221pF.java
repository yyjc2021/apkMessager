package p000X;

import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.NullsFirstOrdering;
import com.google.common.collect.NullsLastOrdering;
import com.google.common.collect.ReverseOrdering;
import java.util.Comparator;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC40221pF implements Comparator {
    public static AbstractC40221pF A00(Comparator comparator) {
        return comparator instanceof AbstractC40221pF ? (AbstractC40221pF) comparator : new ComparatorOrdering(comparator);
    }

    public AbstractC40221pF A01() {
        NullsFirstOrdering nullsFirstOrdering = new NullsFirstOrdering();
        nullsFirstOrdering.ordering = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nullsFirstOrdering;
    }

    public AbstractC40221pF A02() {
        return new NullsLastOrdering(this);
    }

    public AbstractC40221pF A03() {
        return new ReverseOrdering(this);
    }

    @Override // java.util.Comparator
    public int compare(Object left, Object right) {
        AbstractC40221pF abstractC40221pF;
        if (this instanceof NullsLastOrdering) {
            NullsLastOrdering nullsLastOrdering = (NullsLastOrdering) this;
            if (left == right) {
                return 0;
            }
            if (left == null) {
                return 1;
            }
            if (right == null) {
                return -1;
            }
            abstractC40221pF = nullsLastOrdering.ordering;
        } else {
            if (this instanceof ComparatorOrdering) {
                return ((ComparatorOrdering) this).comparator.compare(left, right);
            }
            if (this instanceof ReverseOrdering) {
                return ((ReverseOrdering) this).forwardOrder.compare(right, left);
            }
            NullsFirstOrdering nullsFirstOrdering = (NullsFirstOrdering) this;
            if (left == right) {
                return 0;
            }
            if (left == null) {
                return -1;
            }
            if (right == null) {
                return 1;
            }
            abstractC40221pF = nullsFirstOrdering.ordering;
        }
        return abstractC40221pF.compare(left, right);
    }
}
