package p000X;

import android.os.SystemClock;

/* renamed from: X.0o4 */
/* loaded from: classes.dex */
public final class C19440o4 {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C22630th A07;
    public boolean A08;
    public boolean A09;
    public final Object A0A;

    public synchronized long A00() {
        long jUptimeMillis;
        jUptimeMillis = 0;
        if (!this.A09 && !this.A08) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.A01;
        }
        return jUptimeMillis;
    }

    public synchronized long A01() {
        return this.A05 + A00();
    }

    public C19440o4(long j) {
        this.A05 = 0L;
        this.A0A = AnonymousClass001.A0S();
        this.A09 = true;
    }

    public C19440o4() {
        this(0L);
    }
}
