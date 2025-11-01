package p000X;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QNC {
    public final /* synthetic */ QSH A00;
    public final /* synthetic */ boolean A01;

    public QNC(QSH qsh, boolean z) {
        this.A00 = qsh;
        this.A01 = z;
    }

    public /* bridge */ /* synthetic */ void A00(Long l) {
        long jLongValue = l.longValue();
        InterfaceC56158Rwx interfaceC56158Rwx = (InterfaceC56158Rwx) this.A00.A01().AfK(InterfaceC56158Rwx.A00);
        interfaceC56158Rwx.C3f(19, "recording_start_video_first_frame_from_camera");
        interfaceC56158Rwx.BpH(19, "recording_camera_produces_realtime_timestamps", String.valueOf(this.A01));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        interfaceC56158Rwx.BpH(19, "camera_native_rec_ff_lag_to_nano_ms", String.valueOf(timeUnit.toMillis(AbstractC50863Ofy.A0J(jLongValue))));
        interfaceC56158Rwx.BpH(19, "camera_native_rec_ff_lag_to_realtime_ms", String.valueOf(timeUnit.toMillis(SystemClock.elapsedRealtimeNanos() - jLongValue)));
    }
}
