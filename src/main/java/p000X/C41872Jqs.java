package p000X;

/* renamed from: X.Jqs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41872Jqs {
    public final C0AF A00 = new C0AF();

    public static void A00(C41872Jqs c41872Jqs, int i, int i2) {
        int i3 = (i2 + i) - 1;
        C0AF c0af = c41872Jqs.A00;
        if (c0af.A00() == 0 || (c41872Jqs.A02() + c0af.A00()) - 1 < i - 1 || i3 < c41872Jqs.A02()) {
            return;
        }
        for (int i4 = i; i4 <= i3; i4++) {
            Object objA00 = AbstractC07690Bw.A00(c0af, i4);
            int i5 = i4 - 1;
            if (objA00 == null) {
                c0af.A07(i5);
            } else {
                if (i5 >= 0) {
                    c0af.A08(i4 - 1, objA00);
                }
                c0af.A07(i4);
            }
        }
        int i6 = i3 - 1;
        while (true) {
            i6++;
            if (i6 >= i) {
                return;
            } else {
                c0af.A07(i6);
            }
        }
    }

    public static void A01(C41872Jqs c41872Jqs, int i, int i2) {
        int i3 = (i2 + i) - 1;
        C0AF c0af = c41872Jqs.A00;
        if (c0af.A00() == 0 || (c41872Jqs.A02() + c0af.A00()) - 1 < i || i3 + 1 < c41872Jqs.A02()) {
            return;
        }
        for (int i4 = i3; i4 >= i; i4--) {
            int i5 = i4 + 1;
            if (AbstractC07690Bw.A00(c0af, i4) == null) {
                c0af.A07(i5);
            } else {
                c0af.A08(i5, AbstractC07690Bw.A00(c0af, i4));
                c0af.A07(i4);
            }
        }
        int i6 = i + 1;
        while (true) {
            i6--;
            if (i6 <= i3) {
                return;
            } else {
                c0af.A07(i6);
            }
        }
    }

    public int A02() {
        C0AF c0af = this.A00;
        if (c0af.A00() == 0) {
            return -1;
        }
        return c0af.A02(0);
    }
}
