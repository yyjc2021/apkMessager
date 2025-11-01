package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableEntry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5LF */
/* loaded from: classes4.dex */
public class C5LF<K, V> extends C4EO<K, Collection<V>> {
    public final transient Map A00;
    public final /* synthetic */ AbstractMapBasedMultimap A01;

    public C5LF(final AbstractMapBasedMultimap this$0, Map submap) {
        this.A01 = this$0;
        this.A00 = submap;
    }

    @Override // p000X.C4EO
    public Set A03() {
        return new AbstractC50908Ogo<K, Collection<V>>() { // from class: X.5qi
            public C123005qi() {
            }

            @Override // p000X.AbstractC50908Ogo
            public Map A00() {
                return this.A00;
            }

            @Override // p000X.AbstractC50908Ogo, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                Set<Map.Entry<K, V>> setEntrySet = this.A00.A00.entrySet();
                Preconditions.checkNotNull(setEntrySet);
                try {
                    return setEntrySet.contains(o);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new C123015qj(this.A00);
            }

            @Override // p000X.AbstractC50908Ogo, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                Object objRemove;
                if (!contains(o)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o;
                entry.getClass();
                AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00.A01;
                Object key = entry.getKey();
                Map map = abstractMapBasedMultimap.A01;
                Preconditions.checkNotNull(map);
                try {
                    objRemove = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    objRemove = null;
                }
                Collection collection = (Collection) objRemove;
                if (collection == null) {
                    return true;
                }
                int size = collection.size();
                collection.clear();
                abstractMapBasedMultimap.A00 -= size;
                return true;
            }
        };
    }

    public ImmutableEntry A04(Map.Entry entry) {
        Object key = entry.getKey();
        return new ImmutableEntry(key, this.A01.A0J(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Map map = this.A00;
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A01;
        if (map == abstractMapBasedMultimap.A01) {
            abstractMapBasedMultimap.clear();
        } else {
            AbstractC29311Iu.A03(new C123015qj(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Map map = this.A00;
        Preconditions.checkNotNull(map);
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object object) {
        return this == object || this.A00.equals(object);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object key) {
        Collection collection = (Collection) AnonymousClass272.A03(key, this.A00);
        if (collection == null) {
            return null;
        }
        return this.A01.A0J(key, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.C4EO, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.A01.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object key) {
        Collection collection = (Collection) this.A00.remove(key);
        if (collection == null) {
            return null;
        }
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A01;
        Collection collectionA0H = abstractMapBasedMultimap.A0H();
        collectionA0H.addAll(collection);
        abstractMapBasedMultimap.A00 -= collection.size();
        collection.clear();
        return collectionA0H;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A00.size();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return this.A00.toString();
    }
}
