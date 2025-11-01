package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;

/* renamed from: X.11l */
/* loaded from: classes.dex */
public final class C254911l {
    public long A00;
    public long A01;
    public long A02;
    public Context A03;
    public C07870Cq A04;
    public RealtimeSinceBootClock A05;
    public C255211o A06;
    public boolean A07;

    public synchronized void A00() {
        if (this.A07) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.A00;
            if (j < 0) {
                this.A00 = jElapsedRealtime;
                this.A01 = jElapsedRealtime;
            } else {
                long j2 = jElapsedRealtime - j;
                this.A00 = jElapsedRealtime;
                long j3 = this.A02;
                this.A02 = j2 > 10000 ? j3 + 10000 : j3 + j2;
                C11T c11tA00 = AbstractC07930Cw.A00(this.A03, this.A04, C0RG.A03);
                if (jElapsedRealtime - this.A01 > 20000) {
                    this.A02 += c11tA00.getLong("total_wake_ms", 0L);
                    C11S c11sAQE = c11tA00.AQE();
                    c11sAQE.CkC("total_wake_ms", this.A02);
                    c11sAQE.commit();
                    this.A02 = 0L;
                    this.A01 = jElapsedRealtime;
                }
                if (jElapsedRealtime - c11tA00.getLong("last_log_ms", jElapsedRealtime) > 3600000) {
                    this.A06.A0H("mqtt_radio_active_time", C10W.A01("total_wake_ms", Long.toString(c11tA00.getLong("total_wake_ms", 0L))));
                    C11S c11sAQE2 = c11tA00.AQE();
                    c11sAQE2.Co5("total_wake_ms");
                    c11sAQE2.CkC("last_log_ms", jElapsedRealtime);
                    c11sAQE2.AGz();
                }
            }
        }
    }
}
