package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TxB implements Iterator, C0SI {
    public int A00;
    public final int A01;
    public final TsZ A02;
    public final int A03;

    public TxB(TsZ tsZ, int i, int i2) {
        this.A02 = tsZ;
        this.A03 = i2;
        this.A00 = i;
        this.A01 = tsZ.A03;
        if (tsZ.A07) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A03;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        TsZ tsZ = this.A02;
        int i = tsZ.A03;
        int i2 = this.A01;
        if (i != i2) {
            throw new ConcurrentModificationException();
        }
        int i3 = this.A00;
        this.A00 = tsZ.A08[(i3 * 5) + 3] + i3;
        TsY tsY = new TsY();
        tsY.A02 = tsZ;
        tsY.A00 = i3;
        tsY.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tsY;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
