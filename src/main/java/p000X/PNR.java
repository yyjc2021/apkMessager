package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;

/* loaded from: classes10.dex */
public final class PNR<K> extends AbstractMapBasedMultimap<K, V>.SortedKeySet implements NavigableSet<K> {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNR(final AbstractMapBasedMultimap this$0, NavigableMap subMap) {
        super(this$0, subMap);
        this.A00 = this$0;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object k) {
        return ((NavigableMap) ((SortedMap) this.A00)).ceilingKey(k);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return new PNR(this.A00, ((NavigableMap) ((SortedMap) this.A00)).descendingMap());
    }

    @Override // java.util.NavigableSet
    public Object floor(Object k) {
        return ((NavigableMap) ((SortedMap) this.A00)).floorKey(k);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object toElement, boolean inclusive) {
        return new PNR(this.A00, ((NavigableMap) ((SortedMap) this.A00)).headMap(toElement, inclusive));
    }

    @Override // java.util.NavigableSet
    public Object higher(Object k) {
        return ((NavigableMap) ((SortedMap) this.A00)).higherKey(k);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object k) {
        return ((NavigableMap) ((SortedMap) this.A00)).lowerKey(k);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        Iterator<E> it = iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        Iterator itDescendingIterator = descendingIterator();
        if (!itDescendingIterator.hasNext()) {
            return null;
        }
        Object next = itDescendingIterator.next();
        itDescendingIterator.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive) {
        return new PNR(this.A00, ((NavigableMap) ((SortedMap) this.A00)).subMap(fromElement, fromInclusive, toElement, toInclusive));
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object fromElement, boolean inclusive) {
        return new PNR(this.A00, ((NavigableMap) ((SortedMap) this.A00)).tailMap(fromElement, inclusive));
    }
}
