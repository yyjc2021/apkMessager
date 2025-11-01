package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes11.dex */
public final class TWD {
    public static final TWD[] A04;
    public static final int[] A05 = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public final int A00;
    public final int A01;
    public final int[] A02;
    public final TCI[] A03;

    static {
        TWD[] twdArr = new TWD[40];
        System.arraycopy(new TWD[]{A0C(new int[0], new TCI[]{A09(A0D(1, 19), 7), A09(A0D(1, 16), 10), A09(A0D(1, 13), 13), A09(A0D(1, 9), 17)}, 1), A0C(new int[]{6, 18}, new TCI[]{A03(1, 34, 10), A03(1, 28, 16), A09(A0D(1, 22), 22), A03(1, 16, 28)}, 2), A0C(new int[]{6, 22}, new TCI[]{A09(A0D(1, 55), 15), A09(A0D(1, 44), 26), A09(A0D(2, 17), 18), A03(2, 13, 22)}, 3), A0C(new int[]{6, 26}, new TCI[]{A09(A0D(1, 80), 20), A09(A0D(2, 32), 18), A03(2, 24, 26), A03(4, 9, 16)}, 4), A0C(new int[]{6, 30}, new TCI[]{A03(1, MinidumpReader.MODULE_FULL_SIZE, 26), A03(2, 43, 24), A09(A0E(A00(2), 2, 16), 18), A04(A02(2, 11), 2, 12)}, 5), A0C(new int[]{6, 34}, new TCI[]{A09(A0D(2, 68), 18), A03(4, 27, 16), A03(4, 19, 24), A09(A0D(4, 15), 28)}, 6), A0C(new int[]{6, 22, 38}, new TCI[]{A09(A0D(2, 78), 20), A09(A0D(4, 31), 18), A08(A02(2, 14), 4, 15, 18), A05(A02(4, 13), 1, 14)}, 7), A0C(new int[]{6, 24, 42}, new TCI[]{A03(2, 97, 24), A09(A0E(A02(2, 38), 2, 39), 22), A08(A02(4, 18), 2, 19, 22), A05(A02(4, 14), 2, 15)}, 8), A0C(new int[]{6, 26, 46}, new TCI[]{A09(A0D(2, 116), 30), A04(A02(3, 36), 2, 37), A09(A0E(A02(4, 16), 4, 17), 20), A08(A02(4, 12), 4, 13, 24)}, 9), A0C(new int[]{6, 28, 50}, new TCI[]{A09(A0E(A02(2, 68), 2, 69), 18), A05(A02(4, 43), 1, 44), A08(A02(6, 19), 2, 20, 24), A06(A00(6), 2, 16)}, 10), A0C(new int[]{6, 30, 54}, new TCI[]{A09(A0D(4, 81), 20), A08(A02(1, 50), 4, 51, 30), A06(A02(4, 22), 4, 23), A08(A02(3, 12), 8, 13, 24)}, 11), A0C(new int[]{6, 32, 58}, new TCI[]{A08(A02(2, 92), 2, 93, 24), A04(A02(6, 36), 2, 37), A05(A02(4, 20), 6, 21), A06(A02(7, 14), 4, 15)}, 12), A0C(new int[]{6, 34, 62}, new TCI[]{A09(A0D(4, 107), 26), A04(A02(8, 37), 1, 38), A08(A02(8, 20), 4, 21, 24), A04(A02(12, 11), 4, 12)}, 13), A0C(new int[]{6, 26, 46, 66}, new TCI[]{A08(A02(3, 115), 1, 116, 30), A08(A02(4, 40), 5, 41, 24), A09(A0E(A02(11, 16), 5, 17), 20), A08(A02(11, 12), 5, 13, 24)}, 14), A0C(new int[]{6, 26, 48, 70}, new TCI[]{A04(A02(5, 87), 1, 88), A08(A02(5, 41), 5, 42, 24), A07(A02(5, 24), 7, 25), A08(A02(11, 12), 7, 13, 24)}, 15), A0C(new int[]{6, 26, 50, 74}, new TCI[]{A08(A02(5, 98), 1, 99, 24), A06(A02(7, 45), 3, 46), A08(A02(15, 19), 2, 20, 24), A07(A02(3, 15), 13, 16)}, 16), A0C(new int[]{6, 30, 54, 78}, new TCI[]{A09(A0E(A02(1, 107), 5, MinidumpReader.MODULE_FULL_SIZE), 28), A08(A02(10, 46), 1, 47, 28), A08(A02(1, 22), 15, 23, 28), A08(A02(2, 14), 17, 15, 28)}, 17), A0C(new int[]{6, 30, 56, 82}, new TCI[]{A07(A02(5, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), 1, 121), A05(A02(9, 43), 4, 44), A09(A0E(A02(17, 22), 1, 23), 28), A08(A02(2, 14), 19, 15, 28)}, 18), A0C(new int[]{6, 30, 58, 86}, new TCI[]{A06(A02(3, 113), 4, 114), A09(A0E(A02(3, 44), 11, 45), 26), A08(A02(17, 21), 4, 22, 26), A08(A02(9, 13), 16, 14, 26)}, 19), A0C(new int[]{6, 34, 62, 90}, new TCI[]{A06(A02(3, 107), 5, MinidumpReader.MODULE_FULL_SIZE), A05(A02(3, 41), 13, 42), A07(A01(15), 5, 25), A09(A0E(new TCH(15, 15), 10, 16), 28)}, 20), A0C(new int[]{6, 28, 50, 72, 94}, new TCI[]{A08(A02(4, 116), 4, 117, 28), A09(A0D(17, 42), 26), A06(A02(17, 22), 6, 23), A07(A02(19, 16), 6, 17)}, 21), A0C(new int[]{6, 26, 50, 74, 98}, new TCI[]{A09(A0E(A02(2, 111), 7, 112), 28), A03(17, 46, 28), A07(A01(7), 16, 25), A09(A0D(34, 13), 24)}, 22), A0C(new int[]{6, 30, 54, 78, 102}, new TCI[]{A07(A02(4, 121), 5, 122), A06(A02(4, 47), 14, 48), A09(A0E(A01(11), 14, 25), 30), A08(A00(16), 14, 16, 30)}, 23), A0C(new int[]{6, 28, 54, 80, 106}, new TCI[]{A07(A02(6, 117), 4, 118), A06(A02(6, 45), 14, 46), A09(A0E(A01(11), 16, 25), 30), A08(A02(30, 16), 2, 17, 30)}, 24), A0C(new int[]{6, 32, 58, 84, 110}, new TCI[]{A05(A02(8, 106), 4, 107), A06(A02(8, 47), 13, 48), A09(A0E(A02(7, 24), 22, 25), 30), A08(A00(22), 13, 16, 30)}, 25), A0C(new int[]{6, 30, 58, 86, 114}, new TCI[]{A09(A0E(A02(10, 114), 2, 115), 28), A08(A02(19, 46), 4, 47, 28), A08(A02(28, 22), 6, 23, 28), A09(A0E(A02(33, 16), 4, 17), 30)}, 26), A0C(new int[]{6, 34, 62, 90, 118}, new TCI[]{A08(A02(8, 122), 4, 123, 30), A06(A02(22, 45), 3, 46), A09(A0E(A02(8, 23), 26, 24), 30), A08(A00(12), 28, 16, 30)}, 27)}, 0, twdArr, 0, 27);
        System.arraycopy(new TWD[]{A0C(new int[]{6, 26, 50, 74, 98, 122}, new TCI[]{A07(A02(3, 117), 10, 118), A08(A02(3, 45), 23, 46, 28), A09(A0E(A01(4), 31, 25), 30), A08(A00(11), 31, 16, 30)}, 28), A0C(new int[]{6, 30, 54, 78, 102, 126}, new TCI[]{A08(A02(7, 116), 7, 117, 30), A08(A02(21, 45), 7, 46, 28), A08(A02(1, 23), 37, 24, 30), A08(A00(19), 26, 16, 30)}, 29), A0C(new int[]{6, 26, 52, 78, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 130}, new TCI[]{A08(A02(5, 115), 10, 116, 30), A08(A02(19, 47), 10, 48, 28), A09(new TCH[]{A01(15), new TCH(25, 25)}, 30), A08(A02(23, 15), 25, 16, 30)}, 30), A0C(new int[]{6, 30, 56, 82, MinidumpReader.MODULE_FULL_SIZE, 134}, new TCI[]{A08(A02(13, 115), 3, 116, 30), A06(A02(2, 46), 29, 47), A08(A01(42), 1, 25, 30), A08(A00(23), 28, 16, 30)}, 31), A0C(new int[]{6, 34, 60, 86, 112, 138}, new TCI[]{A03(17, 115, 30), A06(A02(10, 46), 23, 47), A08(A01(10), 35, 25, 30), A08(A00(19), 35, 16, 30)}, 32), A0C(new int[]{6, 30, 58, 86, 114, 142}, new TCI[]{A08(A02(17, 115), 1, 116, 30), A06(A02(14, 46), 21, 47), A08(A01(29), 19, 25, 30), A08(A00(11), 46, 16, 30)}, 33), A0C(new int[]{6, 34, 62, 90, 118, 146}, new TCI[]{A08(A02(13, 115), 6, 116, 30), A06(A02(14, 46), 23, 47), A08(A01(44), 7, 25, 30), A08(A02(59, 16), 1, 17, 30)}, 34), A0C(new int[]{6, 30, 54, 78, 102, 126, MapboxConstants.ANIMATION_DURATION_SHORT}, new TCI[]{A08(A02(12, 121), 7, 122, 30), A06(A02(12, 47), 26, 48), A08(A01(39), 14, 25, 30), A08(A00(22), 41, 16, 30)}, 35), A0C(new int[]{6, 24, 50, 76, 102, 128, 154}, new TCI[]{A08(A02(6, 121), 14, 122, 30), A06(A02(6, 47), 34, 48), A08(A02(46, 24), 10, 25, 30), A08(A00(2), 64, 16, 30)}, 36), A0C(new int[]{6, 28, 54, 80, 106, 132, 158}, new TCI[]{A08(A02(17, 122), 4, 123, 30), A06(A02(29, 46), 14, 47), A08(A02(49, 24), 10, 25, 30), A08(A00(24), 46, 16, 30)}, 37), A0C(new int[]{6, 32, 58, 84, 110, 136, 162}, new TCI[]{A08(A02(4, 122), 18, 123, 30), A06(A02(13, 46), 32, 47), A08(A01(48), 14, 25, 30), A08(A00(42), 32, 16, 30)}, 38), A0C(new int[]{6, 26, 54, 82, 110, 138, 166}, new TCI[]{A08(A02(20, 117), 4, 118, 30), A06(A02(40, 47), 7, 48), A08(A01(43), 22, 25, 30), A08(A00(10), 67, 16, 30)}, 39), A0C(new int[]{6, 30, 58, 86, 114, 142, 170}, new TCI[]{A08(A02(19, 118), 6, 119, 30), A06(A02(18, 47), 31, 48), A08(A01(34), 34, 25, 30), A08(A00(20), 61, 16, 30)}, 40)}, 0, twdArr, 27, 13);
        A04 = twdArr;
    }

