package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TsY implements Iterable, U63, C0SI {
    public int A00;
    public int A01;
    public TsZ A02;

    @Override // java.lang.Iterable
    public Iterator iterator() {
        TsZ tsZ = this.A02;
        if (tsZ.A03 != this.A01) {
            throw new ConcurrentModificationException();
        }
        int i = this.A00;
        tsZ.A04(i);
        return new TxB(tsZ, i + 1, i + tsZ.A08[(i * 5) + 3]);
    }
}
