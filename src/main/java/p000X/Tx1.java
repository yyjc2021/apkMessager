package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tx1 implements Iterator, C0SI {
    public TxD A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        TxD txD = this.A00;
        C58389TCp next = txD.next();
        U02 u02 = txD.A05.A02;
        Object obj = txD.A01;
        C24750yX.A0G(u02, 1);
        Object obj2 = next.A02;
        U5M u5m = new U5M();
        ((C59777TxU) u5m).A00 = obj;
        ((C59777TxU) u5m).A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u5m.A00 = u02;
        u5m.A01 = next;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5m;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A00.remove();
    }
}
