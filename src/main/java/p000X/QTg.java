package p000X;

import java.util.AbstractMap;

/* loaded from: classes10.dex */
public final class QTg {
    public static OLC A00(Object destMapField, Object srcMapField) {
        OLC olcA01 = (OLC) destMapField;
        AbstractMap abstractMap = (AbstractMap) srcMapField;
        if (!abstractMap.isEmpty()) {
            if (!olcA01.isMutable) {
                olcA01 = olcA01.A01();
            }
            if (!olcA01.isMutable) {
                throw AnonymousClass001.A0p();
            }
            if (!abstractMap.isEmpty()) {
                olcA01.putAll(abstractMap);
            }
        }
        return olcA01;
    }
}
