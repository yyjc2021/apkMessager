package p000X;

/* loaded from: classes11.dex */
public final class TSD {
    public static final int[][] A02;
    public final byte A00;
    public final Integer A01;

    static {
        int[][] iArr = new int[32][];
        ECH.A1X(new int[][]{new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}}, C18O.A1X(new int[][]{new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}}, iArr) ? 1 : 0, iArr);
        A02 = iArr;
    }

    public TSD(int i) {
        int i2 = (i >> 3) & 3;
        if (i2 >= 0) {
            Integer[] numArr = TKF.A00;
            if (i2 < 4) {
                this.A01 = numArr[i2];
                this.A00 = (byte) (i & 7);
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public static TSD A00(int i, int i2) {
        int iBitCount;
        int[][] iArr = A02;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = 0;
        do {
            int[] iArr2 = iArr[i4];
            int i6 = iArr2[0];
            if (i6 == i || i6 == i2) {
                return new TSD(iArr2[1]);
            }
            int iBitCount2 = Integer.bitCount(i ^ i6);
            if (iBitCount2 < i3) {
                i5 = iArr2[1];
                i3 = iBitCount2;
            }
            if (i != i2 && (iBitCount = Integer.bitCount(i2 ^ i6)) < i3) {
                i5 = iArr2[1];
                i3 = iBitCount;
            }
            i4++;
        } while (i4 < 32);
        if (i3 <= 3) {
            return new TSD(i5);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TSD)) {
            return false;
        }
        TSD tsd = (TSD) obj;
        return this.A01 == tsd.A01 && this.A00 == tsd.A00;
    }

    public int hashCode() {
        return (this.A01.intValue() << 3) | this.A00;
    }
}
