package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* renamed from: X.P7n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51872P7n extends AbstractC51877P7s {
    public static BigDecimal A00(char[] cArr, int i, int i2, int i3, int i4, int i5, boolean z) {
        BigInteger bigIntegerNegate;
        BigInteger bigIntegerA01;
        int i6 = (i4 - i2) - 1;
        int i7 = i4 - i3;
        int i8 = i2 - i;
        TreeMap treeMapA02 = null;
        if (i8 <= 0) {
            bigIntegerNegate = BigInteger.ZERO;
        } else if (i8 > 400) {
            treeMapA02 = C54030Qma.A02();
            C54030Qma.A03(treeMapA02, i, i2);
            bigIntegerNegate = C53804Qbb.A00(treeMapA02, cArr, i, i2);
        } else {
            bigIntegerNegate = C53804Qbb.A01(cArr, i, i2);
        }
        if (i6 > 0) {
            if (i7 > 400) {
                if (treeMapA02 == null) {
                    treeMapA02 = C54030Qma.A02();
                }
                C54030Qma.A03(treeMapA02, i3, i4);
                bigIntegerA01 = C53804Qbb.A00(treeMapA02, cArr, i3, i4);
            } else {
                bigIntegerA01 = C53804Qbb.A01(cArr, i3, i4);
            }
            if (bigIntegerNegate.signum() != 0) {
                bigIntegerA01 = C54087QoM.A05(bigIntegerNegate, C54030Qma.A00(treeMapA02, i6)).add(bigIntegerA01);
            }
            bigIntegerNegate = bigIntegerA01;
        }
        if (z) {
            bigIntegerNegate = bigIntegerNegate.negate();
        }
        return new BigDecimal(bigIntegerNegate, -i5);
    }
}