    public TWD(int[] iArr, TCI[] tciArr, int i) {
        this.A01 = i;
        this.A02 = iArr;
        this.A03 = tciArr;
        TCI tci = tciArr[0];
        int i2 = tci.A00;
        int i3 = 0;
        for (TCH tch : tci.A01) {
            i3 += tch.A00 * (tch.A01 + i2);
        }
        this.A00 = i3;
    }

    public static TCH A00(int i) {
        return new TCH(i, 15);
    }

    public static TCH A01(int i) {
        return new TCH(i, 24);
    }

    public static TCH A02(int i, int i2) {
        return new TCH(i, i2);
    }

    public static TCI A03(int i, int i2, int i3) {
        return new TCI(new TCH[]{new TCH(i, i2)}, i3);
    }

    public static TCI A04(TCH tch, int i, int i2) {
        return new TCI(new TCH[]{tch, new TCH(i, i2)}, 22);
    }

    public static TCI A05(TCH tch, int i, int i2) {
        return new TCI(new TCH[]{tch, new TCH(i, i2)}, 26);
    }

    public static TCI A06(TCH tch, int i, int i2) {
        return new TCI(new TCH[]{tch, new TCH(i, i2)}, 28);
    }

    public static TCI A07(TCH tch, int i, int i2) {
        return new TCI(new TCH[]{tch, new TCH(i, i2)}, 30);
    }

