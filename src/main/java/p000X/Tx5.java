package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class Tx5 implements Iterator, C0SI {
    public TxC A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        TxC txC = this.A00;
        Object obj = txC.A00;
        txC.next();
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
