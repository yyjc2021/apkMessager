package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.61X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61X {
    public final Map A00 = new HashMap();

    public final synchronized C5O2 A00(String str) {
        C5O2 c5o2;
        C24750yX.A0G(str, 0);
        Map map = this.A00;
        c5o2 = (C5O2) map.get(str);
        if (c5o2 == null) {
            c5o2 = new C5O2(str);
            map.put(str, c5o2);
        }
        return c5o2;
    }
}
