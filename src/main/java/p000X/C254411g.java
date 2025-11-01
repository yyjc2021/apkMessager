package p000X;

import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;

/* renamed from: X.11g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C254411g implements InterfaceC254211e {
    public double A00;
    public int A01;
    public long A02;
    public RealtimeSinceBootClock A03;
    public long A04;

    @Override // p000X.InterfaceC254211e
    public synchronized boolean AEl() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.A04;
        this.A04 = jElapsedRealtime;
        double d = this.A01;
        double d2 = this.A00 + ((j * (d / this.A02)) / 1000.0d);
        this.A00 = d2;
        if (d2 > d) {
            this.A00 = d;
            d2 = d;
        }
        if (d2 < 1.0d) {
            return false;
        }
        this.A00 = d2 - 1.0d;
        return true;
    }
}
