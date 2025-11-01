package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXO implements Iterator {
    public int A00;
    public final int A01;
    public final /* synthetic */ RKU A02;

    public RXO(RKU rku) {
        this.A02 = rku;
        this.A00 = 0;
        this.A01 = rku.A03();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b;
        int i = this.A00;
        if (i >= this.A01) {
            throw AnonymousClass001.A14();
        }
        this.A00 = i + 1;
        PMQ pmq = (PMQ) this.A02;
        if (pmq instanceof PMP) {
            PMP pmp = (PMP) pmq;
            b = pmp.zza[pmp.zzc + i];
        } else {
            b = pmq.zza[i];
        }
        return Byte.valueOf(b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }

    public RXO() {
    }
}
