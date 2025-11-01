package p000X;

import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.8X8 */
/* loaded from: classes5.dex */
public final class C8X8 {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public C8X8(int i) {
    }

    public static final CS7 A00(C8X8 c8x8) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(AbstractC93724aA.A00(100), c8x8.A01);
        String str = c8x8.A02;
        if ((str == null || str.length() == 0) && (str = c8x8.A00) == null) {
            str = "";
        }
        mapA0w.put("session_id", str);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 3);
        CS7 cs7 = new CS7();
        cs7.A00 = mapA0w;
        cs7.A01 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cs7;
    }

    public C8X8() {
        this.A01 = "";
    }
}
