package p000X;

import java.util.Collection;
import java.util.Iterator;
import kotlinx.collections.immutable.ImmutableSet;

/* loaded from: classes11.dex */
public final class U0D<K, V> extends AbstractC20780qW<K> implements ImmutableSet<K>, Collection, C0SI {
    public C59920Tzt A00;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        TVx tVx = this.A00.A01;
        C24750yX.A0G(tVx, 1);
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            txAArr[i] = new U5V();
            i++;
        } while (i < 8);
        return new U5O(tVx, txAArr);
    }
}
