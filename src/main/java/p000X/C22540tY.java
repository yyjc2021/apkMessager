package p000X;

import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0tY */
/* loaded from: classes.dex */
public final class C22540tY {
    public final /* synthetic */ C22550tZ A00;
    public final /* synthetic */ ScheduledExecutorService A01;

    public C22540tY(C22550tZ c22550tZ, ScheduledExecutorService scheduledExecutorService) {
        this.A00 = c22550tZ;
        this.A01 = scheduledExecutorService;
    }

    public final void A00() {
        C22550tZ c22550tZ = this.A00;
        if (c22550tZ.A03 == null) {
            c22550tZ.A03 = this.A01.schedule(c22550tZ.A02, SystemClock.uptimeMillis() - c22550tZ.A00 >= 2000 ? 500L : 2000L, TimeUnit.MILLISECONDS);
        } else {
            c22550tZ.A04 = true;
        }
    }
}
