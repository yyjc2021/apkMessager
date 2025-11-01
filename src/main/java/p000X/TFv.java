package p000X;

/* loaded from: classes11.dex */
public final class TFv {
    public C59559TsO A00;
    public TSD A01;
    public TWD A02;
    public boolean A03;

    public static int A00(TFv tFv, int i, int i2, int i3) {
        boolean z = tFv.A03;
        C59559TsO c59559TsO = tFv.A00;
        boolean zA03 = z ? c59559TsO.A03(i2, i) : c59559TsO.A03(i, i2);
        int i4 = i3 << 1;
        return zA03 ? i4 | 1 : i4;
    }

    public TSD A01() throws SSZ {
        TSD tsdA00 = this.A01;
        if (tsdA00 == null) {
            int iA00 = 0;
            int iA002 = 0;
            for (int i = 0; i < 6; i++) {
                iA002 = A00(this, i, 8, iA002);
            }
            int iA003 = A00(this, 8, 7, A00(this, 8, 8, A00(this, 7, 8, iA002)));
            int i2 = 5;
            do {
                iA003 = A00(this, 8, i2, iA003);
                i2--;
            } while (i2 >= 0);
            int i3 = this.A00.A00;
            int i4 = i3 - 7;
            for (int i5 = i3 - 1; i5 >= i4; i5--) {
                iA00 = A00(this, 8, i5, iA00);
            }
            for (int i6 = i3 - 8; i6 < i3; i6++) {
                iA00 = A00(this, i6, 8, iA00);
            }
            tsdA00 = TSD.A00(iA003, iA00);
            if (tsdA00 == null) {
                tsdA00 = TSD.A00(iA003 ^ 21522, iA00 ^ 21522);
            }
            this.A01 = tsdA00;
            if (tsdA00 == null) {
                throw SSZ.A00();
            }
        }
        return tsdA00;
    }

    public TWD A02() throws SSZ {
        int i;
        TWD twd = this.A02;
        if (twd != null) {
            return twd;
        }
        int i2 = this.A00.A00;
        int i3 = (i2 - 17) / 4;
        if (i3 <= 6) {
            return TWD.A0B(i3);
        }
        int i4 = i2 - 11;
        int i5 = 5;
        int iA00 = 0;
        int i6 = 5;
        int iA002 = 0;
        do {
            i = i2 - 9;
            while (i >= i4) {
                iA002 = A00(this, i, i6, iA002);
                i--;
            }
            i6--;
        } while (i6 >= 0);
        TWD twdA0A = TWD.A0A(iA002);
        if (twdA0A == null || (twdA0A.A01 * 4) + 17 != i2) {
            do {
                for (int i7 = i; i7 >= i4; i7--) {
                    iA00 = A00(this, i5, i7, iA00);
                }
                i5--;
            } while (i5 >= 0);
            twdA0A = TWD.A0A(iA00);
            if (twdA0A == null || (twdA0A.A01 * 4) + 17 != i2) {
                throw SSZ.A00();
            }
        }
        this.A02 = twdA0A;
        return twdA0A;
    }
}
