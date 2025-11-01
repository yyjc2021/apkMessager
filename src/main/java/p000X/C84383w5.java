package p000X;

import java.util.Arrays;

/* renamed from: X.3w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84383w5 extends C84353w2 {
    public int A00;
    public C84363w3 A01;
    public C84403w7 A02;
    public C84343w1[] A03;
    public C84343w1[] A04;

    public static void A01(C84383w5 c84383w5, C84343w1 c84343w1) {
        C84343w1[] c84343w1Arr;
        int i = c84383w5.A00 + 1;
        C84343w1[] c84343w1Arr2 = c84383w5.A03;
        int length = c84343w1Arr2.length;
        if (i > length) {
            C84343w1[] c84343w1Arr3 = (C84343w1[]) Arrays.copyOf(c84343w1Arr2, length * 2);
            c84383w5.A03 = c84343w1Arr3;
            c84383w5.A04 = (C84343w1[]) Arrays.copyOf(c84343w1Arr3, c84343w1Arr3.length * 2);
        }
        C84343w1[] c84343w1Arr4 = c84383w5.A03;
        int i2 = c84383w5.A00;
        c84343w1Arr4[i2] = c84343w1;
        int i3 = i2 + 1;
        c84383w5.A00 = i3;
        if (i3 > 1 && c84343w1Arr4[i3 - 1].A01 > c84343w1.A01) {
            int i4 = 0;
            do {
                c84343w1Arr = c84383w5.A04;
                c84343w1Arr[i4] = c84343w1Arr4[i4];
                i4++;
            } while (i4 < i3);
            Arrays.sort(c84343w1Arr, 0, i3, new C4NA(c84383w5, 0));
            for (int i5 = 0; i5 < c84383w5.A00; i5++) {
                c84383w5.A03[i5] = c84383w5.A04[i5];
            }
        }
        c84343w1.A07 = true;
        c84343w1.A01(c84383w5);
    }

    public static void A02(C84383w5 c84383w5, C84343w1 c84343w1) {
        int i = 0;
        while (true) {
            int i2 = c84383w5.A00;
            if (i >= i2) {
                return;
            }
            C84343w1[] c84343w1Arr = c84383w5.A03;
            if (c84343w1Arr[i] != c84343w1) {
                i++;
            } else {
                while (true) {
                    int i3 = i2 - 1;
                    if (i >= i3) {
                        c84383w5.A00 = i3;
                        c84343w1.A07 = false;
                        return;
                    } else {
                        int i4 = i + 1;
                        c84343w1Arr[i] = c84343w1Arr[i4];
                        i = i4;
                    }
                }
            }
        }
    }

    @Override // p000X.C84353w2
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("");
        sbA0k.append(" goal -> (");
        sbA0k.append(super.A00);
        String strA0e = AnonymousClass001.A0e(") : ", sbA0k);
        for (int i = 0; i < this.A00; i++) {
            C84343w1 c84343w1 = this.A03[i];
            C84403w7 c84403w7 = this.A02;
            c84403w7.A01 = c84343w1;
            StringBuilder sbA0n = AnonymousClass001.A0n(strA0e);
            sbA0n.append(c84403w7);
            strA0e = AnonymousClass001.A0e(" ", sbA0n);
        }
        return strA0e;
    }
}
