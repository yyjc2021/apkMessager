package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QPF {
    public volatile QEB A00;
    public volatile InterfaceC56158Rwx A01;

    public void A00(RJS rjs, int i, int i2, int i3, long j, long j2, long j3) {
        QEB qeb = this.A00;
        if (qeb != null) {
            int i4 = (int) j;
            C54340R1n c54340R1n = qeb.A00;
            c54340R1n.A03 = j2;
            long micros = TimeUnit.NANOSECONDS.toMicros(j3);
            c54340R1n.A02 = micros;
            if (c54340R1n.A01 == -1) {
                c54340R1n.A01 = micros;
            }
            C54340R1n.A01(c54340R1n);
            Handler handler = c54340R1n.A0G;
            if (handler != null) {
                RunnableC54978RVl runnableC54978RVl = new RunnableC54978RVl(rjs, qeb, i, i2, i3, i4, micros);
                if (Looper.myLooper() == handler.getLooper()) {
                    runnableC54978RVl.run();
                } else {
                    handler.post(runnableC54978RVl);
                }
            }
        }
    }

    public void A01(byte[] bArr, int i, int i2, int i3, long j, long j2, long j3) {
        QEB qeb = this.A00;
        if (qeb != null) {
            int i4 = (int) j;
            C54340R1n c54340R1n = qeb.A00;
            c54340R1n.A03 = j2;
            long micros = TimeUnit.NANOSECONDS.toMicros(j3);
            c54340R1n.A02 = micros;
            if (c54340R1n.A01 == -1) {
                c54340R1n.A01 = micros;
            }
            C54340R1n.A01(c54340R1n);
            Handler handler = c54340R1n.A0G;
            if (handler != null) {
                RunnableC54979RVm runnableC54979RVm = new RunnableC54979RVm(qeb, bArr, i, i2, i3, i4, micros);
                if (Looper.myLooper() == handler.getLooper()) {
                    runnableC54979RVm.run();
                } else {
                    handler.post(runnableC54979RVm);
                }
            }
        }
    }
}
