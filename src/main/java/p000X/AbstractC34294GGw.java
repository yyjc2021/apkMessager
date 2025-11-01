package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.GGw */
/* loaded from: classes7.dex */
public abstract class AbstractC34294GGw {
    public static final Map A00 = C05A.A0E();

    public static final Map A00(C31762EsC c31762EsC, Map map, int i) {
        if (map == null) {
            map = A00;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (AnonymousClass001.A01(entryA13.getKey()) != i) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return C05A.A0B(linkedHashMapA10, C18N.A17(Integer.valueOf(i), c31762EsC));
    }
}
