package p000X;

import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.G9q */
/* loaded from: classes7.dex */
public final class C34153G9q {
    public final C273418w A00 = C273318u.A00(68887);
    public final Map A01 = C18N.A10();

    public final GRW A00(long j) {
        GRW grw;
        Map map = this.A01;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j));
            grw = weakReference != null ? (GRW) weakReference.get() : null;
        }
        return grw;
    }
}
