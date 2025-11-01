package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class U5S extends TxF implements Iterator, C0SI {
    public int A00;
    public Object A01;
    public boolean A02;
    public final U02 A03;

    public U5S(U02 u02, TxA[] txAArr) {
        super(u02.A04, txAArr);
        this.A03 = u02;
        this.A00 = u02.A00;
    }

    public static final void A00(Object obj, U5S u5s, TVx tVx, int i, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            TxA[] txAArr = ((TxF) u5s).A02;
            TxA txA = txAArr[i2];
            Object[] objArr = tVx.A02;
            int length = objArr.length;
            int i4 = 0;
            txA.A02 = objArr;
            txA.A00 = length;
            while (true) {
                txA.A01 = i4;
                if (C24750yX.areEqual(txA.A02[i4], obj)) {
                    break;
                }
                txA = txAArr[i2];
                i4 = txA.A01 + 2;
            }
        } else {
            int i5 = 1 << ((i >> i3) & 31);
            int i6 = tVx.A00;
            if ((i5 & i6) == 0) {
                int iA08 = tVx.A08(i5);
                TVx tVxA0A = tVx.A0A(iA08);
                TxA txA2 = ((TxF) u5s).A02[i2];
                Object[] objArr2 = tVx.A02;
                int iBitCount = Integer.bitCount(tVx.A00) * 2;
                txA2.A02 = objArr2;
                txA2.A00 = iBitCount;
                txA2.A01 = iA08;
                A00(obj, u5s, tVxA0A, i, i2 + 1);
                return;
            }
            int iA082 = AbstractC56224RyX.A08(i5, i6);
            TxA txA3 = ((TxF) u5s).A02[i2];
            Object[] objArr3 = tVx.A02;
            int iBitCount2 = Integer.bitCount(i6) * 2;
            txA3.A02 = objArr3;
            txA3.A00 = iBitCount2;
            txA3.A01 = iA082;
        }
        ((TxF) u5s).A00 = i2;
    }

    @Override // p000X.TxF, java.util.Iterator
    public Object next() {
        if (this.A03.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        this.A01 = A02();
        this.A02 = true;
        return super.next();
    }
}
