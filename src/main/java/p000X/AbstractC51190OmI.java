package p000X;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.OmI */
/* loaded from: classes10.dex */
public abstract class AbstractC51190OmI<E> extends AbstractList<E> implements InterfaceC56206RyA<E> {
    public boolean A00;

    public AbstractC51190OmI(boolean isMutable) {
        this.A00 = isMutable;
    }

    public void A01() {
        if (!this.A00) {
            throw AnonymousClass001.A0p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object e) {
        A01();
        return super.add(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection c) {
        A01();
        return super.addAll(c);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A01();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (o != this) {
            if (!(o instanceof List)) {
                return false;
            }
            if (!(o instanceof RandomAccess)) {
                return super.equals(o);
            }
            List list = (List) o;
            int size = size();
            if (size != list.size()) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (!get(i).equals(list.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iA07 = 1;
        for (int i = 0; i < size; i++) {
            iA07 = C18N.A07(get(i), iA07 * 31);
        }
        return iA07;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object o) {
        A01();
        int iIndexOf = indexOf(o);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection c) {
        A01();
        return super.removeAll(c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection c) {
        A01();
        return super.retainAll(c);
    }

    public AbstractC51190OmI() {
        this(true);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection c) {
        A01();
        return super.addAll(index, c);
    }
}
