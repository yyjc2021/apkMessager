package p000X;

import android.os.SystemClock;

/* renamed from: X.0EU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EU {
    public static final C0EU A02 = new C0EU();
    public C0EV A00 = new C0EV();
    public long A01 = -1;

    public synchronized void A00(int i, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.A01;
        long j2 = jElapsedRealtime - j;
        C0EV c0ev = this.A00;
        c0ev.A00++;
        if (j < 0 || j2 > 14000) {
            c0ev.A03++;
        }
        if (z) {
            c0ev.A02 += i;
        } else {
            c0ev.A01 += i;
        }
        c0ev.A04 += j >= 0 ? Math.min(14000L, j2) : 14000L;
        this.A01 = jElapsedRealtime;
    }
}
