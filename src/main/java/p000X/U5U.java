package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5U extends TxA {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A01 + 2;
        this.A01 = i;
        Object[] objArr = this.A02;
        Object obj = objArr[i - 2];
        Object obj2 = objArr[i - 1];
        C59777TxU c59777TxU = new C59777TxU();
        c59777TxU.A00 = obj;
        c59777TxU.A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59777TxU;
    }
}
