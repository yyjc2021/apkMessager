package p000X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8cx */
/* loaded from: classes5.dex */
public final class C179878cx<K, V> extends AbstractSet<Map.Entry<K, V>> {
    public final /* synthetic */ C179838cq A00;

    public C179878cx(C179838cq c179838cq) {
        this.A00 = c179838cq;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        C179838cq c179838cq = this.A00;
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        C179848cr c179848crA00 = null;
        if (key == null) {
            return false;
        }
        try {
            c179848crA00 = C179838cq.A00(c179838cq, key, false);
        } catch (ClassCastException unused) {
        }
        return c179848crA00 != null && AbstractC57752iI.A00(c179848crA00.A06, entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new AbstractC190808yc() { // from class: X.8cy
            public C179888cy() {
                super(this.A00.A00);
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return A00();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            C179838cq c179838cq = this.A00;
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            C179848cr c179848crA00 = null;
            if (key != null) {
                try {
                    c179848crA00 = C179838cq.A00(c179838cq, key, false);
                } catch (ClassCastException unused) {
                }
                if (c179848crA00 != null && AbstractC57752iI.A00(c179848crA00.A06, entry.getValue())) {
                    c179838cq.A05(c179848crA00, true);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.size;
    }
}
