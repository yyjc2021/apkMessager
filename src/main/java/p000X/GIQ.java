package p000X;

import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GIQ {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = AbstractC93734aB.A0W();
    public final HashMap A02 = AnonymousClass001.A0w();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.GIQ) */
    public static final synchronized void A00(GIQ giq, int i) {
        synchronized (giq) {
            Integer numValueOf = Integer.valueOf(i);
            HashMap map = giq.A02;
            if (map.containsKey(numValueOf)) {
                C273418w.A07(giq.A00).A05((Runnable) map.get(numValueOf));
                map.remove(numValueOf);
            }
        }
    }
}
