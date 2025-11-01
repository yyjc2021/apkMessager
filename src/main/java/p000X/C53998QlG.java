package p000X;

/* renamed from: X.QlG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53998QlG {
    public int A00 = 0;
    public int A01;
    public int A02;
    public byte[] A03;

    public C53998QlG(byte[] bArr, int i, int i2) {
        this.A03 = bArr;
        this.A02 = i;
        this.A01 = i2;
        A01(this);
    }

    public static int A00(C53998QlG c53998QlG) {
        int i = 0;
        while (!c53998QlG.A06()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? c53998QlG.A03(i) : 0);
    }

    public static void A01(C53998QlG c53998QlG) {
        int i;
        int i2 = c53998QlG.A02;
        AbstractC116205dI.A06(i2 >= 0 && (i2 < (i = c53998QlG.A01) || (i2 == i && c53998QlG.A00 == 0)));
    }

    private boolean A02(int i) {
        if (2 > i || i >= this.A01) {
            return false;
        }
        byte[] bArr = this.A03;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    public int A03(int i) {
        int i2 = this.A00 + i;
        this.A00 = i2;
        int i3 = 0;
        while (true) {
            if (i2 <= 8) {
                break;
            }
            i2 -= 8;
            this.A00 = i2;
            byte[] bArr = this.A03;
            int i4 = this.A02;
            i3 |= (bArr[i4] & 255) << i2;
            if (!A02(i4 + 1)) {
                i = 1;
            }
            this.A02 = i4 + i;
        }
        byte[] bArr2 = this.A03;
        int i5 = this.A02;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.A00 = 0;
            this.A02 = i5 + (A02(i5 + 1) ? 2 : 1);
        }
        A01(this);
        return i6;
    }

    public void A04() {
        int i = this.A00 + 1;
        this.A00 = i;
        if (i == 8) {
            this.A00 = 0;
            int i2 = this.A02;
            this.A02 = i2 + (A02(i2 + 1) ? 2 : 1);
        }
        A01(this);
    }

    public void A05(int i) {
        int i2 = this.A02;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.A02 = i4;
        int i5 = this.A00 + (i - (i3 * 8));
        this.A00 = i5;
        if (i5 > 7) {
            i4++;
            this.A02 = i4;
            this.A00 = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > i4) {
                A01(this);
                return;
            } else if (A02(i2)) {
                i4++;
                this.A02 = i4;
                i2 += 2;
            }
        }
    }

    public boolean A06() {
        boolean zA1N = AnonymousClass001.A1N(this.A03[this.A02] & (128 >> this.A00));
        A04();
        return zA1N;
    }

    public boolean A07(int i) {
        int i2 = this.A02;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.A00 + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.A01) {
                break;
            }
            if (A02(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.A01;
        return i4 < i6 || (i4 == i6 && i5 == 0);
    }
}
