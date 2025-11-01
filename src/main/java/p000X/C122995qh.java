package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C122995qh<K, V> extends AbstractCollection<V> {
    public final Map A00;

    public C122995qh(Map map) {
        this.A00 = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object o) {
        return this.A00.containsValue(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C123025qk(this.A00.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        try {
            return super.remove(o);
        } catch (UnsupportedOperationException unused) {
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (Objects.equal(o, entryA13.getValue())) {
                    map.remove(entryA13.getKey());
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection c) {
        try {
            Preconditions.checkNotNull(c);
            return super.removeAll(c);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (c.contains(entryA13.getValue())) {
                    hashSetA0x.add(entryA13.getKey());
                }
            }
            return map.keySet().removeAll(hashSetA0x);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection c) {
        try {
            Preconditions.checkNotNull(c);
            return super.retainAll(c);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (c.contains(entryA13.getValue())) {
                    hashSetA0x.add(entryA13.getKey());
                }
            }
            return map.keySet().retainAll(hashSetA0x);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.A00.size();
    }
}
