package p000X;

import java.util.HashMap;

/* renamed from: X.8eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC180488eH {
    public static final boolean A00(C179938d4 c179938d4, String str, HashMap map) {
        Boolean bool = (Boolean) map.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zBaS = c179938d4.A00.A00.BaS(str);
        map.put(str, Boolean.valueOf(zBaS));
        return zBaS;
    }
}
