package p000X;

import java.util.AbstractMap;

/* renamed from: X.QTb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53616QTb {
    public static OLA A00(Object destMapField, Object srcMapField) {
        OLA olaA01 = (OLA) destMapField;
        AbstractMap abstractMap = (AbstractMap) srcMapField;
        if (!abstractMap.isEmpty()) {
            if (!olaA01.isMutable) {
                olaA01 = olaA01.A01();
            }
            if (!olaA01.isMutable) {
                throw AnonymousClass001.A0p();
            }
            if (!abstractMap.isEmpty()) {
                olaA01.putAll(abstractMap);
            }
        }
        return olaA01;
    }
}
