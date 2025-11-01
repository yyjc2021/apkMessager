package p000X;

import java.util.AbstractMap;

/* loaded from: classes10.dex */
public final class QTe {
    public static OLB A00(Object destMapField, Object srcMapField) {
        OLB olbA01 = (OLB) destMapField;
        AbstractMap abstractMap = (AbstractMap) srcMapField;
        if (!abstractMap.isEmpty()) {
            if (!olbA01.isMutable) {
                olbA01 = olbA01.A01();
            }
            if (!olbA01.isMutable) {
                throw AnonymousClass001.A0p();
            }
            if (!abstractMap.isEmpty()) {
                olbA01.putAll(abstractMap);
            }
        }
        return olbA01;
    }
}
