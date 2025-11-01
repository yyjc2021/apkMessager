package p000X;

import android.util.SparseIntArray;

/* renamed from: X.4NQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NQ {
    public final SparseIntArray A01 = new SparseIntArray();
    public final SparseIntArray A00 = new SparseIntArray();

    public abstract int A00(int i);

    public int A01(int i, int i2) {
        int iA00 = A00(i);
        if (iA00 != i2) {
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int iA002 = A00(i4);
                i3 += iA002;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = iA002;
                }
            }
            if (iA00 + i3 <= i2) {
                return i3;
            }
        }
        return 0;
    }
}
