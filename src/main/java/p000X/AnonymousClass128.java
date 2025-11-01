package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.128, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass128 extends AnonymousClass121 {
    public AnonymousClass128() {
        super("lt");
    }

    public void A04(AnonymousClass127 anonymousClass127, long j) {
        long j2;
        AtomicLong atomicLong = (AtomicLong) A01(anonymousClass127);
        if (j <= 0) {
            return;
        }
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, j2 == 0 ? j : (long) ((j2 * 0.8d) + (j * 0.2d))));
    }
}
