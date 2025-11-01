package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: X.Og9 */
/* loaded from: classes10.dex */
public abstract class AbstractC50872Og9<V> extends AbstractCollection<V> {
    public Collection A00;
    public final AbstractC50872Og9 A01;
    public final Object A02;
    public final Collection A03;
    public final /* synthetic */ AbstractMapBasedMultimap A04;

    public AbstractC50872Og9(final AbstractC50872Og9 this$0, AbstractMapBasedMultimap key, Object delegate, Collection ancestor) {
        this.A04 = key;
        this.A02 = delegate;
        this.A00 = ancestor;
        this.A01 = this$0;
        this.A03 = this$0 == null ? null : this$0.A00;
    }

    public void A00() {
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 != null) {
            abstractC50872Og9.A00();
        } else {
            this.A04.A01.put(this.A02, this.A00);
        }
    }

    public void A01() {
        Collection collection;
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 != null) {
            abstractC50872Og9.A01();
            if (abstractC50872Og9.A00 != this.A03) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.A00.isEmpty() || (collection = (Collection) this.A04.A01.get(this.A02)) == null) {
                return;
            }
            this.A00 = collection;
        }
    }

    public void A02() {
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 != null) {
            abstractC50872Og9.A02();
        } else if (this.A00.isEmpty()) {
            this.A04.A01.remove(this.A02);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object value) {
        A01();
        boolean zIsEmpty = this.A00.isEmpty();
        boolean zAdd = this.A00.add(value);
        if (zAdd) {
            this.A04.A00++;
            if (zIsEmpty) {
                A00();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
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
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int size = size();
        if (size != 0) {
            this.A00.clear();
            this.A04.A00 -= size;
            A02();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object o) {
        A01();
        return this.A00.contains(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection c) {
        A01();
        return this.A00.containsAll(c);
    }

    @Override // java.util.Collection
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        A01();
        return this.A00.equals(object);
    }

    @Override // java.util.Collection
    public int hashCode() {
        A01();
        return this.A00.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        A01();
        return new C59932no(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        A01();
        boolean zRemove = this.A00.remove(o);
        if (zRemove) {
            AbstractMapBasedMultimap abstractMapBasedMultimap = this.A04;
            abstractMapBasedMultimap.A00--;
            A02();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection c) {
        if (c.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.A00.removeAll(c);
        if (!zRemoveAll) {
            return zRemoveAll;
        }
        int size2 = this.A00.size();
        this.A04.A00 += size2 - size;
        A02();
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection c) {
        Preconditions.checkNotNull(c);
        int size = size();
        boolean zRetainAll = this.A00.retainAll(c);
        if (zRetainAll) {
            int size2 = this.A00.size();
            this.A04.A00 += size2 - size;
            A02();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        A01();
        return this.A00.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        A01();
        return this.A00.toString();
    }
}
