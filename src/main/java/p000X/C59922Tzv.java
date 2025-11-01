package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Tzv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59922Tzv<K, V> extends AbstractC21160rC<V> implements Collection<V>, C0SL {
    public U00 A00;

    @Override // p000X.AbstractC21160rC
    public int A00() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC21160rC, java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        U00 u00 = this.A00;
        Tx9[] tx9Arr = new Tx9[8];
        int i = 0;
        do {
            tx9Arr[i] = new S5D();
            i++;
        } while (i < 8);
        return new S59(u00, tx9Arr);
    }
}
