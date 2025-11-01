package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Tzw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59923Tzw<K, V> extends AbstractC21160rC<V> implements Collection<V>, C0SL {
    public U02 A00;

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
        U02 u02 = this.A00;
        C24750yX.A0G(u02, 1);
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            txAArr[i] = new U5W();
            i++;
        } while (i < 8);
        return new U5R(u02, txAArr);
    }
}
