package p000X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rcb */
/* loaded from: classes10.dex */
public final class C55211Rcb extends AbstractCollection {
    public final Map A00;

    public C55211Rcb(Map map) {
        this.A00 = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.A00.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        C51899PMg c51899PMg = new C51899PMg();
        if (itA12 == null) {
            throw null;
        }
        c51899PMg.A00 = itA12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51899PMg;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        try {
            return super.remove(obj);
        } catch (UnsupportedOperationException unused) {
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (AbstractC53271Q9x.A00(obj, entryA13.getValue())) {
                    map.remove(entryA13.getKey());
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        try {
            if (collection != null) {
                return super.removeAll(collection);
            }
            throw null;
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (collection.contains(entryA13.getValue())) {
                    hashSetA0x.add(entryA13.getKey());
                }
            }
            return map.keySet().removeAll(hashSetA0x);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        try {
            if (collection != null) {
                return super.retainAll(collection);
            }
            throw null;
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Map map = this.A00;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (collection.contains(entryA13.getValue())) {
                    hashSetA0x.add(entryA13.getKey());
                }
            }
            return map.keySet().retainAll(hashSetA0x);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.A00.size();
    }
}
