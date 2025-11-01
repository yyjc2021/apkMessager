package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qnd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54069Qnd {
    public static final byte[] A01 = {0, 0, 0, 1};
    public static final float[] A02 = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object A03 = AnonymousClass001.A0S();
    public static int[] A00 = new int[10];

    public static int A00(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        if (AbstractC57752iI.A00(str, "video/avc")) {
            return 1;
        }
        return (AbstractC57752iI.A00(str, "video/hevc") || AbstractC116985ea.A0B(c132756Mc.A0W, "video/hevc")) ? 2 : 0;
    }

    public static int A01(byte[] bArr, int i) {
        int i2;
        synchronized (A03) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                        break;
                    }
                    i3++;
                }
                if (i3 < i) {
                    int[] iArrCopyOf = A00;
                    int length = iArrCopyOf.length;
                    if (length <= i4) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, length * 2);
                        A00 = iArrCopyOf;
                    }
                    iArrCopyOf[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = A00[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A02(byte[] bArr, boolean[] zArr, int i, int i2) {
        int i3;
        boolean z;
        boolean z2;
        int i4 = i2 - i;
        AbstractC116205dI.A06(C18O.A1S(i4));
        if (i4 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zArr[0] = false;
            zArr[1] = false;
            zArr[2] = false;
            return i - 3;
        }
        if (i4 <= 1) {
            i3 = i2 - 1;
            i += 2;
            while (i < i3) {
                byte b = bArr[i];
                if ((b & 254) == 0) {
                    if (bArr[i - 2] != 0 || bArr[i - 1] != 0 || b != 1) {
                        i -= 2;
                    }
                }
                i += 3;
            }
            if (i4 <= 2) {
                if (bArr[i2 - 3] == 0) {
                    if (bArr[i2 - 2] == 0) {
                        z = true;
                        if (bArr[i3] != 1) {
                        }
                    }
                }
                z = false;
            } else {
                if (i4 == 2) {
                    if (zArr[2]) {
                    }
                } else if (zArr[1]) {
                }
                z = false;
            }
            zArr[0] = z;
            if (i4 > 1 ? zArr[2] : bArr[i2 - 2] == 0) {
                z2 = true;
                if (bArr[i3] != 0) {
                }
            }
            zArr[1] = z2;
            zArr[2] = bArr[i3] == 0;
            return i2;
        }
        if (!zArr[1] || bArr[i] != 1) {
            if (i4 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
                zArr[0] = false;
                zArr[1] = false;
                zArr[2] = false;
                return i - 1;
            }
            i3 = i2 - 1;
            i += 2;
            while (i < i3) {
            }
            if (i4 <= 2) {
            }
            zArr[0] = z;
            z2 = i4 > 1 ? false : false;
            zArr[1] = z2;
            zArr[2] = bArr[i3] == 0;
            return i2;
        }
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        return i - 2;
    }

    public static C52559PpS A03(C53998QlG c53998QlG) {
        c53998QlG.A04();
        int iA03 = c53998QlG.A03(6);
        int iA032 = c53998QlG.A03(6);
        int iA033 = c53998QlG.A03(3) - 1;
        C52559PpS c52559PpS = new C52559PpS();
        c52559PpS.A01 = iA03;
        c52559PpS.A00 = iA032;
        c52559PpS.A02 = iA033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52559PpS;
    }

    public static C52672PrQ A04(C52672PrQ c52672PrQ, C53998QlG c53998QlG, int i, boolean z) {
        int iA03;
        boolean zA06;
        int iA032;
        int i2;
        int[] iArr = new int[6];
        if (z) {
            iA03 = c53998QlG.A03(2);
            zA06 = c53998QlG.A06();
            iA032 = c53998QlG.A03(5);
            int i3 = 0;
            i2 = 0;
            do {
                if (c53998QlG.A06()) {
                    i2 |= 1 << i3;
                }
                i3++;
            } while (i3 < 32);
            int i4 = 0;
            do {
                iArr[i4] = c53998QlG.A03(8);
                i4++;
            } while (i4 < 6);
        } else if (c52672PrQ != null) {
            iA03 = c52672PrQ.A03;
            zA06 = c52672PrQ.A04;
            iA032 = c52672PrQ.A02;
            i2 = c52672PrQ.A01;
            iArr = c52672PrQ.A05;
        } else {
            iA03 = 0;
            zA06 = false;
            iA032 = 0;
            i2 = 0;
        }
        int iA033 = c53998QlG.A03(8);
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            if (c53998QlG.A06()) {
                i5 += 88;
            }
            if (c53998QlG.A06()) {
                i5 += 8;
            }
        }
        c53998QlG.A05(i5);
        if (i > 0) {
            c53998QlG.A05((8 - i) * 2);
        }
        C52672PrQ c52672PrQ2 = new C52672PrQ();
        c52672PrQ2.A03 = iA03;
        c52672PrQ2.A04 = zA06;
        c52672PrQ2.A02 = iA032;
        c52672PrQ2.A01 = i2;
        c52672PrQ2.A05 = iArr;
        c52672PrQ2.A00 = iA033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52672PrQ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C52727PsL A05(C52661Pr9 c52661Pr9, byte[] bArr, int i, int i2) {
        boolean z;
        int i3;
        int iA00;
        int iA002;
        int iA003;
        int i4;
        int i5;
        int iA004;
        int iA005;
        int iMax;
        float f;
        int iA01;
        int iA02;
        int i6;
        C52492PoJ c52492PoJ;
        C52491PoI c52491PoI;
        C52559PpS c52559PpSA03 = A03(new C53998QlG(bArr, i, i2));
        C53998QlG c53998QlG = new C53998QlG(bArr, i + 2, i2);
        c53998QlG.A05(4);
        int iA03 = c53998QlG.A03(3);
        int i7 = c52559PpSA03.A00;
        if (i7 != 0) {
            z = iA03 == 7;
        }
        if (c52661Pr9 != null) {
            ImmutableList immutableList = c52661Pr9.A00;
            i3 = !immutableList.isEmpty() ? ((C52489PoG) immutableList.get(AbstractC50863Ofy.A07(immutableList.size(), 1, i7))).A00 : 0;
        }
        C52672PrQ c52672PrQA04 = null;
        if (!z) {
            c53998QlG.A04();
            c52672PrQA04 = A04(null, c53998QlG, iA03, true);
        } else if (c52661Pr9 != null) {
            C52490PoH c52490PoH = c52661Pr9.A02;
            int i8 = c52490PoH.A01[i3];
            ImmutableList immutableList2 = c52490PoH.A00;
            if (immutableList2.size() > i8) {
                c52672PrQA04 = (C52672PrQ) immutableList2.get(i8);
            }
        }
        C53998QlG.A00(c53998QlG);
        if (z) {
            int iA032 = c53998QlG.A06() ? c53998QlG.A03(8) : -1;
            if (c52661Pr9 == null || (c52491PoI = c52661Pr9.A03) == null) {
                i5 = 0;
                iA00 = 0;
                iA004 = 0;
                i4 = 0;
                iA002 = 0;
                iA005 = 0;
                iA003 = 0;
            } else {
                if (iA032 == -1) {
                    iA032 = c52491PoI.A01[i3];
                }
                if (iA032 != -1) {
                    ImmutableList immutableList3 = c52491PoI.A00;
                    if (immutableList3.size() > iA032) {
                        C52660Pr8 c52660Pr8 = (C52660Pr8) immutableList3.get(iA032);
                        iA00 = c52660Pr8.A02;
                        i4 = c52660Pr8.A04;
                        i5 = c52660Pr8.A03;
                        iA004 = c52660Pr8.A01;
                        iA005 = c52660Pr8.A00;
                        iA002 = i4;
                        iA003 = i5;
                    }
                }
            }
        } else {
            iA00 = C53998QlG.A00(c53998QlG);
            if (iA00 == 3) {
                c53998QlG.A04();
            }
            iA002 = C53998QlG.A00(c53998QlG);
            iA003 = C53998QlG.A00(c53998QlG);
            if (c53998QlG.A06()) {
                int iA006 = C53998QlG.A00(c53998QlG);
                int iA007 = C53998QlG.A00(c53998QlG);
                int iA008 = C53998QlG.A00(c53998QlG);
                int iA009 = C53998QlG.A00(c53998QlG);
                int i9 = 2;
                if (iA00 != 1 && iA00 != 2) {
                    i9 = 1;
                }
                i4 = iA002 - (i9 * (iA006 + iA007));
                i5 = iA003 - ((iA00 == 1 ? 2 : 1) * (iA008 + iA009));
            } else {
                i4 = iA002;
                i5 = iA003;
            }
            iA004 = C53998QlG.A00(c53998QlG);
            iA005 = C53998QlG.A00(c53998QlG);
        }
        int iA0010 = C53998QlG.A00(c53998QlG);
        if (z) {
            iMax = -1;
        } else {
            int i10 = iA03;
            if (c53998QlG.A06()) {
                i10 = 0;
            }
            iMax = -1;
            while (i10 <= iA03) {
                C53998QlG.A00(c53998QlG);
                iMax = Math.max(C53998QlG.A00(c53998QlG), iMax);
                C53998QlG.A00(c53998QlG);
                i10++;
            }
        }
        C53998QlG.A00(c53998QlG);
        C53998QlG.A00(c53998QlG);
        C53998QlG.A00(c53998QlG);
        C53998QlG.A00(c53998QlG);
        C53998QlG.A00(c53998QlG);
        C53998QlG.A00(c53998QlG);
        if (c53998QlG.A06()) {
            if (z && c53998QlG.A06()) {
                c53998QlG.A05(6);
            } else if (c53998QlG.A06()) {
                int i11 = 0;
                do {
                    int i12 = 0;
                    do {
                        if (c53998QlG.A06()) {
                            int iMin = Math.min(64, 1 << ((i11 << 1) + 4));
                            if (i11 > 1) {
                                C53998QlG.A00(c53998QlG);
                            }
                            for (int i13 = 0; i13 < iMin; i13++) {
                                C53998QlG.A00(c53998QlG);
                            }
                        } else {
                            C53998QlG.A00(c53998QlG);
                        }
                        i12 += i11 == 3 ? 3 : 1;
                    } while (i12 < 6);
                    i11++;
                } while (i11 < 4);
            }
        }
        c53998QlG.A05(2);
        if (c53998QlG.A06()) {
            c53998QlG.A05(8);
            C53998QlG.A00(c53998QlG);
            C53998QlG.A00(c53998QlG);
            c53998QlG.A04();
        }
        int iA0011 = C53998QlG.A00(c53998QlG);
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int iA0012 = -1;
        int iA0013 = -1;
        for (int i14 = 0; i14 < iA0011; i14++) {
            if (i14 == 0 || !c53998QlG.A06()) {
                iA0012 = C53998QlG.A00(c53998QlG);
                iA0013 = C53998QlG.A00(c53998QlG);
                iArr = new int[iA0012];
                int i15 = 0;
                while (i15 < iA0012) {
                    iArr[i15] = (i15 > 0 ? iArr[i15 - 1] : 0) - (C53998QlG.A00(c53998QlG) + 1);
                    c53998QlG.A04();
                    i15++;
                }
                iArrCopyOf = new int[iA0013];
                int i16 = 0;
                while (i16 < iA0013) {
                    iArrCopyOf[i16] = (i16 > 0 ? iArrCopyOf[i16 - 1] : 0) + C53998QlG.A00(c53998QlG) + 1;
                    c53998QlG.A04();
                    i16++;
                }
            } else {
                int i17 = iA0012 + iA0013;
                int iA0014 = (1 - ((c53998QlG.A06() ? 1 : 0) * 2)) * (C53998QlG.A00(c53998QlG) + 1);
                int i18 = i17 + 1;
                boolean[] zArr = new boolean[i18];
                for (int i19 = 0; i19 <= i17; i19++) {
                    if (c53998QlG.A06()) {
                        zArr[i19] = true;
                    } else {
                        zArr[i19] = c53998QlG.A06();
                    }
                }
                int[] iArr2 = new int[i18];
                int[] iArr3 = new int[i18];
                int iA0I = 0;
                for (int i20 = iA0013 - 1; i20 >= 0; i20--) {
                    int i21 = iArrCopyOf[i20] + iA0014;
                    if (i21 < 0) {
                        iA0I = AbstractC50864Ofz.A0I(iArr2, zArr, iA0012 + i20, iA0I, i21);
                    }
                }
                if (iA0014 < 0) {
                    iA0I = AbstractC50864Ofz.A0I(iArr2, zArr, i17, iA0I, iA0014);
                }
                for (int i22 = 0; i22 < iA0012; i22++) {
                    int i23 = iArr[i22] + iA0014;
                    if (i23 < 0) {
                        iA0I = AbstractC50864Ofz.A0I(iArr2, zArr, i22, iA0I, i23);
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iA0I);
                int iA0I2 = 0;
                for (int i24 = iA0012 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + iA0014;
                    if (i25 > 0) {
                        iA0I2 = AbstractC50864Ofz.A0I(iArr3, zArr, i24, iA0I2, i25);
                    }
                }
                if (iA0014 > 0) {
                    iA0I2 = AbstractC50864Ofz.A0I(iArr3, zArr, i17, iA0I2, iA0014);
                }
                for (int i26 = 0; i26 < iA0013; i26++) {
                    int i27 = iArrCopyOf[i26] + iA0014;
                    if (i27 > 0) {
                        iA0I2 = AbstractC50864Ofz.A0I(iArr3, zArr, iA0012 + i26, iA0I2, i27);
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr3, iA0I2);
                iArr = iArrCopyOf2;
                iA0012 = iA0I;
                iA0013 = iA0I2;
            }
        }
        if (c53998QlG.A06()) {
            int iA0015 = C53998QlG.A00(c53998QlG);
            for (int i28 = 0; i28 < iA0015; i28++) {
                c53998QlG.A05(iA0010 + 4 + 1);
            }
        }
        c53998QlG.A05(2);
        if (!c53998QlG.A06()) {
            f = 1.0f;
            iA01 = -1;
            iA02 = -1;
            i6 = -1;
        } else if (c53998QlG.A06()) {
            int iA033 = c53998QlG.A03(8);
            if (iA033 == 255) {
                int iA034 = c53998QlG.A03(16);
                int iA035 = c53998QlG.A03(16);
                if (iA034 != 0 && iA035 != 0) {
                    f = iA034 / iA035;
                }
                if (c53998QlG.A06()) {
                }
                if (!c53998QlG.A06()) {
                }
                if (c53998QlG.A06()) {
                }
                c53998QlG.A04();
                if (c53998QlG.A06()) {
                }
            } else {
                float[] fArr = A02;
                if (iA033 < 17) {
                    f = fArr[iA033];
                    if (c53998QlG.A06()) {
                    }
                    if (!c53998QlG.A06()) {
                    }
                    if (c53998QlG.A06()) {
                    }
                    c53998QlG.A04();
                    if (c53998QlG.A06()) {
                    }
                } else {
                    AbstractC116545dq.A04("NalUnitUtil", AbstractC10760Rg.A0V("Unexpected aspect_ratio_idc value: ", iA033));
                    f = 1.0f;
                    if (c53998QlG.A06()) {
                    }
                    if (!c53998QlG.A06()) {
                    }
                    if (c53998QlG.A06()) {
                    }
                    c53998QlG.A04();
                    if (c53998QlG.A06()) {
                    }
                }
            }
        } else {
            f = 1.0f;
            if (c53998QlG.A06()) {
                c53998QlG.A04();
            }
            if (!c53998QlG.A06()) {
                c53998QlG.A05(3);
                i6 = c53998QlG.A06() ? 1 : 2;
                if (c53998QlG.A06()) {
                    int iA036 = c53998QlG.A03(8);
                    int iA037 = c53998QlG.A03(8);
                    c53998QlG.A05(8);
                    iA01 = C133286Oe.A01(iA036);
                    iA02 = C133286Oe.A02(iA037);
                } else {
                    iA01 = -1;
                    iA02 = -1;
                }
            } else if (c52661Pr9 == null || (c52492PoJ = c52661Pr9.A04) == null) {
                iA01 = -1;
                iA02 = -1;
                i6 = -1;
            } else {
                int i29 = c52492PoJ.A01[i3];
                ImmutableList immutableList4 = c52492PoJ.A00;
                if (immutableList4.size() > i29) {
                    C52560PpT c52560PpT = (C52560PpT) immutableList4.get(i29);
                    iA01 = c52560PpT.A01;
                    i6 = c52560PpT.A00;
                    iA02 = c52560PpT.A02;
                }
            }
            if (c53998QlG.A06()) {
                C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
            }
            c53998QlG.A04();
            if (c53998QlG.A06()) {
                i5 *= 2;
            }
        }
        C52727PsL c52727PsL = new C52727PsL();
        c52727PsL.A0D = c52559PpSA03;
        c52727PsL.A0B = iA03;
        c52727PsL.A0E = c52672PrQA04;
        c52727PsL.A03 = iA00;
        c52727PsL.A02 = iA004;
        c52727PsL.A01 = iA005;
        c52727PsL.A0C = i4;
        c52727PsL.A09 = i5;
        c52727PsL.A00 = f;
        c52727PsL.A0A = iMax;
        c52727PsL.A05 = iA01;
        c52727PsL.A04 = i6;
        c52727PsL.A06 = iA02;
        c52727PsL.A08 = iA002;
        c52727PsL.A07 = iA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52727PsL;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1 A[PHI: r3
      0x00a1: PHI (r3v13 int) = (r3v11 int), (r3v15 int) binds: [B:30:0x009b, B:32:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C52723PsG A06(byte[] bArr, int i, int i2) {
        int iA00;
        int iA002;
        int iA003;
        int iA004;
        int i3;
        int iA02;
        C53998QlG c53998QlG = new C53998QlG(bArr, i, i2);
        int iA03 = c53998QlG.A03(8);
        int iA032 = c53998QlG.A03(8);
        int iA033 = c53998QlG.A03(8);
        int iA005 = C53998QlG.A00(c53998QlG);
        if (iA03 == 100 || iA03 == 110 || iA03 == 122 || iA03 == 244 || iA03 == 44 || iA03 == 83 || iA03 == 86 || iA03 == 118 || iA03 == 128 || iA03 == 138) {
            iA00 = C53998QlG.A00(c53998QlG);
            if (iA00 == 3) {
                c53998QlG.A04();
            }
            iA002 = C53998QlG.A00(c53998QlG);
            iA003 = C53998QlG.A00(c53998QlG);
            c53998QlG.A04();
            if (c53998QlG.A06()) {
                int i4 = iA00 == 3 ? 12 : 8;
                int i5 = 0;
                do {
                    if (c53998QlG.A06()) {
                        int i6 = i5 < 6 ? 16 : 64;
                        int i7 = 8;
                        int i8 = 0;
                        while (true) {
                            int iA006 = C53998QlG.A00(c53998QlG);
                            int i9 = ((((iA006 % 2 == 0 ? -1 : 1) * ((iA006 + 1) / 2)) + i7) + 256) % 256;
                            if (i9 != 0) {
                                i7 = i9;
                            }
                            do {
                                i8++;
                                if (i8 >= i6) {
                                    break;
                                }
                            } while (i9 == 0);
                        }
                    }
                    i5++;
                } while (i5 < i4);
            }
        } else {
            iA00 = 1;
            iA002 = 0;
            iA003 = 0;
        }
        C53998QlG.A00(c53998QlG);
        int iA007 = C53998QlG.A00(c53998QlG);
        if (iA007 == 0) {
            C53998QlG.A00(c53998QlG);
        } else if (iA007 == 1) {
            c53998QlG.A04();
            C53998QlG.A00(c53998QlG);
            C53998QlG.A00(c53998QlG);
            long jA00 = C53998QlG.A00(c53998QlG);
            for (int i10 = 0; i10 < jA00; i10++) {
                C53998QlG.A00(c53998QlG);
            }
        }
        C53998QlG.A00(c53998QlG);
        c53998QlG.A04();
        int iA008 = C53998QlG.A00(c53998QlG) + 1;
        int iA009 = C53998QlG.A00(c53998QlG) + 1;
        boolean zA06 = c53998QlG.A06();
        int i11 = 2 - (zA06 ? 1 : 0);
        int i12 = i11 * iA009;
        if (!zA06) {
            c53998QlG.A04();
        }
        c53998QlG.A04();
        int i13 = iA008 * 16;
        int i14 = i12 * 16;
        if (c53998QlG.A06()) {
            int iA0010 = C53998QlG.A00(c53998QlG);
            int iA0011 = C53998QlG.A00(c53998QlG);
            int iA0012 = C53998QlG.A00(c53998QlG);
            int iA0013 = C53998QlG.A00(c53998QlG);
            int i15 = 1;
            if (iA00 != 0) {
                if (iA00 != 3) {
                    i15 = 2;
                    int i16 = iA00 != 1 ? 1 : 2;
                    i11 = i16 * i11;
                }
            }
            i13 -= (iA0010 + iA0011) * i15;
            i14 -= (iA0012 + iA0013) * i11;
        }
        if (iA03 == 44 || iA03 == 86 || iA03 == 100 || iA03 == 110 || iA03 == 122 || iA03 == 244) {
            iA004 = (iA032 & 16) == 0 ? 16 : 0;
        }
        int iA01 = -1;
        float f = 1.0f;
        if (c53998QlG.A06()) {
            if (c53998QlG.A06()) {
                int iA034 = c53998QlG.A03(8);
                if (iA034 == 255) {
                    int iA035 = c53998QlG.A03(16);
                    int iA036 = c53998QlG.A03(16);
                    if (iA035 != 0 && iA036 != 0) {
                        f = iA035 / iA036;
                    }
                } else {
                    float[] fArr = A02;
                    if (iA034 < 17) {
                        f = fArr[iA034];
                    } else {
                        AbstractC116545dq.A04("NalUnitUtil", AbstractC10760Rg.A0V("Unexpected aspect_ratio_idc value: ", iA034));
                    }
                }
            }
            if (c53998QlG.A06()) {
                c53998QlG.A04();
            }
            if (c53998QlG.A06()) {
                c53998QlG.A05(3);
                i3 = c53998QlG.A06() ? 1 : 2;
                if (c53998QlG.A06()) {
                    int iA037 = c53998QlG.A03(8);
                    int iA038 = c53998QlG.A03(8);
                    c53998QlG.A05(8);
                    iA01 = C133286Oe.A01(iA037);
                    iA02 = C133286Oe.A02(iA038);
                } else {
                    iA02 = -1;
                }
            } else {
                iA02 = -1;
                i3 = -1;
            }
            if (c53998QlG.A06()) {
                C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
            }
            if (c53998QlG.A06()) {
                c53998QlG.A05(65);
            }
            boolean zA062 = c53998QlG.A06();
            if (zA062) {
                int iA0014 = C53998QlG.A00(c53998QlG) + 1;
                c53998QlG.A05(8);
                for (int i17 = 0; i17 < iA0014; i17++) {
                    C53998QlG.A00(c53998QlG);
                    C53998QlG.A00(c53998QlG);
                    c53998QlG.A04();
                }
                c53998QlG.A05(20);
            }
            boolean zA063 = c53998QlG.A06();
            if (zA063) {
                int iA0015 = C53998QlG.A00(c53998QlG) + 1;
                c53998QlG.A05(8);
                for (int i18 = 0; i18 < iA0015; i18++) {
                    C53998QlG.A00(c53998QlG);
                    C53998QlG.A00(c53998QlG);
                    c53998QlG.A04();
                }
                c53998QlG.A05(20);
            }
            if (zA062 || zA063) {
                c53998QlG.A04();
            }
            c53998QlG.A04();
            if (c53998QlG.A06()) {
                c53998QlG.A04();
                C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
                iA004 = C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
            }
        } else {
            i3 = -1;
            iA02 = -1;
        }
        C52723PsG c52723PsG = new C52723PsG();
        c52723PsG.A0A = iA03;
        c52723PsG.A06 = iA032;
        c52723PsG.A08 = iA033;
        c52723PsG.A0B = iA005;
        c52723PsG.A0C = i13;
        c52723PsG.A07 = i14;
        c52723PsG.A00 = f;
        c52723PsG.A02 = iA002;
        c52723PsG.A01 = iA003;
        c52723PsG.A04 = iA01;
        c52723PsG.A03 = i3;
        c52723PsG.A05 = iA02;
        c52723PsG.A09 = iA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52723PsG;
    }

    public static boolean A07(C132756Mc c132756Mc, byte[] bArr, int i) {
        int i2;
        int i3;
        String str = c132756Mc.A0b;
        if (AbstractC57752iI.A00(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) != 0) {
                return true;
            }
            i2 = b & 31;
            if (i2 == 1 || i2 == 9) {
                return false;
            }
            i3 = 14;
        } else {
            if (!AbstractC57752iI.A00(str, "video/hevc")) {
                return true;
            }
            C52559PpS c52559PpSA03 = A03(new C53998QlG(bArr, 4, i + 4));
            int i4 = c52559PpSA03.A01;
            if (i4 == 35) {
                return false;
            }
            if (i4 > 14 || i4 % 2 != 0) {
                return true;
            }
            i2 = c52559PpSA03.A02;
            i3 = c132756Mc.A0G - 1;
        }
        return i2 != i3;
    }
}
