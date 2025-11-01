package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Ogo */
/* loaded from: classes10.dex */
public abstract class AbstractC50908Ogo<K, V> extends C4HQ<Map.Entry<K, V>> {
    public Map A00() {
        return ((POS) this).A00;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        A00().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        Object key = entry.getKey();
        Map mapA00 = A00();
        Object objA03 = AnonymousClass272.A03(key, mapA00);
        if (Objects.equal(objA03, entry.getValue())) {
            return objA03 != null || mapA00.containsKey(key);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return A00().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (contains(o) && (o instanceof Map.Entry)) {
            return A00().keySet().remove(((Map.Entry) o).getKey());
        }
        return false;
    }

    @Override // p000X.C4HQ, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection c) {
        try {
            Preconditions.checkNotNull(c);
            return super.removeAll(c);
        } catch (UnsupportedOperationException unused) {
            Iterator it = c.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= remove(it.next());
            }
            return zRemove;
        }
    }

    @Override // p000X.C4HQ, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection c) {
        try {
            Preconditions.checkNotNull(c);
            return super.retainAll(c);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet(AnonymousClass272.A00(c.size()));
            for (Object obj : c) {
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            return A00().keySet().retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return A00().size();
    }
}
