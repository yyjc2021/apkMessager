package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXN implements Iterator {
    public int A00;
    public final int A01;
    public final /* synthetic */ RKQ A02;

    public RXN(RKQ rkq) {
        this.A02 = rkq;
        this.A00 = 0;
        this.A01 = rkq.A01();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i = this.A00;
        if (i >= this.A01) {
            throw AnonymousClass001.A14();
        }
        this.A00 = i + 1;
        return Byte.valueOf(((PMI) this.A02).zza[i]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }

    public RXN() {
    }
}
