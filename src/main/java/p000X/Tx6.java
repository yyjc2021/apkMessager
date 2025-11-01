package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class Tx6 implements Iterator, C0SI {
    public TxC A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.A00.next().A02;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
