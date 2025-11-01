package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class Tx2 implements Iterator, C0SI {
    public TxD A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        TxD txD = this.A00;
        txD.next();
        return txD.A01;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A00.remove();
    }
}
