package p000X;

/* renamed from: X.4OL */
/* loaded from: classes3.dex */
public final class C4OL extends AbstractC92694Vo {
    public static int[] A00 = new int[2];

    public static void A00(int[] iArr, float f, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i2 - i;
        int i9 = i4 - i3;
        if (i5 != -1) {
            if (i5 != 0) {
                i7 = (int) ((i8 * f) + 0.5f);
                iArr[0] = i8;
                iArr[1] = i7;
                return;
            } else {
                i6 = (int) ((i9 * f) + 0.5f);
                iArr[0] = i6;
                iArr[1] = i9;
            }
        }
        i6 = (int) ((i9 * f) + 0.5f);
        i7 = (int) ((i8 / f) + 0.5f);
        if (i6 > i8) {
            if (i7 > i9) {
                return;
            }
            iArr[0] = i8;
            iArr[1] = i7;
            return;
        }
        iArr[0] = i6;
        iArr[1] = i9;
    }

    public void A0H() {
        this.A09 = false;
        C4Vn c4Vn = this.A04;
        c4Vn.A01();
        c4Vn.A0B = false;
        C4Vn c4Vn2 = this.A03;
        c4Vn2.A01();
        c4Vn2.A0B = false;
        this.A05.A0B = false;
    }

    public String toString() {
        return AbstractC10760Rg.A0Z("HorizontalRun ", this.A02.A0n);
    }
}
