package p000X;

import android.util.SparseArray;

/* renamed from: X.GHp */
/* loaded from: classes7.dex */
public final class C34311GHp {
    public final SparseArray A00 = new SparseArray();

    public static C0SN A00(C34311GHp c34311GHp, int i) {
        SparseArray sparseArray = c34311GHp.A00;
        C0SN c0sn = (C0SN) sparseArray.get(i);
        if (c0sn != null) {
            return c0sn;
        }
        C0SN c0snA0A = AbstractC93744aC.A0A();
        sparseArray.put(i, c0snA0A);
        return c0snA0A;
    }
}
