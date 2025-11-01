package p000X;

import android.util.SparseArray;

/* renamed from: X.6Op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133396Op {
    public int A00;
    public final SparseArray A01;
    public final InterfaceC56100Rvq A02;

    public C133396Op(InterfaceC56100Rvq interfaceC56100Rvq) {
        this.A01 = new SparseArray();
        this.A02 = interfaceC56100Rvq;
        this.A00 = -1;
    }

    public Object A00(int i) {
        SparseArray sparseArray;
        int i2 = this.A00;
        if (i2 == -1) {
            i2 = 0;
            this.A00 = 0;
        }
        while (i2 > 0 && i < this.A01.keyAt(i2)) {
            i2 = this.A00 - 1;
            this.A00 = i2;
        }
        while (true) {
            int i3 = this.A00;
            sparseArray = this.A01;
            if (i3 >= sparseArray.size() - 1 || i < sparseArray.keyAt(i3 + 1)) {
                break;
            }
            this.A00++;
        }
        return sparseArray.valueAt(this.A00);
    }

    public C133396Op() {
        this(new C50939OhL(1));
    }
}
