package p000X;

import android.util.SparseArray;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN6 {
    public SparseArray A00 = new SparseArray(1);
    public C53700QYb A01;

    public QN6() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(C53700QYb c53700QYb, int i, int i2) {
        QN6 qn6;
        int iA01 = AbstractC53895QiB.A01(C53700QYb.A00(c53700QYb), i);
        SparseArray sparseArray = this.A00;
        if (sparseArray == null || (qn6 = (QN6) sparseArray.get(iA01)) == null) {
            qn6 = new QN6();
            qn6.A00 = new SparseArray(1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00.put(AbstractC53895QiB.A01(C53700QYb.A00(c53700QYb), i), qn6);
        }
        if (i2 > i) {
            qn6.A00(c53700QYb, i + 1, i2);
        } else {
            qn6.A01 = c53700QYb;
        }
    }
}
