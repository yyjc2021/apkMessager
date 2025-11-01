package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class TxF implements Iterator, C0SI {
    public int A00;
    public boolean A01;
    public final TxA[] A02;

    public TxF(TVx tVx, TxA[] txAArr) {
        C24750yX.A0G(tVx, 1);
        this.A02 = txAArr;
        this.A01 = true;
        TxA txA = txAArr[0];
        Object[] objArr = tVx.A02;
        int iBitCount = Integer.bitCount(tVx.A00) * 2;
        txA.A02 = objArr;
        txA.A00 = iBitCount;
        txA.A01 = 0;
        this.A00 = 0;
        A01();
    }

    private final int A00(int i) {
        TxA txA;
        Object[] objArr;
        int iBitCount;
        TxA[] txAArr = this.A02;
        TxA txA2 = txAArr[i];
        int i2 = txA2.A01;
        if (i2 < txA2.A00) {
            return i;
        }
        Object[] objArr2 = txA2.A02;
        if (i2 >= objArr2.length) {
            return -1;
        }
        Object obj = objArr2[i2];
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        TVx tVx = (TVx) obj;
        if (i == 6) {
            txA = txAArr[7];
            objArr = tVx.A02;
            iBitCount = objArr.length;
        } else {
            txA = txAArr[i + 1];
            objArr = tVx.A02;
            iBitCount = Integer.bitCount(tVx.A00) * 2;
        }
        txA.A02 = objArr;
        txA.A00 = iBitCount;
        txA.A01 = 0;
        return A00(i + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() {
        TxA[] txAArr = this.A02;
        int i = this.A00;
        TxA txA = txAArr[i];
        if (txA.A01 < txA.A00) {
            return;
        }
        while (-1 < i) {
            int iA00 = A00(i);
            if (iA00 == -1) {
                TxA txA2 = txAArr[i];
                int i2 = txA2.A01;
                if (i2 < txA2.A02.length) {
                    txA2.A01 = i2 + 1;
                    iA00 = A00(i);
                    if (iA00 != -1) {
                    }
                }
            } else if (iA00 != -1) {
                this.A00 = iA00;
                return;
            }
            if (i > 0) {
                txAArr[i - 1].A01++;
            }
            TxA txA3 = txAArr[i];
            txA3.A02 = TVx.A04.A02;
            txA3.A00 = 0;
            txA3.A01 = 0;
            i--;
        }
        this.A01 = false;
    }

    public final Object A02() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        TxA txA = this.A02[this.A00];
        return txA.A02[txA.A01];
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
        A01();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        U02 u02;
        if (!(this instanceof U5S)) {
            throw AnonymousClass002.A0B();
        }
        U5S u5s = (U5S) this;
        if (!u5s.A02) {
            throw new IllegalStateException();
        }
        if (u5s.hasNext()) {
            Object objA02 = u5s.A02();
            u02 = u5s.A03;
            C07260Aa.A02(u02).remove(u5s.A01);
            U5S.A00(objA02, u5s, u02.A04, AnonymousClass001.A03(objA02), 0);
        } else {
            u02 = u5s.A03;
            C07260Aa.A02(u02).remove(u5s.A01);
        }
        u5s.A01 = null;
        u5s.A02 = false;
        u5s.A00 = u02.A00;
    }
}
