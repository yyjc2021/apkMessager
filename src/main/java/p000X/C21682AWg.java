package p000X;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: X.AWg */
/* loaded from: classes5.dex */
public final class C21682AWg<K> extends AbstractSet<K> {
    public final /* synthetic */ C179838cq A00;

    public C21682AWg(C179838cq c179838cq) {
        this.A00 = c179838cq;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new AbstractC190808yc() { // from class: X.9Xk
            {
                super(this.A00.A00);
            }

            @Override // java.util.Iterator
            public Object next() {
                return A00().A07;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        C179838cq c179838cq = this.A00;
        C179848cr c179848crA00 = null;
        if (obj == null) {
            return false;
        }
        try {
            c179848crA00 = C179838cq.A00(c179838cq, obj, false);
        } catch (ClassCastException unused) {
        }
        if (c179848crA00 == null) {
            return false;
        }
        c179838cq.A05(c179848crA00, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.size;
    }
}
