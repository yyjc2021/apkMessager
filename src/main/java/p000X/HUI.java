package p000X;

import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class HUI {
    public final Map A00 = AnonymousClass001.A0w();
    public final Set A01 = AnonymousClass001.A0x();

    public static void A00(HUI hui) {
        Map map = hui.A00;
        map.clear();
        Set<C36509HWk> set = hui.A01;
        for (C36509HWk c36509HWk : set) {
            map.put(c36509HWk.A00, c36509HWk);
        }
        set.clear();
    }
}
