package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXD implements Iterator {
    public final Iterator A00;
    public final /* synthetic */ C55216Rcg A01;

    public RXD(C55216Rcg c55216Rcg) {
        this.A01 = c55216Rcg;
        this.A00 = c55216Rcg.A00.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.A00.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }
}
