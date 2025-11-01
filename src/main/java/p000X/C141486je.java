package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6je */
/* loaded from: classes4.dex */
public final class C141486je {
    public final C273418w A01 = C273518x.A00(65687);
    public final C273418w A00 = C273318u.A00(67134);
    public final Map A02 = new LinkedHashMap();

    public static final void A00(C141486je c141486je, long j) {
        Map map = c141486je.A02;
        synchronized (map) {
            map.remove(Long.valueOf(j));
        }
    }

    public final C141496jf A01(FbUserSession fbUserSession, long j) {
        C141496jf c141496jf;
        C24750yX.A0G(fbUserSession, 1);
        Map map = this.A02;
        synchronized (map) {
            Long lValueOf = Long.valueOf(j);
            WeakReference weakReference = (WeakReference) map.get(lValueOf);
            if (weakReference != null && (c141496jf = (C141496jf) weakReference.get()) != null) {
                return c141496jf;
            }
            C141496jf c141496jf2 = new C141496jf(fbUserSession, this, (UserFlowLogger) this.A01.A00.get(), j);
            map.put(lValueOf, new WeakReference(c141496jf2));
            return c141496jf2;
        }
    }
}
