package p000X;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.8Qe, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Qe {
    public static C8Qe A02;
    public static final C8Qf A03 = new C8Qf();
    public final long A00;
    public final AtomicLong A01;

    public C8Qe(AtomicLong atomicLong, long j) {
        this.A00 = j;
        this.A01 = atomicLong;
    }

    public static final synchronized C8Qe A00() {
        C8Qe c8Qe;
        synchronized (A03) {
            c8Qe = A02;
            if (c8Qe == null) {
                c8Qe = new C8Qe(new AtomicLong(1L), new Random().nextLong());
                A02 = c8Qe;
            }
            if (c8Qe == null) {
                C24750yX.A0K(c8Qe, "null cannot be cast to non-null type com.facebook.battery.session.BatterySessionInstance");
                throw C0RU.createAndThrow();
            }
        }
        return c8Qe;
    }
}
