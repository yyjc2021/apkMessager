package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S5A extends Tx9 {
    public C59764Twz A00;

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A01 + 2;
        this.A01 = i;
        C59764Twz c59764Twz = this.A00;
        Object[] objArr = this.A02;
        Object obj = objArr[i - 2];
        Object obj2 = objArr[i - 1];
        S51 s51 = new S51();
        ((C59776TxT) s51).A00 = obj;
        ((C59776TxT) s51).A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        s51.A00 = c59764Twz;
        s51.A01 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s51;
    }
}
