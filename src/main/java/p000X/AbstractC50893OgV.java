package p000X;

import java.util.AbstractCollection;
import java.util.Map;

/* renamed from: X.OgV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50893OgV<K, V> extends AbstractCollection<Map.Entry<K, V>> {
    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        ((C50894OgW) this).A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        return ((C50894OgW) this).A00.AI5(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        return ((C50894OgW) this).A00.remove(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return ((C50894OgW) this).A00.size();
    }
}
