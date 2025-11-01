package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TN0 {
    public static final TLU A02 = new TLU();
    public final int[] A00;
    public final int[] A01;

    @NeverInline
    public TN0(int[] iArr) {
        C24750yX.A0G(iArr, 1);
        this.A01 = iArr;
        this.A00 = new int[12];
    }

    public final void A00(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.A01;
            if (i2 >= 5 || i < iArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        A01(i2, i);
    }

    public final void A01(int i, int i2) {
        int[] iArr = this.A00;
        AbstractC56224RyX.A1N(iArr, i);
        int i3 = i + 6;
        iArr[i3] = iArr[i3] + i2;
    }

    public final int[] A02() {
        return (int[]) this.A00.clone();
    }
}
