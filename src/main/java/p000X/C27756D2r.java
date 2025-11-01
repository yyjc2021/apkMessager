package p000X;

import java.util.Map;

/* renamed from: X.D2r */
/* loaded from: classes6.dex */
public final class C27756D2r {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public final Map A01 = C18N.A10();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.D2r) */
    public static final synchronized void A00(C27756D2r c27756D2r, long j, short s) {
        synchronized (c27756D2r) {
            Map map = c27756D2r.A01;
            Long lValueOf = Long.valueOf(j);
            Integer num = (Integer) map.get(lValueOf);
            if (num != null) {
                C273418w.A0C(c27756D2r.A00).markerEnd(499056641, num.intValue(), s);
            }
            map.remove(lValueOf);
        }
    }
}
