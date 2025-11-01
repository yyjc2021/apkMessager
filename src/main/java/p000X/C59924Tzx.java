package p000X;

import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59924Tzx<K, V> extends AbstractC21160rC<V> implements Collection<V>, C0SL {
    public U01 A00;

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
        U01 u01 = this.A00;
        C24750yX.A0G(u01, 1);
        Tx3 tx3 = new Tx3();
        tx3.A00 = new TxD(u01.A00, u01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx3;
    }
}
