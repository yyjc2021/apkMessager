package p000X;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class TH6 {
    public int A00;
    public int[] A01 = new int[10];

    public final int A00() {
        return this.A01[this.A00 - 1];
    }

    public final int A01() {
        return this.A01[this.A00 - 2];
    }

    public final int A02() {
        int[] iArr = this.A01;
        int i = this.A00 - 1;
        this.A00 = i;
        return iArr[i];
    }

    public final void A03() {
        this.A00 = 0;
    }

    public final void A04(int i) {
        int[] iArrCopyOf = this.A01;
        int i2 = this.A00;
        int length = iArrCopyOf.length;
        if (i2 >= length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, length * 2);
            C24750yX.A0C(iArrCopyOf);
            this.A01 = iArrCopyOf;
        }
        int i3 = this.A00;
        this.A00 = i3 + 1;
        iArrCopyOf[i3] = i;
    }
}
