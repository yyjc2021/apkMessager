package p000X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* renamed from: X.6NM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NM {
    public final C132696Lw A00;
    public final SparseArray A01;

    public C6NM(SparseArray sparseArray, C132696Lw c132696Lw) {
        this.A00 = c132696Lw;
        SparseBooleanArray sparseBooleanArray = c132696Lw.A00;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int size = sparseBooleanArray.size();
            if (i < 0 || i >= size) {
                AbstractC116205dI.A00(i, size);
            }
            int iKeyAt = sparseBooleanArray.keyAt(i);
            Object obj = sparseArray.get(iKeyAt);
            if (obj == null) {
                AbstractC116205dI.A01(obj);
                throw C0RU.createAndThrow();
            }
            sparseArray2.append(iKeyAt, obj);
        }
        this.A01 = sparseArray2;
    }

    public C6NK A00(int i) {
        Object obj = this.A01.get(i);
        if (obj != null) {
            return (C6NK) obj;
        }
        AbstractC116205dI.A01(obj);
        throw C0RU.createAndThrow();
    }
}
