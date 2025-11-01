package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22190sv<T> extends AbstractC19080nT<T> {
    public List A00;

    @Override // p000X.AbstractC19080nT, p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        return this.A00.get(C0X7.A09(this, i));
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator(int i) {
        return new C22100sm(this, i);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }
}
