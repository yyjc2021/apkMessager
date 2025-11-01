package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class Tx0 implements Iterator, C0SI {
    public U5S A00;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return this.A00.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A00.remove();
    }
}
