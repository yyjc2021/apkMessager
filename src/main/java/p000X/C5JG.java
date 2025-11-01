package p000X;

import android.app.PendingIntent;
import android.os.SystemClock;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5JG */
/* loaded from: classes4.dex */
public final class C5JG {
    public final C104884vo A00 = (C104884vo) C272118f.A01(66244);
    public final C0M4 A01 = new C271818c(65663);

    @NeverInline
    public C5JG() {
    }

    public void A00(PendingIntent pendingIntent, long j) {
        try {
            synchronized (this) {
                this.A00.A00(2, j, pendingIntent);
            }
        } catch (SecurityException e) {
            C18960nH.A0Q("PushServiceRetryAlarmManager", e, "Exception while scheduling an alarm");
        }
    }

    public synchronized void A01(PendingIntent pendingIntent, C28051Cd c28051Cd) {
        C0M4 c0m4 = this.A01;
        long jAxM = C18N.A0Q(c0m4).AxM(c28051Cd, LocationComponentOptions.STALE_STATE_DELAY_MS);
        try {
            this.A00.A00(2, SystemClock.elapsedRealtime() + jAxM, pendingIntent);
            C1BN.A0G(AbstractC272018e.A05(65552));
            long j = jAxM * 2;
            if (j > 1800000) {
                j = 1800000;
            }
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.CkB(c28051Cd, j);
            c48cA0V.commit();
        } catch (SecurityException e) {
            C18960nH.A0Q("PushServiceRetryAlarmManager", e, "Exception while scheduling an alarm");
        }
    }
}
