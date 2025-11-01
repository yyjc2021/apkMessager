package p000X;

import java.util.Collection;
import java.util.Set;

/* loaded from: classes10.dex */
public final class POT<K, V> extends C4EO<K, Collection<V>> {
    public C4G6 A00;

    @Override // p000X.C4EO
    public Set A03() {
        return new POS(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.A00.containsKey(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object key) {
        if (containsKey(key)) {
            return this.A00.AWR(key);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // p000X.C4EO, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.A00.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object key) {
        if (containsKey(key)) {
            return this.A00.CoB(key);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A00.keySet().size();
    }
}
