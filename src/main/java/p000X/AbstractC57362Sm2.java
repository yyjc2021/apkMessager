package p000X;

/* renamed from: X.Sm2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57362Sm2 {
    public static final int A00(C59779TxW c59779TxW, int i) {
        int i2 = c59779TxW.A00 - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = c59779TxW.A01;
            int i5 = ((Sfz) objArr[i4]).A01;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((Sfz) objArr[i3]).A01) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }
}
