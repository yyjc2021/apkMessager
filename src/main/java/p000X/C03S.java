package p000X;

import java.util.Collections;
import java.util.Map;

/* renamed from: X.03S */
/* loaded from: classes.dex */
public abstract class C03S extends C0NO {
    public static final Map A01(C03R c03r) {
        C24750yX.A0G(c03r, 0);
        Map mapSingletonMap = Collections.singletonMap(c03r.first, c03r.second);
        C24750yX.A0C(mapSingletonMap);
        return mapSingletonMap;
    }

    public static final int A00(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
