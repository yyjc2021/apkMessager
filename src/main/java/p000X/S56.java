package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class S56 extends TxE implements Iterator, C0SI {
    public int A00;
    public Object A01;
    public boolean A02;
    public final U00 A03;

    public S56(U00 u00, Tx9[] tx9Arr) {
        super(u00.A03, tx9Arr);
        this.A03 = u00;
        this.A00 = u00.A00;
    }

    public static final void A00(S56 s56, TW8 tw8, Object obj, int i, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            Tx9[] tx9Arr = ((TxE) s56).A02;
            Tx9 tx9 = tx9Arr[i2];
            Object[] objArr = tw8.A02;
            int length = objArr.length;
            int i4 = 0;
            tx9.A02 = objArr;
            tx9.A00 = length;
            while (true) {
                tx9.A01 = i4;
                if (C24750yX.areEqual(tx9.A02[i4], obj)) {
                    break;
                }
                tx9 = tx9Arr[i2];
                i4 = tx9.A01 + 2;
            }
        } else {
            int i5 = 1 << ((i >> i3) & 31);
            int i6 = tw8.A00;
            if ((i5 & i6) == 0) {
                int iA0C = tw8.A0C(i5);
                TW8 tw8A0E = tw8.A0E(iA0C);
                Tx9 tx92 = ((TxE) s56).A02[i2];
                Object[] objArr2 = tw8.A02;
                int iBitCount = Integer.bitCount(tw8.A00) * 2;
                tx92.A02 = objArr2;
                tx92.A00 = iBitCount;
                tx92.A01 = iA0C;
                A00(s56, tw8A0E, obj, i, i2 + 1);
                return;
            }
            int iA08 = AbstractC56224RyX.A08(i5, i6);
            Tx9 tx93 = ((TxE) s56).A02[i2];
            Object[] objArr3 = tw8.A02;
            int iBitCount2 = Integer.bitCount(i6) * 2;
            tx93.A02 = objArr3;
            tx93.A00 = iBitCount2;
            tx93.A01 = iA08;
        }
        ((TxE) s56).A00 = i2;
    }

    @Override // p000X.TxE, java.util.Iterator
    public Object next() {
        if (this.A03.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        this.A01 = A03();
        this.A02 = true;
        return super.next();
    }
}
