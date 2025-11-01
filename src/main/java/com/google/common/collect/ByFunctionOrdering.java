package com.google.common.collect;

import com.google.common.base.Function;
import java.io.Serializable;
import p000X.AbstractC40221pF;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;

/* loaded from: classes4.dex */
public final class ByFunctionOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public final Function function;
    public final AbstractC40221pF ordering;

    public ByFunctionOrdering(Function function, AbstractC40221pF ordering) {
        this.function = function;
        this.ordering = ordering;
    }

    @Override // p000X.AbstractC40221pF, java.util.Comparator
    public int compare(Object left, Object right) {
        return this.ordering.compare(this.function.apply(left), this.function.apply(right));
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object != this) {
            if (object instanceof ByFunctionOrdering) {
                ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) object;
                if (!this.function.equals(byFunctionOrdering.function) || !this.ordering.equals(byFunctionOrdering.ordering)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.function, this.ordering);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.ordering);
        sbA0k.append(".onResultOf(");
        sbA0k.append(this.function);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
