package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlinx.collections.immutable.ImmutableSet;

/* loaded from: classes11.dex */
public final class U0C<K, V> extends AbstractC20780qW<Map.Entry<? extends K, ? extends V>> implements ImmutableSet<Map.Entry<? extends K, ? extends V>>, Collection, C0SI {
    public C59920Tzt A00;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return TIV.A00(entry, this.A00);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        TVx tVx = this.A00.A01;
        C24750yX.A0G(tVx, 1);
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            txAArr[i] = new U5U();
            i++;
        } while (i < 8);
        return new U5N(tVx, txAArr);
    }
}
