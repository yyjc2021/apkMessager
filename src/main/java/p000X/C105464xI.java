package p000X;

import java.util.TreeMap;

/* renamed from: X.4xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105464xI {
    public static final EnumC39391nP[] A04;
    public long A00;
    public C105464xI A01;
    public TreeMap A02;
    public final Object[] A03 = new Object[16];

    static {
        EnumC39391nP[] enumC39391nPArr = new EnumC39391nP[16];
        A04 = enumC39391nPArr;
        EnumC39391nP[] enumC39391nPArrValues = EnumC39391nP.values();
        System.arraycopy(enumC39391nPArrValues, 1, enumC39391nPArr, 1, Math.min(15, enumC39391nPArrValues.length - 1));
    }

    private final void A00(int i, Object obj, Object obj2) {
        TreeMap treeMap = this.A02;
        if (treeMap == null) {
            treeMap = new TreeMap();
            this.A02 = treeMap;
        }
        if (obj != null) {
            treeMap.put(Integer.valueOf(i + i + 1), obj);
        }
        if (obj2 != null) {
            this.A02.put(Integer.valueOf(i + i), obj2);
        }
    }

    public C105464xI A01(EnumC39391nP enumC39391nP, int i) {
        if (i < 16) {
            long jOrdinal = enumC39391nP.ordinal();
            if (i > 0) {
                jOrdinal <<= i << 2;
            }
            this.A00 |= jOrdinal;
            return null;
        }
        C105464xI c105464xI = new C105464xI();
        this.A01 = c105464xI;
        c105464xI.A00 |= enumC39391nP.ordinal();
        return c105464xI;
    }

    public C105464xI A02(EnumC39391nP enumC39391nP, Object obj, int i) {
        if (i >= 16) {
            C105464xI c105464xI = new C105464xI();
            this.A01 = c105464xI;
            c105464xI.A03[0] = obj;
            c105464xI.A00 = enumC39391nP.ordinal() | c105464xI.A00;
            return c105464xI;
        }
        this.A03[i] = obj;
        long jOrdinal = enumC39391nP.ordinal();
        if (i > 0) {
            jOrdinal <<= i << 2;
        }
        this.A00 = jOrdinal | this.A00;
        return null;
    }

    public C105464xI A03(EnumC39391nP enumC39391nP, Object obj, Object obj2, int i) {
        if (i >= 16) {
            C105464xI c105464xI = new C105464xI();
            this.A01 = c105464xI;
            c105464xI.A00 = enumC39391nP.ordinal() | c105464xI.A00;
            c105464xI.A00(0, obj, obj2);
            return this.A01;
        }
        long jOrdinal = enumC39391nP.ordinal();
        if (i > 0) {
            jOrdinal <<= i << 2;
        }
        this.A00 = jOrdinal | this.A00;
        A00(i, obj, obj2);
        return null;
    }

    public C105464xI A04(EnumC39391nP enumC39391nP, Object obj, Object obj2, Object obj3, int i) {
        if (i >= 16) {
            C105464xI c105464xI = new C105464xI();
            this.A01 = c105464xI;
            c105464xI.A03[0] = obj;
            c105464xI.A00 = enumC39391nP.ordinal() | c105464xI.A00;
            c105464xI.A00(0, obj2, obj3);
            return this.A01;
        }
        this.A03[i] = obj;
        long jOrdinal = enumC39391nP.ordinal();
        if (i > 0) {
            jOrdinal <<= i << 2;
        }
        this.A00 = jOrdinal | this.A00;
        A00(i, obj2, obj3);
        return null;
    }
}
