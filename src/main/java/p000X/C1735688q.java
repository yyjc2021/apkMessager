package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.88q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1735688q extends AbstractC50904Ogj {
    public final AtomicLong A00 = new AtomicLong(-1);

    public static final void A00(C1735688q c1735688q, double d, boolean z) {
        if (((AbstractC50904Ogj) c1735688q).A00 != null) {
            if (d > 1.0d) {
                d /= 100.0d;
            }
            if (d >= 0.0d) {
                long j = d < 0.25d ? 0L : d < 0.5d ? 25L : d < 0.75d ? 50L : d < 0.97d ? 75L : 100L;
                if (z && j == c1735688q.A00.getAndSet(j)) {
                    return;
                }
                C6Jh c6Jh = new C6Jh();
                c6Jh.A06("current_viewability", Long.valueOf(j));
                c1735688q.A01(c6Jh);
            }
        }
    }
}
