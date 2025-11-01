package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;

/* renamed from: X.0DO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DO {
    public static final C0Js A04;
    public long A00;
    public final C0DQ A01 = new C0DQ();
    public static final C0DP A03 = new C0DP(14);
    public static final C0DO A02 = new C0DO();

    public final synchronized void A00() {
        long jNow = A04.now();
        if (this.A00 != 0) {
            this.A01.misfiredEventCounts++;
        }
        this.A00 = jNow;
        this.A01.connectedCount++;
    }

    static {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        A04 = realtimeSinceBootClock;
    }
}
