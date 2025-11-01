package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.QUy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53653QUy {
    public static final int[] A00 = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Rl2 A00(InterfaceC56108Rw8 interfaceC56108Rw8, boolean z, boolean z2) {
        int i;
        int[] iArr;
        int length;
        long length2 = interfaceC56108Rw8.getLength();
        long j = OdexSchemeArtXdex.STATE_PGO_NEEDED;
        long j2 = -1;
        if (length2 != -1 && length2 <= OdexSchemeArtXdex.STATE_PGO_NEEDED) {
            j = length2;
        }
        int i2 = (int) j;
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(64);
        boolean z3 = false;
        int i3 = 0;
        boolean z4 = false;
        while (i3 < i2) {
            c6ojA0R.A0V(8);
            if (!interfaceC56108Rw8.Cgr(c6ojA0R.A02, 0, 8, true)) {
                break;
            }
            long jA0L = c6ojA0R.A0L();
            int iA06 = c6ojA0R.A06();
            if (jA0L == 1) {
                interfaceC56108Rw8.Cgq(c6ojA0R.A02, 8, 8);
                c6ojA0R.A0W(16);
                jA0L = c6ojA0R.A0K();
                i = 16;
            } else {
                if (jA0L == 0 && length2 != j2) {
                    jA0L = (length2 - interfaceC56108Rw8.B55()) + 8;
                }
                i = 8;
            }
            long j3 = i;
            if (jA0L >= j3) {
                i3 += i;
                if (iA06 != 1836019574) {
                    if (iA06 != 1836019558 && iA06 != 1836475768) {
                        if (iA06 == 1835295092) {
                            z4 = true;
                        }
                        if ((i3 + jA0L) - j3 >= i2) {
                            break;
                        }
                        int i4 = (int) (jA0L - j3);
                        i3 += i4;
                        if (iA06 == 1718909296) {
                            if (i4 < 8) {
                                return new RIT();
                            }
                            InterfaceC56108Rw8.A02(c6ojA0R, interfaceC56108Rw8, i4, 0);
                            int iA062 = c6ojA0R.A06();
                            if ((iA062 >>> 8) == 3368816 || (iA062 == 1751476579 && z2)) {
                                z4 = true;
                                c6ojA0R.A0Y(4);
                                int iA05 = c6ojA0R.A05() / 4;
                                if (!z4) {
                                    if (iA05 > 0) {
                                        iArr = new int[iA05];
                                        int i5 = 0;
                                        do {
                                            int iA063 = c6ojA0R.A06();
                                            iArr[i5] = iA063;
                                            if ((iA063 >>> 8) != 3368816 && (iA063 != 1751476579 || !z2)) {
                                                int[] iArr2 = A00;
                                                int i6 = 0;
                                                while (iArr2[i6] != iA063) {
                                                    i6++;
                                                    if (i6 >= 29) {
                                                        i5++;
                                                    }
                                                }
                                            }
                                        } while (i5 < iA05);
                                    } else {
                                        iArr = null;
                                    }
                                    RIU riu = new RIU();
                                    riu.A00 = (iArr == null || (length = iArr.length) == 0) ? RJt.A00 : new RJt(Arrays.copyOf(iArr, length));
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return riu;
                                }
                                z4 = true;
                            } else {
                                int[] iArr3 = A00;
                                int i7 = 0;
                                while (iArr3[i7] != iA062) {
                                    i7++;
                                    if (i7 >= 29) {
                                        break;
                                    }
                                }
                                z4 = true;
                                c6ojA0R.A0Y(4);
                                int iA052 = c6ojA0R.A05() / 4;
                                if (!z4) {
                                }
                                z4 = true;
                            }
                        } else if (i4 != 0) {
                            interfaceC56108Rw8.A81(i4);
                        }
                        j2 = -1;
                    } else {
                        z3 = true;
                        break;
                    }
                } else {
                    i2 += (int) jA0L;
                    if (length2 != j2 && i2 > length2) {
                        i2 = (int) length2;
                    }
                }
            } else {
                return new RIT();
            }
        }
        if (!z4) {
            return RIW.A00;
        }
        if (z != z3) {
            return z3 ? RIV.A00 : RIV.A01;
        }
        return null;
    }
}
