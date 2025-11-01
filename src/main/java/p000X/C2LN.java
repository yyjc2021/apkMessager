package p000X;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2LN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LN {
    public final C4Jw A05;
    public final Executor A07;
    public final int A08;
    public final Runnable A06 = new Runnable() { // from class: X.2LO
        public static final String __redex_internal_original_name = "JobScheduler$1";

        /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:11:0x0024, B:13:0x002a), top: B:28:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[DONT_GENERATE] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            C2CF c2cf;
            int i;
            C2LN c2ln = this.A00;
            long jUptimeMillis = SystemClock.uptimeMillis();
            synchronized (c2ln) {
                c2cf = c2ln.A03;
                i = c2ln.A00;
                c2ln.A03 = null;
                c2ln.A00 = 0;
                c2ln.A04 = C0RG.A0C;
                c2ln.A01 = jUptimeMillis;
            }
            if ((i & 1) != 1) {
                if ((i & 4) == 4) {
                    c2ln.A05.Ct0(c2cf, i);
                } else if (c2cf != null) {
                    try {
                        if (c2cf.A09()) {
                        }
                    } finally {
                        if (c2cf != null) {
                            c2cf.close();
                        }
                        C2LN.A01(c2ln);
                    }
                }
            }
        }
    };
    public final Runnable A09 = new Runnable() { // from class: X.2LP
        public static final String __redex_internal_original_name = "JobScheduler$2";

        @Override // java.lang.Runnable
        public void run() {
            C2LN c2ln = this.A00;
            c2ln.A07.execute(AbstractC29731Ko.A02(c2ln.A06, "JobScheduler_submitJob"));
        }
    };
    public C2CF A03 = null;
    public int A00 = 0;
    public Integer A04 = C0RG.A00;
    public long A02 = 0;
    public long A01 = 0;

    public C2LN(C4Jw c4Jw, Executor executor, int i) {
        this.A07 = executor;
        this.A05 = c4Jw;
        this.A08 = i;
    }

    private void A00(long j) {
        Runnable runnableA02 = AbstractC29731Ko.A02(this.A09, "JobScheduler_enqueueJob");
        if (j <= 0) {
            runnableA02.run();
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = C3A4.A00;
        if (scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            C3A4.A00 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(runnableA02, j, TimeUnit.MILLISECONDS);
    }

    public static void A01(C2LN c2ln) {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (c2ln) {
            if (c2ln.A04 == C0RG.A0N) {
                jMax = Math.max(c2ln.A01 + c2ln.A08, jUptimeMillis);
                c2ln.A02 = jUptimeMillis;
                c2ln.A04 = C0RG.A01;
                z = true;
            } else {
                c2ln.A04 = C0RG.A00;
                jMax = 0;
                z = false;
            }
        }
        if (z) {
            c2ln.A00(jMax - jUptimeMillis);
        }
    }

    public void A02() {
        C2CF c2cf;
        synchronized (this) {
            c2cf = this.A03;
            this.A03 = null;
            this.A00 = 0;
        }
        if (c2cf != null) {
            c2cf.close();
        }
    }

    public void A03() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            C2CF c2cf = this.A03;
            int i = this.A00;
            if ((i & 1) == 1 || (i & 4) == 4 || (c2cf != null && c2cf.A09())) {
                boolean z = false;
                int iIntValue = this.A04.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 2) {
                        this.A04 = C0RG.A0N;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.A01 + this.A08, jUptimeMillis);
                    this.A02 = jUptimeMillis;
                    this.A04 = C0RG.A01;
                    z = true;
                }
                if (z) {
                    A00(jMax - jUptimeMillis);
                }
            }
        }
    }

    public boolean A04(C2CF c2cf, int i) {
        C2CF c2cf2;
        if ((i & 1) != 1 && (i & 4) != 4 && (c2cf == null || !c2cf.A09())) {
            return false;
        }
        synchronized (this) {
            c2cf2 = this.A03;
            this.A03 = c2cf != null ? C2CF.A01(c2cf) : null;
            this.A00 = i;
        }
        if (c2cf2 == null) {
            return true;
        }
        c2cf2.close();
        return true;
    }
}
