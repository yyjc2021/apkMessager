package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import p000X.AbstractC40221pF;
import p000X.C0RU;

/* loaded from: classes2.dex */
public final class ComparatorOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public final Comparator comparator;

    public ComparatorOrdering(Comparator comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        } else {
            Preconditions.checkNotNull(comparator);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof ComparatorOrdering) {
            return this.comparator.equals(((ComparatorOrdering) object).comparator);
        }
        return false;
    }

    public int hashCode() {
        return this.comparator.hashCode();
    }

    public String toString() {
        return this.comparator.toString();
    }
}
