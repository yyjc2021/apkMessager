package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import p000X.AbstractC40221pF;
import p000X.AbstractC44809L6o;

/* loaded from: classes10.dex */
public final class ReverseNaturalOrdering extends AbstractC40221pF implements Serializable {
    public static final ReverseNaturalOrdering A00 = new ReverseNaturalOrdering();
    public static final long serialVersionUID = 0;

    private Object readResolve() {
        return A00;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A03() {
        return NaturalOrdering.A02;
    }

    @Override // p000X.AbstractC40221pF, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object left, Object right) {
        Comparable comparable = (Comparable) right;
        Preconditions.checkNotNull(left);
        if (left == comparable) {
            return 0;
        }
        return comparable.compareTo(left);
    }

    public String toString() {
        return AbstractC44809L6o.A00(254);
    }
}
