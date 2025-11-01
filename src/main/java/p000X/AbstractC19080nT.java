package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0nT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19080nT<E> extends AbstractC18270lw<E> implements List<E>, C0SI {
    public abstract Object get(int i);

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 1);
        if (size() != collection.size()) {
            return false;
        }
        Iterator<E> it = collection.iterator();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            if (!C24750yX.areEqual(it2.next(), it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C07680Bv(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return new C0n5(this, i);
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        C19160nb c19160nb = new C19160nb();
        c19160nb.A02 = this;
        c19160nb.A01 = i;
        AbstractC18550mR.A03(i, i2, size());
        c19160nb.A00 = i2 - i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c19160nb;
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        Iterator it = iterator();
        int iA03 = 1;
        while (it.hasNext()) {
            iA03 = (iA03 * 31) + AnonymousClass001.A03(it.next());
        }
        return iA03;
    }

    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            if (C24750yX.areEqual(it.next(), obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C24750yX.areEqual(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public Object remove(int i) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new C0n5(this, 0);
    }
}
