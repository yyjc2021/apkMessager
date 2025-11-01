package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.4KM, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4KM<E> extends AbstractCollection<E> {
    public final Predicate A00;
    public final Collection A01;

    public C4KM(Predicate unfiltered, Collection predicate) {
        this.A01 = predicate;
        this.A00 = unfiltered;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object element) {
        Preconditions.checkArgument(this.A00.apply(element));
        return this.A01.add(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            Preconditions.checkArgument(this.A00.apply(it.next()));
        }
        return this.A01.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        AbstractC53412Zr.A0B(this.A00, this.A01);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object element) {
        Collection collection = this.A01;
        Preconditions.checkNotNull(collection);
        try {
            if (collection.contains(element)) {
                return this.A00.apply(element);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        return AbstractC1072852c.A01(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return !(AbstractC29311Iu.A00(this.A00, this.A01.iterator()) != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Iterator<E> it = this.A01.iterator();
        Predicate predicate = this.A00;
        if (it == null) {
            Preconditions.checkNotNull(it);
        } else {
            if (predicate != null) {
                return new C62862su(predicate, it);
            }
            Preconditions.checkNotNull(predicate);
        }
        throw C0RU.createAndThrow();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object element) {
        return contains(element) && this.A01.remove(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection collection) {
        Iterator<E> it = this.A01.iterator();
        boolean z = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.A00.apply(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(final Collection collection) {
        Iterator<E> it = this.A01.iterator();
        boolean z = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.A00.apply(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        Iterator<E> it = this.A01.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.A00.apply(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] array) {
        Iterator<E> it = iterator();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC29311Iu.A04(arrayListA0t, it);
        return arrayListA0t.toArray(array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        AbstractC29311Iu.A04(arrayList, it);
        return arrayList.toArray();
    }
}
