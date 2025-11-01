package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1KU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1KU {
    public static C1KU A04;
    public C0NH A00;
    public boolean A03;
    public Map A02 = new HashMap();
    public Map A01 = new HashMap();

    public C1KU(C0NH c0nh) {
        this.A03 = false;
        if (c0nh == null) {
            this.A00 = new C1KV();
        } else {
            this.A00 = c0nh;
            this.A03 = true;
        }
    }

    @NeverInline
    public static void A00(C0NH c0nh, String str, Throwable th, int i) {
        String message = th.getMessage();
        if (message == null) {
            message = "No Message supplied by the error";
        }
        c0nh.softReport(AbstractC10760Rg.A13("MobileBoost | ", str, " | ", C1M8.A00(i), " | ", message), th);
    }

    @NeverInline
    public static void A01(C48K c48k, Map map) {
        if (c48k.A02() != -1) {
            int iA01 = 1;
            if (map.containsKey(c48k) && map.get(c48k) != null) {
                iA01 = AnonymousClass001.A01(map.get(c48k)) + 1;
            }
            C18N.A1N(c48k, map, iA01);
        }
    }

    public void A02(C48K c48k) {
        int i;
        if (c48k == null || c48k.A02() == -1) {
            return;
        }
        synchronized (c48k) {
            i = c48k.A00;
        }
        if (i != 0) {
            if (c48k.A01 == null) {
                c48k.A01 = new C1MJ();
            }
            Map map = this.A01;
            if (map.containsKey(c48k) && map.get(c48k) != null && 5 < AnonymousClass001.A01(map.get(c48k))) {
                map.get(c48k);
                synchronized (c48k) {
                }
            }
            Map map2 = this.A02;
            if (!map2.containsKey(c48k) || map2.get(c48k) == null || 5 >= AnonymousClass001.A01(map2.get(c48k))) {
                return;
            }
            map2.get(c48k);
            synchronized (c48k) {
            }
        }
    }

    @NeverInline
    public void A03(C48K c48k, Throwable th) {
        int iA02;
        if (c48k != null) {
            iA02 = c48k.A02();
            if (iA02 != -1) {
                A01(c48k, this.A01);
            }
        } else {
            C1L8 c1l8 = C1L8.A00;
            iA02 = -1;
        }
        A00(this.A00, "BoosterFailsReleaseWithException", th, iA02);
    }
}
