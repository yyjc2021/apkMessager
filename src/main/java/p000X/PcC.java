package p000X;

import java.util.Date;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PcC extends AbstractC52746Psg {
    public long A00;
    public long[] A01;
    public long[] A02;

    public PcC() {
        super.A00 = new RIY();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = -9223372036854775807L;
        this.A02 = new long[0];
        this.A01 = new long[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A00(C6OJ c6oj, int i) {
        Object objA0w;
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(c6oj.A0K()));
        }
        if (i == 1) {
            return Boolean.valueOf(AbstractC93754aD.A1T(c6oj.A0B(), 1));
        }
        if (i == 2) {
            return A01(c6oj);
        }
        if (i == 3) {
            objA0w = AnonymousClass001.A0w();
            while (true) {
                String strA01 = A01(c6oj);
                int iA0B = c6oj.A0B();
                if (iA0B == 9) {
                    break;
                }
                Object objA00 = A00(c6oj, iA0B);
                if (objA00 != null) {
                    objA0w.put(strA01, objA00);
                }
            }
        } else {
            if (i == 8) {
                return A02(c6oj);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(c6oj.A0K()));
                c6oj.A0Y(2);
                return date;
            }
            int iA0E = c6oj.A0E();
            objA0w = AnonymousClass001.A0u(iA0E);
            for (int i2 = 0; i2 < iA0E; i2++) {
                Object objA002 = A00(c6oj, c6oj.A0B());
                if (objA002 != null) {
                    objA0w.add(objA002);
                }
            }
        }
        return objA0w;
    }

    public static String A01(C6OJ c6oj) {
        int iA0G = c6oj.A0G();
        int i = c6oj.A01;
        c6oj.A0Y(iA0G);
        return new String(c6oj.A02, i, iA0G);
    }

    public static HashMap A02(C6OJ c6oj) {
        int iA0E = c6oj.A0E();
        HashMap map = new HashMap(iA0E);
        for (int i = 0; i < iA0E; i++) {
            String strA01 = A01(c6oj);
            Object objA00 = A00(c6oj, c6oj.A0B());
            if (objA00 != null) {
                map.put(strA01, objA00);
            }
        }
        return map;
    }
}
