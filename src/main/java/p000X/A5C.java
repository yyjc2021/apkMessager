package p000X;

import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public abstract class A5C {
    public static double A00(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0.0d;
        }
        return Math.max(i, i2) / Math.min(i, i2);
    }

    public static C207249sY A01(C174378Ce c174378Ce, C174378Ce c174378Ce2, C174378Ce c174378Ce3, C174378Ce c174378Ce4, C174378Ce c174378Ce5, List list, List list2, List list3, int i, boolean z) {
        HashSet hashSetA0x;
        int i2;
        C174378Ce c174378Ce6 = c174378Ce3;
        C174378Ce c174378CeA03 = null;
        if (i > 0) {
            i2 = (int) (i * 0.85d);
            hashSetA0x = AnonymousClass001.A0x();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C174378Ce c174378Ce7 = (C174378Ce) it.next();
                C174378Ce c174378Ce8 = c174378Ce7;
                C174378Ce c174378CeA01 = AbstractC174778Dv.A01(c174378Ce7, c174378Ce);
                if (c174378CeA01 != null) {
                    c174378Ce8 = c174378CeA01;
                }
                if (c174378Ce8.A01 * c174378Ce8.A00 >= i2) {
                    hashSetA0x.add(Double.valueOf(A00(c174378Ce7.A01, c174378Ce7.A00)));
                }
            }
        } else {
            hashSetA0x = null;
            i2 = 0;
        }
        C174378Ce c174378CeA032 = A03(c174378Ce2, c174378Ce, list, hashSetA0x, 0.0d);
        if (c174378CeA032 == null && (c174378CeA032 = A03(c174378Ce2, c174378Ce, list, null, 0.0d)) == null) {
            throw AnonymousClass001.A0P("No valid preview size");
        }
        double dA00 = A00(c174378CeA032.A01, c174378CeA032.A00);
        if (i > 0) {
            double dSqrt = Math.sqrt(i2 / dA00);
            c174378Ce6 = new C174378Ce((int) (dA00 * dSqrt), (int) dSqrt);
        }
        C174378Ce c174378CeA033 = A03(c174378Ce6, c174378Ce, list2, null, dA00);
        if (c174378CeA033 == null) {
            throw AnonymousClass001.A0P("No valid photo size");
        }
        if (z) {
            c174378CeA03 = A02(c174378CeA032, c174378Ce, c174378Ce5);
        } else if (list3 != null) {
            c174378CeA03 = A03(c174378Ce4, c174378Ce, list3, null, dA00);
            if (c174378CeA03 == null) {
                c174378CeA03 = c174378CeA032;
            } else {
                Iterator it2 = list3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (c174378CeA032.A00((C174378Ce) it2.next())) {
                            break;
                        }
                    } else if (list.contains(c174378CeA03)) {
                        c174378CeA032 = c174378CeA03;
                    }
                }
            }
        }
        return new C207249sY(c174378CeA032, c174378CeA033, c174378CeA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007e A[PHI: r1 r2
      0x007e: PHI (r1v2 int) = (r1v1 int), (r1v14 int) binds: [B:95:0x007a, B:63:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r2v1 int) = (r2v0 int), (r2v9 int) binds: [B:95:0x007a, B:63:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C174378Ce A02(C174378Ce c174378Ce, C174378Ce c174378Ce2, C174378Ce c174378Ce3) {
        double d;
        double d2;
        int i;
        int i2;
        double d3;
        double d4;
        int i3;
        double d5;
        double d6;
        if (c174378Ce3 != null && (c174378Ce3.A00 == -1 || c174378Ce3.A01 == -1)) {
            c174378Ce3 = null;
        }
        int i4 = c174378Ce2.A01;
        int i5 = c174378Ce2.A00;
        if (i4 <= i5) {
            c174378Ce2 = new C174378Ce(i5, i4);
        }
        if (c174378Ce3 != null) {
            int i6 = c174378Ce.A01 * c174378Ce.A00;
            int i7 = c174378Ce3.A01;
            int i8 = c174378Ce3.A00;
            if (i6 <= i7 * i8) {
                i7 = c174378Ce.A01;
                i8 = c174378Ce.A00;
                if (i7 > i8) {
                    c174378Ce3 = c174378Ce;
                }
            } else if (i7 <= i8) {
                c174378Ce3 = new C174378Ce(i8, i7);
            }
        }
        int i9 = c174378Ce3.A01;
        if (i9 == 0 || (i3 = c174378Ce3.A00) == 0) {
            d = 0.0d;
        } else {
            if (i9 > i3) {
                d5 = i9;
                d6 = i3;
            } else {
                d5 = i3;
                d6 = i9;
            }
            d = d5 / d6;
        }
        int i10 = c174378Ce2.A01;
        if (i10 == 0 || (i2 = c174378Ce2.A00) == 0) {
            d2 = 0.0d;
        } else {
            if (i10 > i2) {
                d3 = i10;
                d4 = i2;
            } else {
                d3 = i2;
                d4 = i10;
            }
            d2 = d3 / d4;
        }
        if (d > d2) {
            i = c174378Ce3.A00;
            i9 = (int) (i * d2);
        } else {
            i = (int) (i9 / d2);
        }
        int i11 = i9 % 16;
        int i12 = i9 - i11;
        if (i11 >= 8) {
            i12 = i9 + (16 - i11);
        }
        int i13 = i % 16;
        int i14 = i - i13;
        if (i13 >= 8) {
            i14 = (16 - i13) + i;
        }
        return new C174378Ce(i12, i14);
    }

    public static C174378Ce A03(C174378Ce c174378Ce, C174378Ce c174378Ce2, List list, Set set, double d) {
        int i;
        int i2 = c174378Ce.A01;
        if (i2 <= 0 || (i = c174378Ce.A00) <= 0) {
            i2 = c174378Ce2.A01;
            i = c174378Ce2.A00;
        }
        C174378Ce c174378Ce3 = null;
        if (list != null) {
            int iMax = Math.max(i2, i);
            int iMin = Math.min(i2, i);
            if (d <= 0.0d) {
                d = A00(i2, i);
            }
            Iterator it = list.iterator();
            double d2 = Double.MAX_VALUE;
            boolean z = false;
            while (it.hasNext()) {
                C174378Ce c174378Ce4 = (C174378Ce) it.next();
                int i3 = c174378Ce4.A01;
                int i4 = c174378Ce4.A00;
                int iMax2 = Math.max(i3, i4);
                int iMin2 = Math.min(i3, i4);
                double dA00 = A00(i3, i4);
                if (set == null || set.isEmpty() || set.contains(Double.valueOf(dA00))) {
                    if (iMax2 == iMax && iMin2 == iMin && Math.abs(dA00 - d) <= 0.001d) {
                        return c174378Ce4;
                    }
                    double dAbs = Math.abs(d - dA00);
                    double d3 = dAbs - d2;
                    if (d3 <= 0.001d) {
                        if (Math.abs(d3) > 0.001d) {
                            d2 = dAbs;
                            c174378Ce3 = null;
                            z = false;
                        }
                        if (iMax2 < iMax || iMin2 < iMin) {
                            if (!z && (c174378Ce3 == null || Long.signum((i3 * i4) - (c174378Ce3.A01 * c174378Ce3.A00)) > 0)) {
                                c174378Ce3 = c174378Ce4;
                            }
                        } else if (z) {
                            Preconditions.checkNotNull(c174378Ce3);
                            if (Long.signum((i3 * i4) - (c174378Ce3.A01 * c174378Ce3.A00)) < 0) {
                                c174378Ce3 = c174378Ce4;
                            }
                        } else {
                            c174378Ce3 = c174378Ce4;
                            z = true;
                        }
                    }
                }
            }
        }
        return c174378Ce3;
    }
}
