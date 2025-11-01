package p000X;

import java.util.Iterator;
import kotlinx.collections.immutable.ImmutableCollection;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59914Tzn<K, V> extends AbstractC18270lw<V> implements ImmutableCollection<V>, C0SI {
    public C59921Tzu A00;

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
        C59921Tzu c59921Tzu = this.A00;
        C24750yX.A0G(c59921Tzu, 1);
        Tx6 tx6 = new Tx6();
        tx6.A00 = TxC.A00(c59921Tzu);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx6;
    }
}
