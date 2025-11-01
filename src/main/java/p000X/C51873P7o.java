package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* renamed from: X.P7o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51873P7o extends AbstractC51877P7s {
    public static BigDecimal A00(CharSequence charSequence, int i, int i2, int i3, int i4, int i5, boolean z) {
        BigInteger bigIntegerNegate;
        BigInteger bigIntegerA00;
        int i6 = (i4 - i2) - 1;
        int i7 = i4 - i3;
        int i8 = i2 - i;
        TreeMap treeMapA02 = null;
        if (i8 <= 0) {
            bigIntegerNegate = BigInteger.ZERO;
        } else if (i8 > 400) {
            treeMapA02 = C54030Qma.A02();
            C54030Qma.A03(treeMapA02, i, i2);
            bigIntegerNegate = C53805Qbc.A01(charSequence, treeMapA02, i, i2);
        } else {
            bigIntegerNegate = C53805Qbc.A00(charSequence, i, i2);
        }
        if (i6 > 0) {
            if (i7 > 400) {
                if (treeMapA02 == null) {
                    treeMapA02 = C54030Qma.A02();
                }
                C54030Qma.A03(treeMapA02, i3, i4);
                bigIntegerA00 = C53805Qbc.A01(charSequence, treeMapA02, i3, i4);
            } else {
                bigIntegerA00 = C53805Qbc.A00(charSequence, i3, i4);
            }
            if (bigIntegerNegate.signum() != 0) {
                bigIntegerA00 = C54087QoM.A05(bigIntegerNegate, C54030Qma.A00(treeMapA02, i6)).add(bigIntegerA00);
            }
            bigIntegerNegate = bigIntegerA00;
        }
        if (z) {
            bigIntegerNegate = bigIntegerNegate.negate();
        }
        return new BigDecimal(bigIntegerNegate, -i5);
    }
}
