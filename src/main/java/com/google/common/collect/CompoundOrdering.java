package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC40221pF;

/* loaded from: classes4.dex */
public final class CompoundOrdering extends AbstractC40221pF implements Serializable {
    public static final long serialVersionUID = 0;
    public final Comparator[] comparators;

    public CompoundOrdering(Comparator primary, Comparator secondary2) {
        this.comparators = new Comparator[]{primary, secondary2};
    }

    @Override // p000X.AbstractC40221pF, java.util.Comparator
    public int compare(Object left, Object right) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.comparators;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(left, right);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof CompoundOrdering) {
            return Arrays.equals(this.comparators, ((CompoundOrdering) object).comparators);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("Ordering.compound(", Arrays.toString(this.comparators), ")");
    }
}
