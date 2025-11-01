package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXQ implements Iterator {
    public int A00;
    public final int A01;
    public final /* synthetic */ RKT A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RXQ(RKT rkt) {
        this();
        this.A02 = rkt;
        this.A00 = 0;
        this.A01 = rkt.A05();
    }

    private final byte A00() {
        int i = this.A00;
        if (i >= this.A01) {
            throw AnonymousClass001.A14();
        }
        this.A00 = i + 1;
        return this.A02.A03(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(A00());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }

    public RXQ() {
    }
}
