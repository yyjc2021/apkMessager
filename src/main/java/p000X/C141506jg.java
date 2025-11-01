package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6jg */
/* loaded from: classes4.dex */
public final class C141506jg {
    public final Map A00 = new LinkedHashMap();

    public static final void A00(C141506jg c141506jg, long j) {
        Map map = c141506jg.A00;
        synchronized (map) {
            map.remove(Long.valueOf(j));
        }
    }

    public final C141526ji A01(FbUserSession fbUserSession, long j) {
        C141526ji c141526ji;
        C24750yX.A0G(fbUserSession, 0);
        Map map = this.A00;
        synchronized (map) {
            Long lValueOf = Long.valueOf(j);
            WeakReference weakReference = (WeakReference) map.get(lValueOf);
            if (weakReference == null || (c141526ji = (C141526ji) weakReference.get()) == null) {
                c141526ji = new C141526ji(fbUserSession, this, (C141516jh) AbstractC272018e.A05(67544), j);
                map.put(lValueOf, new WeakReference(c141526ji));
            }
        }
        return c141526ji;
    }
}
