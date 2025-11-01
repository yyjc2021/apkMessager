package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34631eO {
    public final C273418w A00;
    public final long A01;
    public final AtomicLong A02;

    public C34631eO(long j) {
        this.A01 = j;
        this.A02 = new AtomicLong();
        this.A00 = C273518x.A00(65750);
    }

    public final boolean A00() {
        long jNow = ((C0Js) this.A00.A00.get()).now();
        AtomicLong atomicLong = this.A02;
        if (jNow - atomicLong.get() < this.A01) {
            return true;
        }
        atomicLong.set(jNow);
        return false;
    }

    public C34631eO() {
        this(500L);
    }
}
