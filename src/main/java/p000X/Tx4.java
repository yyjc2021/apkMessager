package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tx4 implements Iterator, C0SI {
    public TxC A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        TxC txC = this.A00;
        Object obj = txC.A00;
        Object obj2 = txC.next().A02;
        C59777TxU c59777TxU = new C59777TxU();
        c59777TxU.A00 = obj;
        c59777TxU.A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59777TxU;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
