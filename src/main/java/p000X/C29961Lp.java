package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29961Lp {
    public final AwakeTimeSinceBootClock A00;
    public final ReentrantLock A01 = new ReentrantLock();

    public C29961Lp(AwakeTimeSinceBootClock awakeTimeSinceBootClock) {
        this.A00 = awakeTimeSinceBootClock;
    }

    public void A00(C0FE c0fe) {
        long jNowNanos;
        AbstractC28911Gu.A04("qpl.InstrumentedLock(%s).lock()", "quick_event_lock");
        if (c0fe == null) {
            jNowNanos = 0;
        } else {
            try {
                jNowNanos = this.A00.nowNanos();
            } finally {
                AbstractC28911Gu.A00();
            }
        }
        this.A01.lock();
        if (c0fe != null) {
            c0fe.A0K.addAndGet(this.A00.nowNanos() - jNowNanos);
        }
    }

    public void A01(C0FE c0fe) {
        long jNowNanos;
        AbstractC28911Gu.A04("qpl.InstrumentedLock(%s).unlock()", "quick_event_lock");
        if (c0fe == null) {
            jNowNanos = 0;
        } else {
            try {
                jNowNanos = this.A00.nowNanos();
            } finally {
                AbstractC28911Gu.A00();
            }
        }
        this.A01.unlock();
        if (c0fe != null) {
            c0fe.A0K.addAndGet(this.A00.nowNanos() - jNowNanos);
        }
    }
}
