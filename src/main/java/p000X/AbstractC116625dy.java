package p000X;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: X.5dy */
/* loaded from: classes4.dex */
public abstract class AbstractC116625dy {
    public static final Map A02 = new EnumMap(EnumC116615dx.class);
    public static final Map A00 = new EnumMap(EnumC116635dz.class);
    public static final Map A01 = new EnumMap(EnumC116645e0.class);

    static {
        for (EnumC116615dx enumC116615dx : EnumC116615dx.values()) {
            A02.put(enumC116615dx, false);
        }
        for (EnumC116635dz enumC116635dz : EnumC116635dz.values()) {
            A00.put(enumC116635dz, -1);
        }
        for (EnumC116645e0 enumC116645e0 : EnumC116645e0.values()) {
            A01.put(enumC116645e0, -1L);
        }
        Map map = A02;
        map.put(EnumC116615dx.A0V, true);
        map.put(EnumC116615dx.A0P, true);
        map.put(EnumC116615dx.A1k, true);
        A00.put(EnumC116635dz.A03, 100);
    }

    public static final int A00(EnumC116635dz enumC116635dz) {
        Object obj = A00.get(enumC116635dz);
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A01(EnumC116615dx enumC116615dx, boolean z) {
        A02.put(enumC116615dx, Boolean.valueOf(z));
    }

    public static final boolean A02(EnumC116615dx enumC116615dx) {
        Boolean bool = true;
        return bool.equals(A02.get(enumC116615dx));
    }
}
