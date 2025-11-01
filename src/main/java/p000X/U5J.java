package p000X;

import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5J<K, V> extends U03<Map.Entry<K, V>, K, V> {
    public U02 A00;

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
        U02 u02 = this.A00;
        C24750yX.A0G(u02, 1);
        Tx0 tx0 = new Tx0();
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            U5T u5t = new U5T();
            u5t.A00 = tx0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            txAArr[i] = u5t;
            i++;
        } while (i < 8);
        tx0.A00 = new U5S(u02, txAArr);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx0;
    }
}
