package p000X;

import com.facebook.darts.EventId;
import com.facebook.darts.SignalConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.Mcs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47132Mcs {
    public static final LinkedHashMap A00(String str) {
        try {
            C5I4 c5i4 = NFW.A0E;
            C5IV c5iv = C5IV.A01;
            C47R[] c47rArr = SignalConfig.A09;
            Map map = (Map) c5i4.A00(str, new C111075It(c5iv, OIR.A00));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                if (((SignalConfig) entryA13.getValue()).A04 != EventId.A1H) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
            return linkedHashMapA10;
        } catch (C79363mS unused) {
            return null;
        }
    }
}
