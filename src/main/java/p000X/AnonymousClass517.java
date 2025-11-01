package p000X;

import android.os.SystemClock;

/* renamed from: X.517, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass517 {
    public static final void A00(C60942pY c60942pY) {
        Object obj = c60942pY.A03;
        synchronized (obj) {
            while (!c60942pY.A08()) {
                obj.wait();
            }
        }
    }

    public static final void A01(C60942pY c60942pY, long j) {
        C24750yX.A0G(c60942pY, 0);
        Object obj = c60942pY.A03;
        synchronized (obj) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (long jElapsedRealtime2 = 0; !c60942pY.A08() && jElapsedRealtime2 >= 0 && jElapsedRealtime2 < j; jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime) {
                obj.wait(j - jElapsedRealtime2);
            }
        }
    }
}
