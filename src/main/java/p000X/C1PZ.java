package p000X;

import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1PZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1PZ implements Runnable {
    public static final String __redex_internal_original_name = "BaseBooster$NotifyRunnable";
    public C48K A00;
    public AtomicBoolean A01 = new AtomicBoolean(false);
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // java.lang.Runnable
    public void run() {
        C1L9[] c1l9Arr;
        int length;
        C1PY c1py;
        long jUptimeMillis;
        C48K c48k = this.A00;
        synchronized (c48k.A08) {
            c1l9Arr = c48k.A04;
        }
        if (c1l9Arr != null && (length = c1l9Arr.length) > 0) {
            int i = 0;
            do {
                C1L9 c1l9 = c1l9Arr[i];
                if (this.A01.get()) {
                    return;
                }
                boolean z = this.A04;
                boolean z2 = this.A03;
                if (z) {
                    if (!z2) {
                        c1py = (C1PY) c1l9;
                        if (this.A02) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                            c1py.A00 = jUptimeMillis;
                        }
                    }
                    i++;
                } else {
                    boolean z3 = this.A02;
                    if (!z2) {
                        c1py = (C1PY) c1l9;
                        if (z3) {
                            c1py.A02++;
                        }
                        c1py.A01++;
                        long j = c1py.A00;
                        jUptimeMillis = -1;
                        if (j > -1) {
                            c1py.A03 += SystemClock.uptimeMillis() - j;
                            c1py.A00 = jUptimeMillis;
                        }
                    }
                    i++;
                }
            } while (i < length);
        }
        Queue queue = C48K.A0A;
        synchronized (queue) {
            queue.offer(this);
        }
    }
}
