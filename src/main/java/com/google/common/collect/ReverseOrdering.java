package com.google.common.collect;

import java.io.Serializable;
import p000X.AbstractC40221pF;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public final class ReverseOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public final AbstractC40221pF forwardOrder;

    public ReverseOrdering(AbstractC40221pF forwardOrder) {
        this.forwardOrder = forwardOrder;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A03() {
        return this.forwardOrder;
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof ReverseOrdering) {
            return this.forwardOrder.equals(((ReverseOrdering) object).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.forwardOrder);
        return AnonymousClass001.A0e(".reverse()", sbA0k);
    }
}
