package p000X;

import java.util.HashMap;
import java.util.List;

/* renamed from: X.Hfn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36937Hfn {
    public static final C36924Hfa A00(C36935Hfl c36935Hfl, List list) {
        C36532HXk c36532HXk;
        JP0 jp0;
        C40830JUh c40830JUh;
        C24750yX.A0G(c36935Hfl, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (C40748JQs c40748JQs : c36935Hfl.A00) {
            String str = c40748JQs.A01;
            if (str != null && (c36532HXk = c40748JQs.A00) != null && (jp0 = c36532HXk.A00) != null && (c40830JUh = jp0.A00) != null) {
                mapA0w.put(str, HYD.A01(null, c40830JUh, list));
            }
        }
        return new C36924Hfa(mapA0w);
    }
}
