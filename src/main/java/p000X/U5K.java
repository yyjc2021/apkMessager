package p000X;

import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5K<K, V> extends U03<Map.Entry<K, V>, K, V> {
    public U01 A00;

    @Override // p000X.AbstractC22560ta
    public int A01() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC22560ta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        U01 u01 = this.A00;
        C24750yX.A0G(u01, 1);
        Tx1 tx1 = new Tx1();
        tx1.A00 = new TxD(u01.A00, u01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx1;
    }
}
