package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49592Gk {
    public final Map A00;
    public final Map A01;

    public C49592Gk(Map map) {
        this.A00 = new HashMap();
        this.A01 = map == null ? C05A.A0E() : map;
    }

    public final Object A00(Object obj) {
        C24750yX.A0G(obj, 0);
        Object obj2 = this.A01.get(obj);
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    public final void A01(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        this.A00.put(obj, obj2);
    }

    public C49592Gk() {
        this(null);
    }
}
