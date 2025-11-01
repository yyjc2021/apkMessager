package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5T extends TxA {
    public Tx0 A00;

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A01 + 2;
        this.A01 = i;
        Tx0 tx0 = this.A00;
        Object[] objArr = this.A02;
        Object obj = objArr[i - 2];
        Object obj2 = objArr[i - 1];
        C24750yX.A0G(tx0, 1);
        U5L u5l = new U5L();
        ((C59777TxU) u5l).A00 = obj;
        ((C59777TxU) u5l).A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u5l.A01 = tx0;
        u5l.A00 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5l;
    }
}
