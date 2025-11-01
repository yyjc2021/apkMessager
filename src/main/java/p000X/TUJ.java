package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Arrays;

/* loaded from: classes11.dex */
public abstract class TUJ {
    public static final int[][] A01;
    public static final int[][] A03;
    public static final int[][] A02 = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] A00 = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    static {
        int[][] iArr = new int[40][];
        System.arraycopy(new int[][]{new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 130, -1}, new int[]{6, 30, 56, 82, MinidumpReader.MODULE_FULL_SIZE, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, MapboxConstants.ANIMATION_DURATION_SHORT}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}}, C18O.A1X(new int[][]{new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}}, iArr) ? 1 : 0, iArr, 27, 13);
        A01 = iArr;
        A03 = new int[][]{new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(C59560TsP c59560TsP, TWD twd, C57257Sjp c57257Sjp, int i) throws C56847SYm {
        int i2;
        int i3;
        int i4;
        int i5;
        for (byte[] bArr : c57257Sjp.A02) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = A02[0].length;
        A02(c57257Sjp, 0, 0);
        int i6 = c57257Sjp.A01;
        int i7 = i6 - length;
        A02(c57257Sjp, i7, 0);
        A02(c57257Sjp, 0, i7);
        A01(c57257Sjp, 0, 7);
        int i8 = i6 - 8;
        A01(c57257Sjp, i8, 7);
        A01(c57257Sjp, 0, i8);
        A03(c57257Sjp, 7, 0);
        int i9 = c57257Sjp.A00;
        int i10 = i9 - 7;
        A03(c57257Sjp, i10 - 1, 0);
        A03(c57257Sjp, 7, i10);
        byte[][] bArr2 = c57257Sjp.A02;
        byte[] bArr3 = bArr2[i9 - 8];
        if (bArr3[8] == 0) {
            throw new C56847SYm();
        }
        bArr3[8] = 1;
        int i11 = twd.A01;
        if (i11 >= 2) {
            int[] iArr = A01[i11 - 1];
            for (int i12 : iArr) {
                if (i12 >= 0) {
                    for (int i13 : iArr) {
                        if (i13 >= 0 && bArr2[i12][i13] == -1) {
                            int i14 = i13 - 2;
                            int i15 = i12 - 2;
                            for (int i16 = 0; i16 < 5; i16++) {
                                int[] iArr2 = A00[i16];
                                int i17 = 0;
                                do {
                                    bArr2[i15 + i16][i14 + i17] = (byte) iArr2[i17];
                                    i17++;
                                } while (i17 < 5);
                            }
                        }
                    }
                }
            }
        }
        for (int i18 = 8; i18 < i6 - 8; i18++) {
            int i19 = (i18 + 1) % 2;
            byte[] bArr4 = bArr2[6];
            if (bArr4[i18] == -1) {
                bArr4[i18] = (byte) i19;
            }
            if (bArr2[i18][6] == -1) {
                bArr2[i18][6] = (byte) i19;
            }
        }
        C59560TsP c59560TsP2 = new C59560TsP();
        if (i < 0) {
            throw new C56847SYm("Invalid mask pattern");
        }
        c59560TsP2.A01(i, 5);
        int iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(1335);
        int iNumberOfLeadingZeros2 = i << (iNumberOfLeadingZeros - 1);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= iNumberOfLeadingZeros) {
            iNumberOfLeadingZeros2 ^= 1335 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - iNumberOfLeadingZeros);
        }
        c59560TsP2.A01(iNumberOfLeadingZeros2, 10);
        C59560TsP c59560TsP3 = new C59560TsP();
        c59560TsP3.A01(21522, 15);
        int i20 = c59560TsP2.A00;
        if (i20 != c59560TsP3.A00) {
            throw AnonymousClass001.A0L("Sizes don't match");
        }
        int i21 = 0;
        while (true) {
            int[] iArr3 = c59560TsP2.A01;
            if (i21 >= iArr3.length) {
                break;
            }
            iArr3[i21] = iArr3[i21] ^ c59560TsP3.A01[i21];
            i21++;
        }
        if (i20 != 15) {
            throw new C56847SYm(AbstractC10760Rg.A0V("should not happen but we got: ", i20));
        }
        int i22 = 0;
        do {
            boolean zA03 = c59560TsP2.A03(14 - i22);
            int[] iArr4 = A03[i22];
            int i23 = iArr4[0];
            int i24 = iArr4[1];
            byte[][] bArr5 = c57257Sjp.A02;
            byte[] bArr6 = bArr5[i24];
            byte b = zA03 ? (byte) 1 : (byte) 0;
            bArr6[i23] = b;
            if (i22 < 8) {
                bArr5[8][(c57257Sjp.A01 - i22) - 1] = b;
            } else {
                bArr5[(c57257Sjp.A00 - 7) + (i22 - 8)][8] = b;
            }
            i22++;
        } while (i22 < i20);
        if (i11 >= 7) {
            C59560TsP c59560TsP4 = new C59560TsP();
            c59560TsP4.A01(i11, 6);
            int iNumberOfLeadingZeros3 = 32 - Integer.numberOfLeadingZeros(7973);
            int iNumberOfLeadingZeros4 = i11 << (iNumberOfLeadingZeros3 - 1);
            while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros4) >= iNumberOfLeadingZeros3) {
                iNumberOfLeadingZeros4 ^= 7973 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros4)) - iNumberOfLeadingZeros3);
            }
            c59560TsP4.A01(iNumberOfLeadingZeros4, 12);
            int i25 = c59560TsP4.A00;
            if (i25 != 18) {
                throw new C56847SYm(AbstractC10760Rg.A0V("should not happen but we got: ", i25));
            }
            int i26 = 17;
            int i27 = 0;
            do {
                int i28 = 0;
                do {
                    boolean zA032 = c59560TsP4.A03(i26);
                    i26--;
                    int i29 = (c57257Sjp.A00 - 11) + i28;
                    byte[][] bArr7 = c57257Sjp.A02;
                    byte[] bArr8 = bArr7[i29];
                    byte b2 = zA032 ? (byte) 1 : (byte) 0;
                    bArr8[i27] = b2;
                    bArr7[i27][i29] = b2;
                    i28++;
                } while (i28 < 3);
                i27++;
            } while (i27 < 6);
        }
        int i30 = c57257Sjp.A01 - 1;
        int i31 = c57257Sjp.A00;
        int i32 = i31 - 1;
        int i33 = 0;
        int i34 = -1;
        while (i30 > 0) {
            if (i30 == 6) {
                i30 = 5;
            }
            while (i32 >= 0 && i32 < i31) {
                int i35 = 0;
                do {
                    int i36 = i30 - i35;
                    byte[][] bArr9 = c57257Sjp.A02;
                    if (bArr9[i32][i36] == -1) {
                        if (i33 < c59560TsP.A00) {
                            boolean zA033 = c59560TsP.A03(i33);
                            i33++;
                            i2 = zA033;
                        } else {
                            i2 = 0;
                        }
                        int i37 = i36;
                        int i38 = i32;
                        switch (i) {
                            case 0:
                                i38 += i37;
                                i3 = i38 & 1;
                                break;
                            case 1:
                                i3 = i38 & 1;
                                break;
                            case 2:
                                i3 = i36 % 3;
                                break;
                            case 3:
                                i3 = (i32 + i36) % 3;
                                break;
                            case 4:
                                i38 = i32 / 2;
                                i37 = i36 / 3;
                                i38 += i37;
                                i3 = i38 & 1;
                                break;
                            case 5:
                                int i39 = i32 * i36;
                                i3 = (i39 & 1) + (i39 % 3);
                                break;
                            case 6:
                                int i40 = i32 * i36;
                                i4 = i40 & 1;
                                i5 = i40 % 3;
                                i3 = (i4 + i5) & 1;
                                break;
                            default:
                                i4 = (i32 * i36) % 3;
                                i5 = (i32 + i36) & 1;
                                i3 = (i4 + i5) & 1;
                                break;
                        }
                        if (i3 == 0) {
                            i2 = ~i2;
                        }
                        bArr9[i32][i36] = (byte) i2;
                    }
                    i35++;
                } while (i35 < 2);
                i32 += i34;
            }
            i34 = -i34;
            i32 += i34;
            i30 -= 2;
        }
        int i41 = c59560TsP.A00;
        if (i33 == i41) {
            return;
        }
        StringBuilder sb = new StringBuilder("Not all bits consumed: ");
        sb.append(i33);
        sb.append('/');
        throw new C56847SYm(AbstractC93734aB.A1A(sb, i41));
    }

    public static void A01(C57257Sjp c57257Sjp, int i, int i2) throws C56847SYm {
        int i3 = 0;
        do {
            byte[] bArr = c57257Sjp.A02[i2];
            if (bArr[i + i3] != -1) {
                throw new C56847SYm();
            }
            bArr[i + i3] = 0;
            i3++;
        } while (i3 < 8);
    }

    public static void A02(C57257Sjp c57257Sjp, int i, int i2) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = A02[i3];
            int i4 = 0;
            do {
                int i5 = iArr[i4];
                c57257Sjp.A02[i2 + i3][i + i4] = (byte) i5;
                i4++;
            } while (i4 < 7);
        }
    }

    public static void A03(C57257Sjp c57257Sjp, int i, int i2) throws C56847SYm {
        int i3 = 0;
        do {
            byte[][] bArr = c57257Sjp.A02;
            if (bArr[i2 + i3][i] != -1) {
                throw new C56847SYm();
            }
            bArr[i2 + i3][i] = 0;
            i3++;
        } while (i3 < 7);
    }
}
