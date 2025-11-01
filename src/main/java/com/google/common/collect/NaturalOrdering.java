package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import p000X.AbstractC40221pF;

/* loaded from: classes4.dex */
public final class NaturalOrdering extends AbstractC40221pF implements Serializable {
    public static final NaturalOrdering A02 = new NaturalOrdering();
    public static final long serialVersionUID = 0;
    public transient AbstractC40221pF A00;
    public transient AbstractC40221pF A01;

    private Object readResolve() {
        return A02;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A01() {
        AbstractC40221pF abstractC40221pF = this.A00;
        if (abstractC40221pF != null) {
            return abstractC40221pF;
        }
        AbstractC40221pF abstractC40221pFA01 = super.A01();
        this.A00 = abstractC40221pFA01;
        return abstractC40221pFA01;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A02() {
        AbstractC40221pF abstractC40221pF = this.A01;
        if (abstractC40221pF != null) {
            return abstractC40221pF;
        }
        NullsLastOrdering nullsLastOrdering = new NullsLastOrdering(this);
        this.A01 = nullsLastOrdering;
        return nullsLastOrdering;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A03() {
        return ReverseNaturalOrdering.A00;
    }

    @Override // p000X.AbstractC40221pF, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object left, Object right) {
        Comparable comparable = (Comparable) left;
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(right);
        return comparable.compareTo(right);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
