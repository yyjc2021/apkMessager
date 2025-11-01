package p000X;

import java.math.BigInteger;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: X.Qma, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54030Qma {
    public static final BigInteger A00 = BigInteger.valueOf(5);
    public static final BigInteger A02 = BigInteger.valueOf(10000000000000000L);
    public static final BigInteger A01 = BigInteger.valueOf(152587890625L);
    public static final BigInteger[] A03 = {BigInteger.ONE, BigInteger.TEN, BigInteger.valueOf(100), BigInteger.valueOf(1000), BigInteger.valueOf(10000), BigInteger.valueOf(100000), BigInteger.valueOf(1000000), BigInteger.valueOf(10000000), BigInteger.valueOf(100000000), BigInteger.valueOf(1000000000), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L)};

    public static BigInteger A00(NavigableMap navigableMap, int i) {
        BigInteger[] bigIntegerArr = A03;
        if (i < 16) {
            return bigIntegerArr[i];
        }
        if (navigableMap == null) {
            return A00.pow(i).shiftLeft(i);
        }
        Map.Entry entryFloorEntry = navigableMap.floorEntry(Integer.valueOf(i));
        int iA0G = AbstractC50864Ofz.A0G(entryFloorEntry);
        BigInteger bigInteger = (BigInteger) entryFloorEntry.getValue();
        return iA0G != i ? C54087QoM.A05(bigInteger, A00(navigableMap, i - iA0G)) : bigInteger;
    }

    public static BigInteger A01(NavigableMap navigableMap, int i) {
        int i2 = i & (-16);
        Map.Entry entryFloorEntry = navigableMap.floorEntry(Integer.valueOf(i2));
        int iA0G = AbstractC50864Ofz.A0G(entryFloorEntry);
        BigInteger bigInteger = (BigInteger) entryFloorEntry.getValue();
        if (iA0G == i2) {
            return bigInteger;
        }
        int i3 = i2 - iA0G;
        Integer numValueOf = Integer.valueOf(i3);
        BigInteger bigIntegerA01 = (BigInteger) navigableMap.get(numValueOf);
        if (bigIntegerA01 == null) {
            bigIntegerA01 = A01(navigableMap, i3);
            navigableMap.put(numValueOf, bigIntegerA01);
        }
        return C54087QoM.A05(bigInteger, bigIntegerA01);
    }

    public static TreeMap A02() {
        TreeMap treeMap = new TreeMap();
        treeMap.put(AbstractC93734aB.A10(), BigInteger.ONE);
        treeMap.put(16, A02);
        return treeMap;
    }

    public static void A03(NavigableMap navigableMap, int i, int i2) {
        int i3 = i2 - i;
        if (i3 > 18) {
            int i4 = i2 - (((i3 + 31) >>> 5) << 4);
            int i5 = i2 - i4;
            Integer numValueOf = Integer.valueOf(i5);
            if (navigableMap.containsKey(numValueOf)) {
                return;
            }
            A03(navigableMap, i, i4);
            A03(navigableMap, i4, i2);
            navigableMap.put(numValueOf, A01(navigableMap, i5));
        }
    }
}
