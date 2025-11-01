package p000X;

import java.util.Collection;
import java.util.Iterator;
import kotlinx.collections.immutable.ImmutableSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U0F<K, V> extends AbstractC20780qW<K> implements ImmutableSet<K>, Collection, C0SI {
    public C59921Tzu A00;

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
        C59921Tzu c59921Tzu = this.A00;
        C24750yX.A0G(c59921Tzu, 1);
        Tx5 tx5 = new Tx5();
        tx5.A00 = TxC.A00(c59921Tzu);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx5;
    }
}
