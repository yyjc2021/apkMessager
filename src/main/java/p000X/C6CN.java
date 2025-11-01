package p000X;

import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.6CN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CN {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public static final AbstractC40221pF A04 = new ComparatorOrdering(new C131066Ep());
    public static final AbstractC40221pF A03 = new ComparatorOrdering(new C131076Eq());

    public C6CN(List list) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        C24750yX.A0C(immutableListCopyOf);
        this.A00 = immutableListCopyOf;
        ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(A04, list);
        C24750yX.A0C(immutableListSortedCopyOf);
        this.A02 = immutableListSortedCopyOf;
        ImmutableList immutableListSortedCopyOf2 = ImmutableList.sortedCopyOf(A03, list);
        C24750yX.A0C(immutableListSortedCopyOf2);
        this.A01 = immutableListSortedCopyOf2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C6CN)) {
                return false;
            }
            C6CN c6cn = (C6CN) obj;
            if (!C24750yX.areEqual(this.A02, c6cn.A02) || !C24750yX.areEqual(this.A01, c6cn.A01)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A02));
    }

    public C6CN() {
        this(ImmutableList.m410of());
    }
}
