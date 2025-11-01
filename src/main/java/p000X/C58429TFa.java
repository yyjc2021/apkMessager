package p000X;

import java.util.Arrays;

/* renamed from: X.TFa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58429TFa {
    public int A00;
    public int[] A01;

    public static final void A00(C58429TFa c58429TFa, int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = c58429TFa.A01;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    AbstractC56224RyX.A1O(iArr, i3, i4);
                    AbstractC56224RyX.A1O(iArr, i3 + 1, i4 + 1);
                    AbstractC56224RyX.A1O(iArr, i3 + 2, i4 + 2);
                }
            }
            int i7 = i3 + 3;
            int[] iArr2 = c58429TFa.A01;
            AbstractC56224RyX.A1O(iArr2, i7, i2);
            AbstractC56224RyX.A1O(iArr2, i7 + 1, i2 + 1);
            AbstractC56224RyX.A1O(iArr2, i7 + 2, i2 + 2);
            A00(c58429TFa, i, i7 - 3);
            A00(c58429TFa, i7 + 3, i2);
        }
    }

    public final void A01(int i, int i2, int i3) {
        int i4 = this.A00;
        int[] iArrCopyOf = this.A01;
        int i5 = i4 + 3;
        int length = iArrCopyOf.length;
        if (i5 >= length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, length * 2);
            C24750yX.A0C(iArrCopyOf);
            this.A01 = iArrCopyOf;
        }
        iArrCopyOf[i4] = i + i3;
        iArrCopyOf[i4 + 1] = i2 + i3;
        iArrCopyOf[i4 + 2] = i3;
        this.A00 = i4 + 3;
    }

    public final void A02(int i, int i2, int i3, int i4) {
        int i5 = this.A00;
        int[] iArrCopyOf = this.A01;
        int i6 = i5 + 4;
        int length = iArrCopyOf.length;
        if (i6 >= length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, length * 2);
            C24750yX.A0C(iArrCopyOf);
            this.A01 = iArrCopyOf;
        }
        iArrCopyOf[i5] = i;
        iArrCopyOf[i5 + 1] = i2;
        iArrCopyOf[i5 + 2] = i3;
        iArrCopyOf[i5 + 3] = i4;
        this.A00 = i5 + 4;
    }
}
