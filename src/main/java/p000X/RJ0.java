package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.StringTreeSet;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJ0 implements InterfaceC55843Rqq {
    public static final byte[] A07 = {0, 7, 8, 15};
    public static final byte[] A08 = {0, 119, -120, -1};
    public static final byte[] A09 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Bitmap A00;
    public Canvas A01;
    public Paint A02;
    public Paint A03;
    public C52624PqV A04;
    public C52673PrR A05;
    public C52704Prw A06;

    public static C52624PqV A00(C133336Oj c133336Oj, int i) {
        int[] iArr;
        int iA03;
        int iA032;
        int iA033;
        int iA034;
        int iA035 = c133336Oj.A03(8);
        c133336Oj.A07(8);
        int i2 = i - 2;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrA03 = A03();
        int[] iArrA04 = A04();
        while (i2 > 0) {
            int iA036 = c133336Oj.A03(8);
            int iA037 = c133336Oj.A03(8);
            int i3 = i2 - 2;
            if ((iA037 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = iArrA04;
                if ((iA037 & 64) != 0) {
                    iArr = iArrA03;
                }
            }
            if ((iA037 & 1) != 0) {
                iA03 = c133336Oj.A03(8);
                iA032 = c133336Oj.A03(8);
                iA033 = c133336Oj.A03(8);
                iA034 = c133336Oj.A03(8);
                i2 = i3 - 4;
            } else {
                iA03 = c133336Oj.A03(6) << 2;
                iA032 = c133336Oj.A03(4) << 4;
                iA033 = c133336Oj.A03(4) << 4;
                iA034 = c133336Oj.A03(2) << 6;
                i2 = i3 - 2;
            }
            if (iA03 == 0) {
                iA032 = 0;
                iA033 = 0;
                iA034 = 255;
            }
            iArr[iA036] = AbstractC50867Og2.A06(iA034, iA03, iA032, iA033);
        }
        C52624PqV c52624PqV = new C52624PqV();
        c52624PqV.A00 = iA035;
        c52624PqV.A01 = iArr2;
        c52624PqV.A02 = iArrA03;
        c52624PqV.A03 = iArrA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52624PqV;
    }

    public static C52625PqW A01(C133336Oj c133336Oj) {
        int iA03 = c133336Oj.A03(16);
        c133336Oj.A07(4);
        int iA032 = c133336Oj.A03(2);
        boolean zA0C = c133336Oj.A0C();
        c133336Oj.A07(1);
        byte[] bArr = Util.A07;
        byte[] bArr2 = bArr;
        if (iA032 == 1) {
            c133336Oj.A07(c133336Oj.A03(8) * 16);
        } else if (iA032 == 0) {
            int iA033 = c133336Oj.A03(16);
            int iA034 = c133336Oj.A03(16);
            if (iA033 > 0) {
                bArr = new byte[iA033];
                c133336Oj.A0B(bArr, iA033);
            }
            if (iA034 > 0) {
                bArr2 = new byte[iA034];
                c133336Oj.A0B(bArr2, iA034);
            } else {
                bArr2 = bArr;
            }
        }
        C52625PqW c52625PqW = new C52625PqW();
        c52625PqW.A00 = iA03;
        c52625PqW.A01 = zA0C;
        c52625PqW.A03 = bArr;
        c52625PqW.A02 = bArr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52625PqW;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070 A[PHI: r0 r11 r12
      0x0070: PHI (r0v43 int) = (r0v36 int), (r0v40 int), (r0v47 int) binds: [B:56:0x00c5, B:42:0x0096, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r11v27 boolean) = (r11v19 boolean), (r11v23 boolean), (r11v28 boolean) binds: [B:56:0x00c5, B:42:0x0096, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r12v19 int) = (r12v10 int), (r12v16 int), (r12v20 int) binds: [B:56:0x00c5, B:42:0x0096, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(Canvas canvas, Paint paint, byte[] bArr, int[] iArr, int i, int i2, int i3) {
        int iA03;
        boolean z;
        boolean z2;
        int iA032;
        boolean z3;
        int i4 = i3;
        C133336Oj c133336Oj = new C133336Oj(bArr);
        int i5 = i2;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (c133336Oj.A01() != 0) {
            int iA033 = c133336Oj.A03(8);
            if (iA033 != 240) {
                switch (iA033) {
                    case 16:
                        byte[] bArr5 = i == 3 ? bArr2 == null ? A08 : bArr2 : i == 2 ? bArr4 == null ? A07 : bArr4 : null;
                        do {
                            int iA034 = c133336Oj.A03(2);
                            int iA035 = 1;
                            if (iA034 != 0) {
                                z2 = false;
                            } else {
                                if (c133336Oj.A0C()) {
                                    iA035 = c133336Oj.A03(3) + 3;
                                } else if (c133336Oj.A0C()) {
                                    z2 = false;
                                    iA034 = 0;
                                } else {
                                    int iA036 = c133336Oj.A03(2);
                                    if (iA036 == 0) {
                                        z2 = true;
                                    } else if (iA036 == 1) {
                                        z2 = false;
                                        iA034 = 0;
                                        iA035 = 2;
                                    } else if (iA036 == 2) {
                                        iA035 = c133336Oj.A03(4) + 12;
                                    } else if (iA036 != 3) {
                                        z2 = false;
                                    } else {
                                        iA035 = c133336Oj.A03(8) + 29;
                                    }
                                    iA035 = 0;
                                    i5 += iA035;
                                }
                                iA034 = c133336Oj.A03(2);
                                z2 = false;
                                if (iA035 != 0) {
                                }
                                i5 += iA035;
                            }
                            if (paint != null) {
                                if (bArr5 != 0) {
                                    iA034 = bArr5[iA034];
                                }
                                paint.setColor(iArr[iA034]);
                                AbstractC50866Og1.A0x(canvas, paint, i5, i4, iA035);
                            }
                            i5 += iA035;
                        } while (!z2);
                        c133336Oj.A04();
                        break;
                    case 17:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? A09 : bArr3 : null;
                        do {
                            int iA037 = c133336Oj.A03(4);
                            if (iA037 != 0) {
                                z3 = false;
                            } else if (c133336Oj.A0C()) {
                                boolean zA0C = c133336Oj.A0C();
                                iA032 = 2;
                                int iA038 = c133336Oj.A03(2);
                                if (!zA0C) {
                                    iA032 = iA038 + 4;
                                } else if (iA038 == 0) {
                                    z3 = false;
                                    iA037 = 0;
                                } else if (iA038 == 1) {
                                    z3 = false;
                                    iA037 = 0;
                                    if (paint != null) {
                                    }
                                    i5 += iA032;
                                } else if (iA038 == 2) {
                                    iA032 = c133336Oj.A03(4) + 9;
                                } else if (iA038 != 3) {
                                    z3 = false;
                                    iA032 = 0;
                                    i5 += iA032;
                                } else {
                                    iA032 = c133336Oj.A03(8) + 25;
                                }
                                iA037 = c133336Oj.A03(4);
                                z3 = false;
                                if (iA032 != 0) {
                                }
                                i5 += iA032;
                            } else {
                                int iA039 = c133336Oj.A03(3);
                                z3 = true;
                                if (iA039 != 0) {
                                    iA032 = iA039 + 2;
                                    z3 = false;
                                    iA037 = 0;
                                    if (iA032 != 0) {
                                        if (paint != null) {
                                            if (bArr6 != 0) {
                                                iA037 = bArr6[iA037];
                                            }
                                            paint.setColor(iArr[iA037]);
                                            AbstractC50866Og1.A0x(canvas, paint, i5, i4, iA032);
                                        }
                                    }
                                    i5 += iA032;
                                }
                                iA032 = 0;
                                i5 += iA032;
                            }
                            iA032 = 1;
                            if (paint != null) {
                            }
                            i5 += iA032;
                        } while (!z3);
                        c133336Oj.A04();
                        break;
                    case 18:
                        do {
                            int iA0310 = c133336Oj.A03(8);
                            if (iA0310 != 0) {
                                z = false;
                                iA03 = 1;
                            } else if (c133336Oj.A0C()) {
                                iA03 = c133336Oj.A03(7);
                                iA0310 = c133336Oj.A03(8);
                                z = false;
                                if (iA03 != 0) {
                                }
                                i5 += iA03;
                            } else {
                                int iA0311 = c133336Oj.A03(7);
                                z = true;
                                iA03 = 0;
                                if (iA0311 != 0) {
                                    z = false;
                                    iA03 = iA0311;
                                    iA0310 = 0;
                                }
                                i5 += iA03;
                            }
                            if (paint != null) {
                                paint.setColor(iArr[iA0310]);
                                AbstractC50866Og1.A0x(canvas, paint, i5, i4, iA03);
                            }
                            i5 += iA03;
                        } while (!z);
                    default:
                        switch (iA033) {
                            case 32:
                                bArr4 = new byte[4];
                                int i6 = 0;
                                do {
                                    bArr4[i6] = (byte) c133336Oj.A03(4);
                                    i6++;
                                } while (i6 < 4);
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                bArr2 = new byte[4];
                                int i7 = 0;
                                do {
                                    bArr2[i7] = (byte) c133336Oj.A03(8);
                                    i7++;
                                } while (i7 < 4);
                            case 34:
                                bArr3 = new byte[16];
                                int i8 = 0;
                                do {
                                    bArr3[i8] = (byte) c133336Oj.A03(8);
                                    i8++;
                                } while (i8 < 16);
                        }
                        break;
                }
            } else {
                i4 += 2;
                i5 = i2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r4 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] A03() {
        int i;
        int[] iArr = new int[16];
        iArr[0] = 0;
        int i2 = 1;
        while (true) {
            int i3 = 255;
            do {
                int i4 = (i2 & 2) != 0 ? 255 : 0;
                int i5 = (i2 & 4) == 0 ? 0 : 255;
                while (true) {
                    iArr[i2] = (-16777216) | (i3 << 16) | (i4 << 8) | i5;
                    i2++;
                    if (i2 >= 16) {
                        return iArr;
                    }
                    i = i2 & 1;
                    if (i2 < 8) {
                        break;
                    }
                    i5 = StringTreeSet.OFFSET_BASE_ENCODING;
                    i3 = i != 0 ? StringTreeSet.OFFSET_BASE_ENCODING : 0;
                    i4 = (i2 & 2) != 0 ? StringTreeSet.OFFSET_BASE_ENCODING : 0;
                    if ((i2 & 4) == 0) {
                        i5 = 0;
                    }
                }
            } while (i == 0);
        }
    }

    public static int[] A04() {
        int iA04;
        int iA042;
        int i;
        int i2;
        int[] iArr = new int[256];
        iArr[0] = 0;
        int i3 = 0;
        do {
            if (i3 < 8) {
                iA04 = (i3 & 1) != 0 ? 255 : 0;
                iA042 = (i3 & 2) != 0 ? 255 : 0;
                i = (i3 & 4) == 0 ? 0 : 255;
                i2 = 1056964608;
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iA04 = AbstractC50866Og1.A04(i3 & 1) + ((i3 & 16) != 0 ? 170 : 0);
                    iA042 = AbstractC50866Og1.A04(i3 & 2) + ((i3 & 32) != 0 ? 170 : 0);
                    i = (i3 & 4) == 0 ? 0 : 85;
                    if ((i3 & 64) == 0) {
                        i = 0;
                    }
                } else if (i4 != 8) {
                    if (i4 != 128) {
                        if (i4 == 136) {
                            iA04 = ((i3 & 1) != 0 ? 43 : 0) + AbstractC50866Og1.A04(i3 & 16);
                            iA042 = ((i3 & 2) != 0 ? 43 : 0) + AbstractC50866Og1.A04(i3 & 32);
                            if ((i3 & 4) == 0) {
                                i = 0;
                            }
                        }
                        i3++;
                    } else {
                        iA04 = ((i3 & 1) != 0 ? 43 : 0) + StringTreeSet.OFFSET_BASE_ENCODING + AbstractC50866Og1.A04(i3 & 16);
                        iA042 = ((i3 & 2) != 0 ? 43 : 0) + StringTreeSet.OFFSET_BASE_ENCODING + AbstractC50866Og1.A04(i3 & 32);
                        i = ((i3 & 4) == 0 ? 0 : 43) + StringTreeSet.OFFSET_BASE_ENCODING;
                    }
                    if ((i3 & 64) == 0) {
                        i = 0;
                    }
                } else {
                    iA04 = AbstractC50866Og1.A04(i3 & 1) + ((i3 & 16) != 0 ? 170 : 0);
                    iA042 = AbstractC50866Og1.A04(i3 & 2) + ((i3 & 32) != 0 ? 170 : 0);
                    i = ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170);
                    i2 = 2130706432;
                }
                i = i + i;
                i2 = -16777216;
            }
            iArr[i3] = i2 | (iA04 << 16) | (iA042 << 8) | i;
            i3++;
        } while (i3 < 256);
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r8v11, types: [X.PqV] */
    /* JADX WARN: Type inference failed for: r8v15, types: [X.PqW] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // p000X.InterfaceC55843Rqq
    public void CgV(InterfaceC56100Rvq interfaceC56100Rvq, QIQ qiq, byte[] bArr, int i, int i2) {
        ?? A0t;
        int[] iArr;
        int i3;
        SparseArray sparseArray;
        int i4;
        C52712Ps4 c52712Ps4;
        ?? r8;
        C52712Ps4 c52712Ps42;
        ?? r82;
        int iA03;
        int iA032;
        int iA033;
        int iA034;
        C133336Oj c133336Oj = new C133336Oj();
        c133336Oj.A03 = bArr;
        c133336Oj.A01 = i2 + i;
        c133336Oj.A06(i);
        while (c133336Oj.A01() >= 48 && c133336Oj.A03(8) == 15) {
            C52704Prw c52704Prw = this.A06;
            int iA035 = c133336Oj.A03(8);
            int iA036 = c133336Oj.A03(16);
            int iA037 = c133336Oj.A03(16);
            int iA02 = c133336Oj.A02() + iA037;
            if (iA037 * 8 > c133336Oj.A01()) {
                AbstractC116545dq.A04("DvbParser", "Data field length exceeds limit");
                c133336Oj.A07(c133336Oj.A01());
            } else {
                switch (iA035) {
                    case 16:
                        if (iA036 == c52704Prw.A01) {
                            C52568Ppb c52568Ppb = c52704Prw.A08;
                            c133336Oj.A03(8);
                            int iA038 = c133336Oj.A03(4);
                            int iA039 = c133336Oj.A03(2);
                            c133336Oj.A07(2);
                            int i5 = iA037 - 2;
                            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                            while (i5 > 0) {
                                int iA0310 = c133336Oj.A03(8);
                                int iA08 = AbstractC50865Og0.A08(c133336Oj, 8, 16);
                                int iA0311 = c133336Oj.A03(16);
                                i5 -= 6;
                                C52505PoX c52505PoX = new C52505PoX();
                                c52505PoX.A00 = iA08;
                                c52505PoX.A01 = iA0311;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                sparseArrayA0f.put(iA0310, c52505PoX);
                            }
                            C52568Ppb c52568Ppb2 = new C52568Ppb();
                            c52568Ppb2.A01 = iA038;
                            c52568Ppb2.A00 = iA039;
                            c52568Ppb2.A02 = sparseArrayA0f;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (iA039 != 0) {
                                c52704Prw.A08 = c52568Ppb2;
                                c52704Prw.A06.clear();
                                c52704Prw.A04.clear();
                                c52704Prw.A05.clear();
                                break;
                            } else if (c52568Ppb != null && c52568Ppb.A01 != iA038) {
                                c52704Prw.A08 = c52568Ppb2;
                                break;
                            }
                        }
                        break;
                    case 17:
                        C52568Ppb c52568Ppb3 = c52704Prw.A08;
                        if (iA036 == c52704Prw.A01 && c52568Ppb3 != null) {
                            int iA0312 = c133336Oj.A03(8);
                            boolean zA1Z = AbstractC50865Og0.A1Z(c133336Oj, 4);
                            int iA082 = AbstractC50865Og0.A08(c133336Oj, 3, 16);
                            int iA0313 = c133336Oj.A03(16);
                            c133336Oj.A03(3);
                            int iA0314 = c133336Oj.A03(3);
                            int iA083 = AbstractC50865Og0.A08(c133336Oj, 2, 8);
                            int iA0315 = c133336Oj.A03(8);
                            int iA0316 = c133336Oj.A03(4);
                            int iA0317 = c133336Oj.A03(2);
                            c133336Oj.A07(2);
                            int i6 = iA037 - 10;
                            SparseArray sparseArrayA0f2 = AbstractC36435HSq.A0f();
                            while (i6 > 0) {
                                int iA0318 = c133336Oj.A03(16);
                                int iA0319 = c133336Oj.A03(2);
                                c133336Oj.A03(2);
                                int iA0320 = c133336Oj.A03(12);
                                int iA084 = AbstractC50865Og0.A08(c133336Oj, 4, 12);
                                i6 -= 6;
                                if (iA0319 == 1 || iA0319 == 2) {
                                    c133336Oj.A03(8);
                                    c133336Oj.A03(8);
                                    i6 -= 2;
                                }
                                C52506PoY c52506PoY = new C52506PoY();
                                c52506PoY.A00 = iA0320;
                                c52506PoY.A01 = iA084;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                sparseArrayA0f2.put(iA0318, c52506PoY);
                            }
                            C52712Ps4 c52712Ps43 = new C52712Ps4();
                            c52712Ps43.A03 = iA0312;
                            c52712Ps43.A09 = zA1Z;
                            c52712Ps43.A07 = iA082;
                            c52712Ps43.A02 = iA0313;
                            c52712Ps43.A01 = iA0314;
                            c52712Ps43.A00 = iA083;
                            c52712Ps43.A06 = iA0315;
                            c52712Ps43.A05 = iA0316;
                            c52712Ps43.A04 = iA0317;
                            c52712Ps43.A08 = sparseArrayA0f2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c52568Ppb3.A00 == 0 && (c52712Ps4 = (C52712Ps4) c52704Prw.A06.get(iA0312)) != null) {
                                SparseArray sparseArray2 = c52712Ps4.A08;
                                for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                                    c52712Ps43.A08.put(sparseArray2.keyAt(i7), sparseArray2.valueAt(i7));
                                }
                            }
                            sparseArray = c52704Prw.A06;
                            i4 = c52712Ps43.A03;
                            c52712Ps42 = c52712Ps43;
                            sparseArray.put(i4, c52712Ps42);
                            break;
                        }
                        break;
                    case 18:
                        if (iA036 == c52704Prw.A01) {
                            C52624PqV c52624PqVA00 = A00(c133336Oj, iA037);
                            sparseArray = c52704Prw.A04;
                            r8 = c52624PqVA00;
                        } else if (iA036 == c52704Prw.A00) {
                            C52624PqV c52624PqVA002 = A00(c133336Oj, iA037);
                            sparseArray = c52704Prw.A02;
                            r8 = c52624PqVA002;
                        }
                        i4 = r8.A00;
                        c52712Ps42 = r8;
                        sparseArray.put(i4, c52712Ps42);
                        break;
                    case 19:
                        if (iA036 == c52704Prw.A01) {
                            C52625PqW c52625PqWA01 = A01(c133336Oj);
                            sparseArray = c52704Prw.A05;
                            r82 = c52625PqWA01;
                        } else if (iA036 == c52704Prw.A00) {
                            C52625PqW c52625PqWA012 = A01(c133336Oj);
                            sparseArray = c52704Prw.A03;
                            r82 = c52625PqWA012;
                        }
                        i4 = r82.A00;
                        c52712Ps42 = r82;
                        sparseArray.put(i4, c52712Ps42);
                        break;
                    case 20:
                        if (iA036 == c52704Prw.A01) {
                            boolean zA1Z2 = AbstractC50865Og0.A1Z(c133336Oj, 4);
                            int iA085 = AbstractC50865Og0.A08(c133336Oj, 3, 16);
                            int iA0321 = c133336Oj.A03(16);
                            if (zA1Z2) {
                                iA033 = c133336Oj.A03(16);
                                iA03 = c133336Oj.A03(16);
                                iA034 = c133336Oj.A03(16);
                                iA032 = c133336Oj.A03(16);
                            } else {
                                iA03 = iA085;
                                iA032 = iA0321;
                                iA033 = 0;
                                iA034 = 0;
                            }
                            C52673PrR c52673PrR = new C52673PrR();
                            c52673PrR.A05 = iA085;
                            c52673PrR.A00 = iA0321;
                            c52673PrR.A02 = iA033;
                            c52673PrR.A01 = iA03;
                            c52673PrR.A04 = iA034;
                            c52673PrR.A03 = iA032;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52704Prw.A07 = c52673PrR;
                            break;
                        }
                        break;
                }
                c133336Oj.A08(iA02 - c133336Oj.A02());
            }
        }
        C52704Prw c52704Prw2 = this.A06;
        C52568Ppb c52568Ppb4 = c52704Prw2.A08;
        if (c52568Ppb4 == null) {
            A0t = ImmutableList.m410of();
        } else {
            C52673PrR c52673PrR2 = c52704Prw2.A07;
            if (c52673PrR2 == null) {
                c52673PrR2 = this.A05;
            }
            Bitmap bitmap = this.A00;
            if (bitmap == null || c52673PrR2.A05 + 1 != bitmap.getWidth() || c52673PrR2.A00 + 1 != this.A00.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c52673PrR2.A05 + 1, c52673PrR2.A00 + 1, Bitmap.Config.ARGB_8888);
                this.A00 = bitmapCreateBitmap;
                this.A01.setBitmap(bitmapCreateBitmap);
            }
            A0t = AnonymousClass001.A0t();
            SparseArray sparseArray3 = c52568Ppb4.A02;
            for (int i8 = 0; i8 < sparseArray3.size(); i8++) {
                Canvas canvas = this.A01;
                canvas.save();
                C52505PoX c52505PoX2 = (C52505PoX) sparseArray3.valueAt(i8);
                C52712Ps4 c52712Ps44 = (C52712Ps4) c52704Prw2.A06.get(sparseArray3.keyAt(i8));
                int i9 = c52505PoX2.A00 + c52673PrR2.A02;
                int i10 = c52505PoX2.A01 + c52673PrR2.A04;
                canvas.clipRect(i9, i10, Math.min(c52712Ps44.A07 + i9, c52673PrR2.A01), Math.min(c52712Ps44.A02 + i10, c52673PrR2.A03));
                SparseArray sparseArray4 = c52704Prw2.A04;
                int i11 = c52712Ps44.A00;
                C52624PqV c52624PqV = (C52624PqV) sparseArray4.get(i11);
                if (c52624PqV == null && (c52624PqV = (C52624PqV) c52704Prw2.A02.get(i11)) == null) {
                    c52624PqV = this.A04;
                }
                SparseArray sparseArray5 = c52712Ps44.A08;
                for (int i12 = 0; i12 < sparseArray5.size(); i12++) {
                    int iKeyAt = sparseArray5.keyAt(i12);
                    C52506PoY c52506PoY2 = (C52506PoY) sparseArray5.valueAt(i12);
                    C52625PqW c52625PqW = (C52625PqW) c52704Prw2.A05.get(iKeyAt);
                    if (c52625PqW != null || (c52625PqW = (C52625PqW) c52704Prw2.A03.get(iKeyAt)) != null) {
                        Paint paint = c52625PqW.A01 ? null : this.A02;
                        int i13 = c52712Ps44.A01;
                        int i14 = c52506PoY2.A00 + i9;
                        int i15 = i10 + c52506PoY2.A01;
                        Paint paint2 = paint;
                        int[] iArr2 = i13 == 3 ? c52624PqV.A03 : i13 == 2 ? c52624PqV.A02 : c52624PqV.A01;
                        A02(canvas, paint2, c52625PqW.A03, iArr2, i13, i14, i15);
                        A02(canvas, paint2, c52625PqW.A02, iArr2, i13, i14, i15 + 1);
                    }
                }
                if (c52712Ps44.A09) {
                    int i16 = c52712Ps44.A01;
                    if (i16 == 3) {
                        iArr = c52624PqV.A03;
                        i3 = c52712Ps44.A06;
                    } else if (i16 == 2) {
                        iArr = c52624PqV.A02;
                        i3 = c52712Ps44.A05;
                    } else {
                        iArr = c52624PqV.A01;
                        i3 = c52712Ps44.A04;
                    }
                    int i17 = iArr[i3];
                    Paint paint3 = this.A03;
                    paint3.setColor(i17);
                    canvas.drawRect(i9, i10, c52712Ps44.A07 + i9, c52712Ps44.A02 + i10, paint3);
                }
                Bitmap bitmap2 = this.A00;
                int i18 = c52712Ps44.A07;
                int i19 = c52712Ps44.A02;
                AbstractC11090Sv.A00(bitmap2);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap2, i9, i10, i18, i19);
                float f = c52673PrR2.A05;
                float f2 = c52673PrR2.A00;
                A0t.add(new C53730QZt(bitmapCreateBitmap2, null, null, null, i10 / f2, i9 / f, -3.4028235E38f, i18 / f, i19 / f2, 0.0f, 0, 0, 0, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
            }
        }
        InterfaceC56100Rvq.A01(interfaceC56100Rvq, A0t);
    }

    @Override // p000X.InterfaceC55843Rqq
    public void reset() {
        C52704Prw c52704Prw = this.A06;
        c52704Prw.A06.clear();
        c52704Prw.A04.clear();
        c52704Prw.A05.clear();
        c52704Prw.A02.clear();
        c52704Prw.A03.clear();
        c52704Prw.A07 = null;
        c52704Prw.A08 = null;
    }
}
