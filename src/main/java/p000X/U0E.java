package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlinx.collections.immutable.ImmutableSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U0E<K, V> extends AbstractC20780qW<Map.Entry<? extends K, ? extends V>> implements ImmutableSet<Map.Entry<? extends K, ? extends V>>, Collection, C0SI {
    public C59921Tzu A00;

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
        C59921Tzu c59921Tzu = this.A00;
        C24750yX.A0G(c59921Tzu, 1);
        Tx4 tx4 = new Tx4();
        tx4.A00 = TxC.A00(c59921Tzu);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx4;
    }
}
