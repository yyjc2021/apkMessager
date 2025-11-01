package p000X;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.14r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C263214r {
    public Integer A00;
    public Map A01;

    public static void A01(C11Y c11y, C11Z c11z) throws IOException {
        int i;
        byte b = c11z.A00;
        short s = c11z.A01;
        if (b == 2) {
            c11y.A01 = Short.valueOf(s);
            return;
        }
        byte b2 = C11Y.A05[b];
        short s2 = c11y.A03;
        if (s <= s2 || (i = s - s2) > 15) {
            c11y.A00.write(b2);
            C11Y.A00(c11y, s << 1);
        } else {
            c11y.A00.write((byte) ((i << 4) | b2));
        }
        c11y.A03 = s;
    }

    public void A07(C11Y c11y) throws IOException {
        Map map;
        C11Z c11z;
        int i;
        int iIntValue = this.A00.intValue();
        c11y.A02.add(Short.valueOf(c11y.A03));
        c11y.A03 = (short) 0;
        switch (iIntValue) {
            case 0:
                map = this.A01;
                A05(c11y, AbstractC263014p.A0P, map);
                A03(c11y, AbstractC263014p.A0O, map);
                A05(c11y, AbstractC263014p.A01, map);
                A05(c11y, AbstractC263014p.A09, map);
                A02(c11y, AbstractC263014p.A0L, map);
                A04(c11y, AbstractC263014p.A0J, map);
                A04(c11y, AbstractC263014p.A0G, map);
                A03(c11y, AbstractC263014p.A07, map);
                A04(c11y, AbstractC263014p.A0E, map);
                A02(c11y, AbstractC263014p.A0I, map);
                A02(c11y, AbstractC263014p.A0H, map);
                A05(c11y, AbstractC263014p.A03, map);
                A03(c11y, AbstractC263014p.A02, map);
                C11Z c11z2 = AbstractC263014p.A0N;
                if (map.containsKey(c11z2) && map.get(c11z2) != null) {
                    A01(c11y, c11z2);
                    List list = (List) map.get(c11z2);
                    c11y.A01(list.size(), (byte) 8);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int iA01 = AnonymousClass001.A01(it.next());
                        C11Y.A00(c11y, (iA01 >> 31) ^ (iA01 << 1));
                    }
                }
                A03(c11y, AbstractC263014p.A05, map);
                A05(c11y, AbstractC263014p.A00, map);
                A04(c11y, AbstractC263014p.A0K, map);
                A06(c11y, AbstractC263014p.A06, map);
                A03(c11y, AbstractC263014p.A0M, map);
                A03(c11y, AbstractC263014p.A08, map);
                A05(c11y, AbstractC263014p.A0F, map);
                C11Z c11z3 = AbstractC263014p.A04;
                if (map.containsKey(c11z3) && map.get(c11z3) != null) {
                    A01(c11y, c11z3);
                    c11y.A00.write(((Number) map.get(c11z3)).byteValue());
                }
                A05(c11y, AbstractC263014p.A0A, map);
                A03(c11y, AbstractC263014p.A0B, map);
                A03(c11y, AbstractC263014p.A0C, map);
                c11z = AbstractC263014p.A0D;
                break;
            case 1:
                Map map2 = this.A01;
                A03(c11y, AbstractC263014p.A0m, map2);
                C11Z c11z4 = AbstractC263014p.A0h;
                if (!map2.containsKey(c11z4) || map2.get(c11z4) == null) {
                    throw AnonymousClass001.A0H("Required field 'GetIrisDiffs.lastSeqId' was not present!");
                }
                A01(c11y, c11z4);
                c11y.A02(AnonymousClass001.A07(map2.get(c11z4)));
                A02(c11y, AbstractC263014p.A0i, map2);
                A02(c11y, AbstractC263014p.A0c, map2);
                A03(c11y, AbstractC263014p.A0f, map2);
                A03(c11y, AbstractC263014p.A0k, map2);
                A02(c11y, AbstractC263014p.A0l, map2);
                A03(c11y, AbstractC263014p.A0d, map2);
                A03(c11y, AbstractC263014p.A0e, map2);
                A03(c11y, AbstractC263014p.A0j, map2);
                A05(c11y, AbstractC263014p.A0g, map2);
                A05(c11y, AbstractC263014p.A0n, map2);
                c11y.A00.write(0);
                List list2 = c11y.A02;
                c11y.A03 = ((Number) list2.get(AnonymousClass001.A05(list2))).shortValue();
                c11y.A03 = ((Number) list2.remove(AnonymousClass001.A05(list2))).shortValue();
            case 2:
            case 3:
            default:
                map = this.A01;
                A03(c11y, AbstractC263014p.A0p, map);
                A02(c11y, AbstractC263014p.A0q, map);
                c11z = AbstractC263014p.A0o;
                break;
            case 4:
                Map map3 = this.A01;
                A03(c11y, AbstractC263014p.A0R, map3);
                A03(c11y, AbstractC263014p.A0a, map3);
                A03(c11y, AbstractC263014p.A0Z, map3);
                C11Z c11z5 = AbstractC263014p.A0S;
                if (map3.containsKey(c11z5) && map3.get(c11z5) != null) {
                    A01(c11y, c11z5);
                    ((C263214r) map3.get(c11z5)).A07(c11y);
                }
                C11Z c11z6 = AbstractC263014p.A0W;
                if (map3.containsKey(c11z6) && map3.get(c11z6) != null) {
                    A01(c11y, c11z6);
                    ((C263214r) map3.get(c11z6)).A07(c11y);
                }
                A03(c11y, AbstractC263014p.A0V, map3);
                C11Z c11z7 = AbstractC263014p.A0U;
                if (map3.containsKey(c11z7) && map3.get(c11z7) != null) {
                    Iterator itA00 = A00(c11y, c11z7, map3, (byte) 11);
                    while (itA00.hasNext()) {
                        byte[] bArr = (byte[]) itA00.next();
                        int length = bArr.length;
                        C11Y.A00(c11y, length);
                        c11y.A00.write(bArr, 0, length);
                    }
                }
                C11Z c11z8 = AbstractC263014p.A0X;
                if (map3.containsKey(c11z8) && map3.get(c11z8) != null) {
                    Iterator itA002 = A00(c11y, c11z8, map3, (byte) 12);
                    while (itA002.hasNext()) {
                        ((C263214r) itA002.next()).A07(c11y);
                    }
                }
                C11Z c11z9 = AbstractC263014p.A0T;
                if (map3.containsKey(c11z9) && map3.get(c11z9) != null) {
                    Iterator itA003 = A00(c11y, c11z9, map3, (byte) 12);
                    while (itA003.hasNext()) {
                        ((C263214r) itA003.next()).A07(c11y);
                    }
                }
                A03(c11y, AbstractC263014p.A0b, map3);
                C11Z c11z10 = AbstractC263014p.A0Q;
                if (map3.containsKey(c11z10) && map3.get(c11z10) != null) {
                    A01(c11y, c11z10);
                    Map map4 = (Map) map3.get(c11z10);
                    int size = map4.size();
                    if (size == 0) {
                        i = 0;
                    } else {
                        C11Y.A00(c11y, size);
                        byte b = C11Y.A05[11];
                        i = (b << 4) | b;
                    }
                    c11y.A00.write((byte) i);
                    Iterator itA12 = AnonymousClass001.A12(map4);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        c11y.A03(AnonymousClass001.A0j(entryA13));
                        c11y.A03(AnonymousClass001.A0i(entryA13));
                    }
                }
                A06(c11y, AbstractC263014p.A0Y, map3);
                c11y.A00.write(0);
                List list22 = c11y.A02;
                c11y.A03 = ((Number) list22.get(AnonymousClass001.A05(list22))).shortValue();
                c11y.A03 = ((Number) list22.remove(AnonymousClass001.A05(list22))).shortValue();
        }
        if (map.containsKey(c11z) && map.get(c11z) != null) {
            A01(c11y, c11z);
            c11y.A03((String) map.get(c11z));
        }
        c11y.A00.write(0);
        List list222 = c11y.A02;
        c11y.A03 = ((Number) list222.get(AnonymousClass001.A05(list222))).shortValue();
        c11y.A03 = ((Number) list222.remove(AnonymousClass001.A05(list222))).shortValue();
    }

    public static Iterator A00(C11Y c11y, C11Z c11z, Map map, byte b) throws IOException {
        A01(c11y, c11z);
        List list = (List) map.get(c11z);
        c11y.A01(list.size(), b);
        return list.iterator();
    }

    public static void A02(C11Y c11y, C11Z c11z, Map map) throws IOException {
        if (!map.containsKey(c11z) || map.get(c11z) == null) {
            return;
        }
        A01(c11y, c11z);
        int iIntValue = ((Number) map.get(c11z)).intValue();
        C11Y.A00(c11y, (iIntValue >> 31) ^ (iIntValue << 1));
    }

    public static void A03(C11Y c11y, C11Z c11z, Map map) throws IOException {
        if (!map.containsKey(c11z) || map.get(c11z) == null) {
            return;
        }
        A01(c11y, c11z);
        c11y.A03((String) map.get(c11z));
    }

    public static void A04(C11Y c11y, C11Z c11z, Map map) throws IOException {
        int i;
        if (!map.containsKey(c11z) || map.get(c11z) == null) {
            return;
        }
        A01(c11y, c11z);
        boolean zBooleanValue = ((Boolean) map.get(c11z)).booleanValue();
        Short sh = c11y.A01;
        if (sh == null) {
            c11y.A00.write(zBooleanValue ? 1 : 2);
            return;
        }
        short sShortValue = sh.shortValue();
        int i2 = zBooleanValue ? 1 : 2;
        short s = c11y.A03;
        if (sShortValue <= s || (i = sShortValue - s) > 15) {
            c11y.A00.write(i2);
            C11Y.A00(c11y, (sShortValue >> 31) ^ (sShortValue << 1));
        } else {
            c11y.A00.write((byte) ((i << 4) | i2));
        }
        c11y.A03 = sShortValue;
        c11y.A01 = null;
    }

    public static void A05(C11Y c11y, C11Z c11z, Map map) throws IOException {
        if (!map.containsKey(c11z) || map.get(c11z) == null) {
            return;
        }
        A01(c11y, c11z);
        c11y.A02(((Number) map.get(c11z)).longValue());
    }

    public static void A06(C11Y c11y, C11Z c11z, Map map) throws IOException {
        if (!map.containsKey(c11z) || map.get(c11z) == null) {
            return;
        }
        A01(c11y, c11z);
        byte[] bArr = (byte[]) map.get(c11z);
        int length = bArr.length;
        C11Y.A00(c11y, length);
        c11y.A00.write(bArr, 0, length);
    }
}
