package com.google.common.collect;

import java.io.Serializable;
import p000X.AbstractC40221pF;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public final class NullsFirstOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public AbstractC40221pF ordering;

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A01() {
        return this;
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A02() {
        return this.ordering.A02();
    }

    @Override // p000X.AbstractC40221pF
    public AbstractC40221pF A03() {
        return this.ordering.A03().A02();
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof NullsFirstOrdering) {
            return this.ordering.equals(((NullsFirstOrdering) object).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ 957692532;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.ordering);
        return AnonymousClass001.A0e(".nullsFirst()", sbA0k);
    }
}
