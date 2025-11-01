package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77543iv {
    public final C0M4 A00 = new C271818c(65663);
    public final C77553iw A01 = new C77553iw(this);
    public final Map A02 = Collections.synchronizedMap(new HashMap());
    public volatile boolean A03;

    public static void A00(C77543iv c77543iv) {
        if (c77543iv.A03) {
            return;
        }
        synchronized (c77543iv) {
            if (!c77543iv.A03) {
                Iterator it = AbstractC42381tc.A00.iterator();
                while (it.hasNext()) {
                    C28051Cd c28051CdA01 = ((C28991He) AbstractC272018e.A05(69206)).A01((String) it.next());
                    c77543iv.A02.put(c28051CdA01, Boolean.valueOf(((FbSharedPreferences) c77543iv.A00.get()).Ac7(c28051CdA01, true)));
                }
                c77543iv.A03 = true;
            }
        }
    }

    public synchronized void A01(String str, boolean z) {
        C28051Cd c28051CdA01 = ((C28991He) AbstractC272018e.A05(69206)).A01(str);
        Map map = this.A02;
        if (!map.containsKey(c28051CdA01) || z != AnonymousClass001.A1U(map.get(c28051CdA01))) {
            C77553iw c77553iw = this.A01;
            synchronized (c77553iw) {
                try {
                    C48c c48cA0V = C18P.A0V(c77553iw.A01.A00);
                    c48cA0V.Co4((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A00().A06("count/").A06(str));
                    c48cA0V.commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C18N.A1I(C18P.A0V(this.A00), c28051CdA01, z);
            Boolean boolValueOf = Boolean.valueOf(z);
            try {
                A00(this);
                map.put(c28051CdA01, boolValueOf);
            } catch (Throwable th2) {
            }
        }
    }
}
