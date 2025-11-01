package p000X;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.3K5 */
/* loaded from: classes2.dex */
public abstract class C3K5 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00c8  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.3i9] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.3i9] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.1kx] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.2L6] */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.2L6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC38141kx A00(Object obj) throws NumberFormatException {
        double dDoubleValue;
        ?? c77173i9 = 0;
        c77173i9 = 0;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            Iterator itA12 = AnonymousClass001.A12((Map) obj);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strValueOf = String.valueOf(entryA13.getKey());
                AbstractC38141kx abstractC38141kxA00 = A00(entryA13.getValue());
                if (abstractC38141kxA00 != null) {
                    if (c77173i9 == 0) {
                        c77173i9 = new C2L6(C38941mF.A00);
                    }
                    c77173i9.A0i(abstractC38141kxA00, strValueOf);
                }
            }
        } else {
            if (!(obj instanceof Collection)) {
                if (!(obj instanceof Integer)) {
                    if (obj instanceof Float) {
                        dDoubleValue = Double.parseDouble(String.valueOf(obj));
                    } else if (obj instanceof Double) {
                        Number number = (Number) obj;
                        if (number != null) {
                            dDoubleValue = number.doubleValue();
                        }
                    } else if (!(obj instanceof Byte)) {
                        if (obj instanceof Short) {
                            Number number2 = (Number) obj;
                            if (number2 != null) {
                                short sShortValue = number2.shortValue();
                                C36t c36t = new C36t();
                                c36t._value = sShortValue;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c36t;
                            }
                        } else {
                            if (!(obj instanceof Long)) {
                                return obj instanceof Boolean ? AnonymousClass001.A1U(obj) ? C77863jZ.A01 : C77863jZ.A00 : C2R9.A00(String.valueOf(obj));
                            }
                            Number number3 = (Number) obj;
                            if (number3 != null) {
                                return new C2L9(number3.longValue());
                            }
                        }
                    }
                    return new C110555Gj(dDoubleValue);
                }
                Number number4 = (Number) obj;
                if (number4 != null) {
                    return C2R8.A00(number4.intValue());
                }
                return C105504xM.A00;
            }
            for (Object obj2 : (Collection) obj) {
                AbstractC38141kx abstractC38141kxA002 = A00(obj2);
                if (obj2 != null) {
                    if (c77173i9 == 0) {
                        c77173i9 = new C77173i9(C38941mF.A00);
                    }
                    c77173i9.A0h(abstractC38141kxA002);
                }
            }
        }
        return c77173i9;
    }

    public static HashMap A01(Map map) {
        AbstractC38141kx abstractC38141kxA00;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null && !map.isEmpty()) {
            mapA0w.put(ECE.A00(85), map);
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        String string = "{}";
        if (!mapA0w.isEmpty() && (abstractC38141kxA00 = A00(mapA0w)) != null) {
            string = abstractC38141kxA00.toString();
        }
        mapA0w2.put("params", string);
        return mapA0w2;
    }
}
