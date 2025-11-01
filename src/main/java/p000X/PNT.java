package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* loaded from: classes10.dex */
public final class PNT<V> extends AbstractMapBasedMultimap<K, V>.WrappedSortedSet implements NavigableSet<V> {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNT(final AbstractC50872Og9 this$0, AbstractMapBasedMultimap key, Object delegate, NavigableSet ancestor) {
        super(this$0, key, delegate, ancestor);
        this.A00 = key;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object v) {
        return ((NavigableSet) ((SortedSet) this.A00)).ceiling(v);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return new C59932no(this, ((NavigableSet) ((SortedSet) this.A00)).descendingIterator());
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        NavigableSet navigableSetDescendingSet = ((NavigableSet) ((SortedSet) this.A00)).descendingSet();
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNT(abstractC50872Og9, abstractMapBasedMultimap, obj, navigableSetDescendingSet);
    }

    @Override // java.util.NavigableSet
    public Object floor(Object v) {
        return ((NavigableSet) ((SortedSet) this.A00)).floor(v);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object toElement, boolean inclusive) {
        NavigableSet navigableSetHeadSet = ((NavigableSet) ((SortedSet) this.A00)).headSet(toElement, inclusive);
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNT(abstractC50872Og9, abstractMapBasedMultimap, obj, navigableSetHeadSet);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object v) {
        return ((NavigableSet) ((SortedSet) this.A00)).higher(v);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object v) {
        return ((NavigableSet) ((SortedSet) this.A00)).lower(v);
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
        NavigableSet navigableSetSubSet = ((NavigableSet) ((SortedSet) this.A00)).subSet(fromElement, fromInclusive, toElement, toInclusive);
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNT(abstractC50872Og9, abstractMapBasedMultimap, obj, navigableSetSubSet);
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object fromElement, boolean inclusive) {
        NavigableSet navigableSetTailSet = ((NavigableSet) ((SortedSet) this.A00)).tailSet(fromElement, inclusive);
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNT(abstractC50872Og9, abstractMapBasedMultimap, obj, navigableSetTailSet);
    }
}
