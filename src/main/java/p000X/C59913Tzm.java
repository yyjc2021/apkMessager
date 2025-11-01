package p000X;

import java.util.Iterator;
import kotlinx.collections.immutable.ImmutableCollection;

/* renamed from: X.Tzm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59913Tzm<K, V> extends AbstractC18270lw<V> implements ImmutableCollection<V>, C0SI {
    public C59920Tzt A00;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.A00.containsValue(obj);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        TVx tVx = this.A00.A01;
        C24750yX.A0G(tVx, 1);
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            txAArr[i] = new U5W();
            i++;
        } while (i < 8);
        return new U5P(tVx, txAArr);
    }
}