    public static TCI A08(TCH tch, int i, int i2, int i3) {
        return new TCI(new TCH[]{tch, new TCH(i, i2)}, i3);
    }

    public static TCI A09(TCH[] tchArr, int i) {
        return new TCI(tchArr, i);
    }

    public static TWD A0A(int i) {
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = A05;
            if (i3 < 34) {
                int i5 = iArr[i3];
                if (i5 == i) {
                    i4 = i3 + 7;
                    break;
                }
                int iBitCount = Integer.bitCount(i5 ^ i);
                if (iBitCount < i2) {
                    i4 = i3 + 7;
                    i2 = iBitCount;
                }
                i3++;
            } else if (i2 > 3) {
                return null;
            }
        }
        return A0B(i4);
    }

    public static TWD A0B(int i) {
        if (i <= 0 || i > 40) {
            throw new IllegalArgumentException();
        }
        return A04[i - 1];
    }

    public static TWD A0C(int[] iArr, TCI[] tciArr, int i) {
        return new TWD(iArr, tciArr, i);
    }

    public static TCH[] A0D(int i, int i2) {
        return new TCH[]{new TCH(i, i2)};
    }

    public static TCH[] A0E(TCH tch, int i, int i2) {
        return new TCH[]{tch, new TCH(i, i2)};
    }

    public String toString() {
        return String.valueOf(this.A01);
    }
}
