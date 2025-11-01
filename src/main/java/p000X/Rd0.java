package p000X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes10.dex */
public final class Rd0<K, V> extends AbstractSet<Map.Entry<K, V>> {
    public final /* synthetic */ C55225Rcp A00;

    public Rd0(final C55225Rcp this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(Object entry) {
        Map.Entry entry2 = (Map.Entry) entry;
        if (contains(entry2)) {
            return false;
        }
        this.A00.put((Comparable) entry2.getKey(), entry2.getValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        Map.Entry entry = (Map.Entry) o;
        V v = this.A00.get(entry.getKey());
        Object value = entry.getValue();
        if (v != value) {
            return v != null && v.equals(value);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new RXK(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        Map.Entry entry = (Map.Entry) o;
        if (!contains(entry)) {
            return false;
        }
        this.A00.remove(entry.getKey());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.size();
    }
}
