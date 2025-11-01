package p000X;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public abstract class QSw {
    public static final void A00(InterfaceC56158Rwx interfaceC56158Rwx, String str, long j) {
        C24750yX.A0G(interfaceC56158Rwx, 0);
        interfaceC56158Rwx.Bgp(AbstractC165597oP.A00(704), str, "", null, j);
        interfaceC56158Rwx.C3h(19);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long jNanoTime = System.nanoTime();
        long jUptimeMillis = SystemClock.uptimeMillis();
        interfaceC56158Rwx.BpH(19, "synchronizer_clock_gap_ms", String.valueOf(TimeUnit.NANOSECONDS.toMillis(jElapsedRealtimeNanos - jNanoTime)));
        interfaceC56158Rwx.BpH(19, "synchronizer_clock_uptime_gap_ms", String.valueOf(jUptimeMillis - (jNanoTime / 1000000)));
        interfaceC56158Rwx.BpH(19, "synchronizer_clock_uptime_realtime_gap_ms", String.valueOf(jUptimeMillis - (jElapsedRealtimeNanos / 1000000)));
    }

    public static final void A01(InterfaceC56158Rwx interfaceC56158Rwx, String str, long j) {
        C24750yX.A0G(interfaceC56158Rwx, 0);
        String strA00 = AbstractC165597oP.A00(706);
        interfaceC56158Rwx.Bgp(strA00, str, "", null, j);
        interfaceC56158Rwx.C3f(19, strA00);
    }
}
