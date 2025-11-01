package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.EvictingQueue;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.44M, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C44M<E> extends C4IG implements Collection<E> {
    public Collection A02() {
        return ((EvictingQueue) this).delegate;
    }

    @Override // java.util.Collection
    public boolean add(Object element) {
        if (!(this instanceof EvictingQueue)) {
            return A02().add(element);
        }
        EvictingQueue evictingQueue = (EvictingQueue) this;
        if (element == null) {
            Preconditions.checkNotNull(element);
            throw C0RU.createAndThrow();
        }
        if (evictingQueue.maxSize != 0) {
            if (evictingQueue.size() == evictingQueue.maxSize) {
                evictingQueue.delegate.remove();
            }
            evictingQueue.delegate.add(element);
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        if (!(this instanceof EvictingQueue)) {
            return A02().addAll(collection);
        }
        EvictingQueue evictingQueue = (EvictingQueue) this;
        int size = collection.size();
        if (size < evictingQueue.maxSize) {
            return AbstractC29311Iu.A04(evictingQueue, collection.iterator());
        }
        evictingQueue.clear();
        return AbstractC53412Zr.A0C(AbstractC53412Zr.A02(collection, size - evictingQueue.maxSize), evictingQueue);
    }

    @Override // java.util.Collection
    public void clear() {
        A02().clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object object) {
        return A02().contains(object);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return A02().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return A02().isEmpty();
    }

    public Iterator iterator() {
        return A02().iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object object) {
        return A02().remove(object);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        return A02().removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        return A02().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return A02().size();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        return A02().toArray(array);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return A02().toArray();
    }
}
