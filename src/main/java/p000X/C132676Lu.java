package p000X;

import android.util.SparseBooleanArray;

/* renamed from: X.6Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132676Lu {
    public boolean A00;
    public final SparseBooleanArray A01 = new SparseBooleanArray();

    public C132696Lw A00() {
        boolean z = !this.A00;
        if (z) {
            this.A00 = true;
            return new C132696Lw(this.A01);
        }
        AbstractC116205dI.A06(z);
        throw C0RU.createAndThrow();
    }

    public void A01(int i) {
        boolean z = !this.A00;
        if (z) {
            this.A01.append(i, true);
        } else {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
    }

    public void A02(C132696Lw c132696Lw) {
        int i = 0;
        while (true) {
            SparseBooleanArray sparseBooleanArray = c132696Lw.A00;
            if (i >= sparseBooleanArray.size()) {
                return;
            }
            int size = sparseBooleanArray.size();
            if (i < 0 || i >= size) {
                AbstractC116205dI.A00(i, size);
            }
            A01(sparseBooleanArray.keyAt(i));
            i++;
        }
    }
}
