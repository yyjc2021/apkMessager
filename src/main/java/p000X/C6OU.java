package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.6OU, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6OU {
    public static final int[] A00 = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC161267gq A00(InterfaceC56107Rw7 interfaceC56107Rw7, boolean z) throws EOFException, InterruptedIOException {
        int i;
        int[] iArr;
        int length;
        C6OG c6og = (C6OG) interfaceC56107Rw7;
        long j = c6og.A04;
        long j2 = OdexSchemeArtXdex.STATE_PGO_NEEDED;
        long j3 = -1;
        if (j != -1 && j <= OdexSchemeArtXdex.STATE_PGO_NEEDED) {
            j2 = j;
        }
        int i2 = (int) j2;
        C6OJ c6oj = new C6OJ(64);
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < i2) {
            c6oj.A0V(8);
            if (!interfaceC56107Rw7.Cgr(c6oj.A02, 0, 8, true)) {
                break;
            }
            long jA0L = c6oj.A0L();
            int iA06 = c6oj.A06();
            if (jA0L == 1) {
                interfaceC56107Rw7.Cgq(c6oj.A02, 8, 8);
                c6oj.A0W(16);
                jA0L = c6oj.A0K();
                i = 16;
            } else {
                if (jA0L == 0 && j != j3) {
                    jA0L = (j - (c6og.A02 + c6og.A01)) + 8;
                }
                i = 8;
            }
            long j4 = i;
            if (jA0L >= j4) {
                i3 += i;
                if (iA06 != 1836019574) {
                    if (iA06 != 1836019558 && iA06 != 1836475768) {
                        if (iA06 == 1835295092) {
                            z3 = true;
                        }
                        if ((i3 + jA0L) - j4 >= i2) {
                            break;
                        }
                        int i4 = (int) (jA0L - j4);
                        i3 += i4;
                        if (iA06 == 1718909296) {
                            if (i4 < 8) {
                                return new C158337bf();
                            }
                            c6oj.A0V(i4);
                            interfaceC56107Rw7.Cgq(c6oj.A02, 0, i4);
                            int iA062 = c6oj.A06();
                            if ((iA062 >>> 8) != 3368816) {
                                int[] iArr2 = A00;
                                int i5 = 0;
                                while (iArr2[i5] != iA062) {
                                    i5++;
                                    if (i5 >= 29) {
                                        break;
                                    }
                                }
                                z3 = true;
                                c6oj.A0Y(4);
                                int iA05 = c6oj.A05() / 4;
                                if (!z3) {
                                    if (iA05 > 0) {
                                        iArr = new int[iA05];
                                        int i6 = 0;
                                        do {
                                            int iA063 = c6oj.A06();
                                            iArr[i6] = iA063;
                                            if ((iA063 >>> 8) != 3368816) {
                                                int[] iArr3 = A00;
                                                int i7 = 0;
                                                while (iArr3[i7] != iA063) {
                                                    i7++;
                                                    if (i7 >= 29) {
                                                        i6++;
                                                    }
                                                }
                                            }
                                        } while (i6 < iA05);
                                    } else {
                                        iArr = null;
                                    }
                                    C158347bg c158347bg = new C158347bg();
                                    c158347bg.A00 = (iArr == null || (length = iArr.length) == 0) ? RJt.A00 : new RJt(Arrays.copyOf(iArr, length));
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c158347bg;
                                }
                                z3 = true;
                            } else {
                                z3 = true;
                                c6oj.A0Y(4);
                                int iA052 = c6oj.A05() / 4;
                                if (!z3) {
                                }
                                z3 = true;
                            }
                        } else if (i4 != 0) {
                            c6og.A03(i4, false);
                        }
                        j3 = -1;
                    } else {
                        z2 = true;
                        break;
                    }
                } else {
                    i2 += (int) jA0L;
                    if (j != j3 && i2 > j) {
                        i2 = (int) j;
                    }
                }
            } else {
                return new C158337bf();
            }
        }
        if (!z3) {
            return C158367bi.A00;
        }
        if (z != z2) {
            return z2 ? C158357bh.A00 : C158357bh.A01;
        }
        return null;
    }
}
