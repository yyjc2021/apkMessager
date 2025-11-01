package com.google.common.collect;

import java.io.Serializable;
import p000X.AbstractC40221pF;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public final class NullsLastOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public final AbstractC40221pF ordering;

    public NullsLastOrdering(AbstractC40221pF ordering) {
        this.ordering = ordering;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A01() {
        return this.ordering.A01();
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A02() {
        return this;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A03() {
        return this.ordering.A03().A01();
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof NullsLastOrdering) {
            return this.ordering.equals(((NullsLastOrdering) object).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ (-921210296);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.ordering);
        return AnonymousClass001.A0e(".nullsLast()", sbA0k);
    }
}
