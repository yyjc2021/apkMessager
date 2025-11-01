package p000X;

/* loaded from: classes11.dex */
public final class TNF {
    public static final TNF A09;
    public static final TNF A0A;
    public static final TNF A0B;
    public static final TNF A0C;
    public static final TNF A0D;
    public static final TNF A0E;
    public final int A00;
    public final int A01;
    public final THJ A02;
    public final THJ A03;
    public final int[] A04;
    public final int[] A05;
    public final int A06;
    public static final TNF A08 = new TNF(4201, 4096, 1);
    public static final TNF A07 = new TNF(1033, 1024, 1);

    static {
        TNF tnf = new TNF(67, 64, 1);
        A09 = tnf;
        A0B = new TNF(19, 16, 1);
        A0E = new TNF(285, 256, 0);
        TNF tnf2 = new TNF(301, 256, 1);
        A0C = tnf2;
        A0A = tnf2;
        A0D = tnf;
    }

    public TNF(int i, int i2, int i3) {
        this.A06 = i;
        this.A01 = i2;
        this.A00 = i3;
        int[] iArr = new int[i2];
        this.A04 = iArr;
        int[] iArr2 = new int[i2];
        this.A05 = iArr2;
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            iArr2[iArr[i6]] = i6;
        }
        this.A03 = new THJ(this, new int[]{0});
        this.A02 = new THJ(this, new int[]{1});
    }

    public int A00(int i) {
        if (i != 0) {
            return this.A04[(this.A01 - this.A05[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public int A01(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.A04;
        int[] iArr2 = this.A05;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.A01 - 1)];
    }

    public THJ A02(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.A03;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new THJ(this, iArr);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GF(0x");
        sb.append(Integer.toHexString(this.A06));
        sb.append(',');
        return AbstractC36440HSv.A0h(sb, this.A01);
    }
}
