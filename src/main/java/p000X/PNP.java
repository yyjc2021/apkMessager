package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableEntry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes10.dex */
public final class PNP<K, V> extends AbstractMapBasedMultimap<K, V>.SortedAsMap implements NavigableMap<K, Collection<V>> {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNP(final AbstractMapBasedMultimap this$0, NavigableMap submap) {
        super(this$0, submap);
        this.A00 = this$0;
    }

    private ImmutableEntry A00(Iterator entryIterator) {
        if (!entryIterator.hasNext()) {
            return null;
        }
        Map.Entry entryA13 = AnonymousClass001.A13(entryIterator);
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Collection collectionA0H = abstractMapBasedMultimap.A0H();
        collectionA0H.addAll((Collection) entryA13.getValue());
        entryIterator.remove();
        return new ImmutableEntry(entryA13.getKey(), abstractMapBasedMultimap.A0K(collectionA0H));
    }

    public /* bridge */ /* synthetic */ SortedSet A05() {
        return super.keySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry ceilingEntry(Object key) {
        Map.Entry<K, V> entryCeilingEntry = ((NavigableMap) ((SortedMap) this.A00)).ceilingEntry(key);
        if (entryCeilingEntry == null) {
            return null;
        }
        return A04(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object key) {
        return ((NavigableMap) ((SortedMap) this.A00)).ceilingKey(key);
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap descendingMap() {
        return new PNP(this.A00, ((NavigableMap) ((SortedMap) this.A00)).descendingMap());
    }

    @Override // java.util.NavigableMap
    public Map.Entry firstEntry() {
        Map.Entry<K, V> entryFirstEntry = ((NavigableMap) ((SortedMap) this.A00)).firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return A04(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public Map.Entry floorEntry(Object key) {
        Map.Entry<K, V> entryFloorEntry = ((NavigableMap) ((SortedMap) this.A00)).floorEntry(key);
        if (entryFloorEntry == null) {
            return null;
        }
        return A04(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object key) {
        return ((NavigableMap) ((SortedMap) this.A00)).floorKey(key);
    }

    @Override // java.util.NavigableMap
    public NavigableMap headMap(Object toKey, boolean inclusive) {
        return new PNP(this.A00, ((NavigableMap) ((SortedMap) this.A00)).headMap(toKey, inclusive));
    }

    @Override // java.util.NavigableMap
    public Map.Entry higherEntry(Object key) {
        Map.Entry<K, V> entryHigherEntry = ((NavigableMap) ((SortedMap) this.A00)).higherEntry(key);
        if (entryHigherEntry == null) {
            return null;
        }
        return A04(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object key) {
        return ((NavigableMap) ((SortedMap) this.A00)).higherKey(key);
    }

    @Override // java.util.SortedMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry lastEntry() {
        Map.Entry<K, V> entryLastEntry = ((NavigableMap) ((SortedMap) this.A00)).lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return A04(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public Map.Entry lowerEntry(Object key) {
        Map.Entry<K, V> entryLowerEntry = ((NavigableMap) ((SortedMap) this.A00)).lowerEntry(key);
        if (entryLowerEntry == null) {
            return null;
        }
        return A04(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object key) {
        return ((NavigableMap) ((SortedMap) this.A00)).lowerKey(key);
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry pollFirstEntry() {
        return A00(AnonymousClass001.A10(this));
    }

    @Override // java.util.NavigableMap
    public Map.Entry pollLastEntry() {
        return A00(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive) {
        return new PNP(this.A00, ((NavigableMap) ((SortedMap) this.A00)).subMap(fromKey, fromInclusive, toKey, toInclusive));
    }

    @Override // java.util.NavigableMap
    public NavigableMap tailMap(Object fromKey, boolean inclusive) {
        return new PNP(this.A00, ((NavigableMap) ((SortedMap) this.A00)).tailMap(fromKey, inclusive));
    }
}
