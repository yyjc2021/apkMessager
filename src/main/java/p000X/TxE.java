package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class TxE implements Iterator, C0SI {
    public int A00;
    public boolean A01 = true;
    public final Tx9[] A02;

    public TxE(TW8 tw8, Tx9[] tx9Arr) {
        this.A02 = tx9Arr;
        Tx9 tx9 = tx9Arr[0];
        Object[] objArr = tw8.A02;
        int iBitCount = Integer.bitCount(tw8.A00) * 2;
        tx9.A02 = objArr;
        tx9.A00 = iBitCount;
        tx9.A01 = 0;
        this.A00 = 0;
        A02();
    }

    private final int A01(int i) {
        Tx9 tx9;
        Object[] objArr;
        int iBitCount;
        Tx9[] tx9Arr = this.A02;
        Tx9 tx92 = tx9Arr[i];
        int i2 = tx92.A01;
        if (i2 < tx92.A00) {
            return i;
        }
        Object[] objArr2 = tx92.A02;
        if (i2 >= objArr2.length) {
            return -1;
        }
        Object obj = objArr2[i2];
        C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        TW8 tw8 = (TW8) obj;
        if (i == 6) {
            tx9 = tx9Arr[7];
            objArr = tw8.A02;
            iBitCount = objArr.length;
        } else {
            tx9 = tx9Arr[i + 1];
            objArr = tw8.A02;
            iBitCount = Integer.bitCount(tw8.A00) * 2;
        }
        tx9.A02 = objArr;
        tx9.A00 = iBitCount;
        tx9.A01 = 0;
        return A01(i + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02() {
        Tx9[] tx9Arr = this.A02;
        int i = this.A00;
        Tx9 tx9 = tx9Arr[i];
        if (tx9.A01 < tx9.A00) {
            return;
        }
        while (-1 < i) {
            int iA01 = A01(i);
            if (iA01 == -1) {
                Tx9 tx92 = tx9Arr[i];
                int i2 = tx92.A01;
                if (i2 < tx92.A02.length) {
                    tx92.A01 = i2 + 1;
                    iA01 = A01(i);
                    if (iA01 != -1) {
                    }
                }
            } else if (iA01 != -1) {
                this.A00 = iA01;
                return;
            }
            if (i > 0) {
                tx9Arr[i - 1].A01++;
            }
            Tx9 tx93 = tx9Arr[i];
            tx93.A02 = TW8.A04.A02;
            tx93.A00 = 0;
            tx93.A01 = 0;
            i--;
        }
        this.A01 = false;
    }

    public final Object A03() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Tx9 tx9 = this.A02[this.A00];
        return tx9.A02[tx9.A01];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object next = this.A02[this.A00].next();
        A02();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        U00 u00;
        if (!(this instanceof S56)) {
            throw AnonymousClass002.A0B();
        }
        S56 s56 = (S56) this;
        if (!s56.A02) {
            throw new IllegalStateException();
        }
        if (s56.hasNext()) {
            Object objA03 = s56.A03();
            u00 = s56.A03;
            C07260Aa.A02(u00).remove(s56.A01);
            S56.A00(s56, u00.A03, objA03, AnonymousClass001.A03(objA03), 0);
        } else {
            u00 = s56.A03;
            C07260Aa.A02(u00).remove(s56.A01);
        }
        s56.A01 = null;
        s56.A02 = false;
        s56.A00 = u00.A00;
    }
}
