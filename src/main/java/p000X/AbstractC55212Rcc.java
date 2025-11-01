package p000X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: X.Rcc */
/* loaded from: classes10.dex */
public abstract class AbstractC55212Rcc extends AbstractCollection {
    public Collection A00;
    public final AbstractC55212Rcc A01;
    public final Object A02;
    public final Collection A03;
    public final /* synthetic */ AbstractC51893PMa A04;

    public AbstractC55212Rcc(AbstractC55212Rcc abstractC55212Rcc, AbstractC51893PMa abstractC51893PMa, Object obj, Collection collection) {
        this.A04 = abstractC51893PMa;
        this.A02 = obj;
        this.A00 = collection;
        this.A01 = abstractC55212Rcc;
        this.A03 = abstractC55212Rcc == null ? null : abstractC55212Rcc.A00;
    }

    public final void A00() {
        AbstractC55212Rcc abstractC55212Rcc = this.A01;
        if (abstractC55212Rcc != null) {
            abstractC55212Rcc.A00();
        } else {
            this.A04.A01.put(this.A02, this.A00);
        }
    }

    public final void A01() {
        Collection collection;
        AbstractC55212Rcc abstractC55212Rcc = this.A01;
        if (abstractC55212Rcc != null) {
            abstractC55212Rcc.A01();
            if (abstractC55212Rcc.A00 != this.A03) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.A00.isEmpty() || (collection = (Collection) this.A04.A01.get(this.A02)) == null) {
                return;
            }
            this.A00 = collection;
        }
    }

    public final void A02() {
        AbstractC55212Rcc abstractC55212Rcc = this.A01;
        if (abstractC55212Rcc != null) {
            abstractC55212Rcc.A02();
        } else if (this.A00.isEmpty()) {
            this.A04.A01.remove(this.A02);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        A01();
        boolean zIsEmpty = this.A00.isEmpty();
        boolean zAdd = this.A00.add(obj);
        if (zAdd) {
            this.A04.A00++;
            if (zIsEmpty) {
                A00();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.A00.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.A00.size();
        this.A04.A00 += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        A00();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size != 0) {
            this.A00.clear();
            this.A04.A00 -= size;
            A02();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        A01();
        return this.A00.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        A01();
        return this.A00.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        A01();
        return this.A00.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        A01();
        return this.A00.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        A01();
        return new RXP(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        A01();
        boolean zRemove = this.A00.remove(obj);
        if (zRemove) {
            AbstractC51893PMa abstractC51893PMa = this.A04;
            abstractC51893PMa.A00--;
            A02();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.A00.removeAll(collection);
        if (!zRemoveAll) {
            return zRemoveAll;
        }
        int size2 = this.A00.size();
        this.A04.A00 += size2 - size;
        A02();
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        if (collection == null) {
            throw null;
        }
        int size = size();
        boolean zRetainAll = this.A00.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.A00.size();
            this.A04.A00 += size2 - size;
            A02();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        A01();
        return this.A00.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        A01();
        return this.A00.toString();
    }
}
