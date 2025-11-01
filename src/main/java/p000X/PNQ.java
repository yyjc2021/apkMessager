package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes10.dex */
public class PNQ<K, V> extends AbstractMapBasedMultimap<K, V>.AsMap implements SortedMap<K, Collection<V>> {
    public SortedSet A00;
    public final /* synthetic */ AbstractMapBasedMultimap A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNQ(final AbstractMapBasedMultimap this$0, SortedMap submap) {
        super(this$0, submap);
        this.A01 = this$0;
    }

    public /* bridge */ /* synthetic */ Set A02() {
        if (!(this instanceof PNP)) {
            return new PNO(this.A01, (SortedMap) this.A00);
        }
        PNP pnp = (PNP) this;
        return new PNR(pnp.A00, (NavigableMap) ((SortedMap) pnp.A00));
    }

    @Override // java.util.SortedMap, java.util.Map
    /* renamed from: A05 */
    public SortedSet keySet() {
        SortedSet pno;
        SortedSet sortedSet = this.A00;
        if (sortedSet != null) {
            return sortedSet;
        }
        if (this instanceof PNP) {
            PNP pnp = (PNP) this;
            pno = new PNR(pnp.A00, (NavigableMap) ((SortedMap) pnp.A00));
        } else {
            pno = new PNO(this.A01, (SortedMap) this.A00);
        }
        this.A00 = pno;
        return pno;
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return ((SortedMap) this.A00).comparator();
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return ((SortedMap) this.A00).firstKey();
    }

    @Override // java.util.SortedMap
    public SortedMap headMap(Object toKey) {
        return this instanceof PNP ? ((PNP) this).headMap(toKey, false) : new PNQ(this.A01, ((SortedMap) this.A00).headMap(toKey));
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return ((SortedMap) this.A00).lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap subMap(Object fromKey, Object toKey) {
        return this instanceof PNP ? ((PNP) this).subMap(fromKey, true, toKey, false) : new PNQ(this.A01, ((SortedMap) this.A00).subMap(fromKey, toKey));
    }

    @Override // java.util.SortedMap
    public SortedMap tailMap(Object fromKey) {
        return this instanceof PNP ? ((PNP) this).tailMap(fromKey, true) : new PNQ(this.A01, ((SortedMap) this.A00).tailMap(fromKey));
    }
}
