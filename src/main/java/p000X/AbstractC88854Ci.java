package p000X;

import android.os.SystemClock;

/* renamed from: X.4Ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88854Ci {
    public boolean A00;
    public final Object A01 = new Object();

    public final void A00(long j) {
        Object obj = this.A01;
        synchronized (obj) {
            if (this.A00) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long jUptimeMillis2 = j;
                do {
                    obj.wait(jUptimeMillis2);
                    jUptimeMillis2 = (j - SystemClock.uptimeMillis()) + jUptimeMillis;
                    if (0 >= jUptimeMillis2) {
                        break;
                    }
                } while (this.A00);
            }
        }
    }
}
