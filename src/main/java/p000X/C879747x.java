package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.47x */
/* loaded from: classes3.dex */
public final class C879747x {
    public boolean A00;
    public final Map A04 = new HashMap();
    public final C273418w A02 = C273518x.A00(131160);
    public final C273418w A03 = C273518x.A00(65663);
    public final C273418w A01 = C273318u.A00(99437);

    public static final C4MI A00(C879747x c879747x, String str) {
        Map map = c879747x.A04;
        C4MI c4mi = (C4MI) map.get(str);
        if (c4mi == null) {
            if (str != null) {
                C28051Cd c28051Cd = C4EW.A04;
                c4mi = new C4EW((FbSharedPreferences) c879747x.A03.A00.get(), str, false);
                map.put(str, c4mi);
            } else {
                c4mi = new C4MI();
            }
        }
        long jNow = ((InterfaceC17960lN) c879747x.A02.A00.get()).now();
        if (!(c4mi instanceof C4EW)) {
            c4mi.A00 = jNow;
            return c4mi;
        }
        C4EW c4ew = (C4EW) c4mi;
        ((C4MI) c4ew).A00 = jNow;
        C4EW.A00(c4ew, "/ts", jNow);
        return c4mi;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.47x) */
    public static final synchronized void A01(C879747x c879747x) {
        synchronized (c879747x) {
            if (!c879747x.A00) {
                C4ZG c4zgA00 = ((C89494Fl) c879747x.A01.A00.get()).A00();
                Map map = c879747x.A04;
                c4zgA00.BTz(map);
                map.size();
                c879747x.A00 = true;
            }
        }
    }
}
