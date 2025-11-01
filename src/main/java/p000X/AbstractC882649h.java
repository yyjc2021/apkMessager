package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.49h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC882649h {
    public Map A00;

    public void A00(int i) {
        A01(Integer.valueOf(i), "span_size");
    }

    public void A01(Object obj, String str) {
        Map mapSynchronizedMap = this.A00;
        if (mapSynchronizedMap == null) {
            mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
            this.A00 = mapSynchronizedMap;
            if (mapSynchronizedMap == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
        }
        mapSynchronizedMap.put(str, obj);
    }

    public void A02(boolean z) {
        A01(Boolean.valueOf(z), "is_sticky");
    }
}
