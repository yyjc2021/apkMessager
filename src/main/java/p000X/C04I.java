package p000X;

import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.04I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04I implements InterfaceC21340rU {
    public final long A00;
    public final C19740oc A01;
    public final EnumC22360tE A02;
    public final C0v3 A03;
    public final ScheduledExecutorService A04;

    public void A00() {
        synchronized (this.A02) {
            C19740oc c19740oc = this.A01;
            C0v3 c0v3 = c19740oc.A02;
            File fileA02 = c0v3.A05;
            if (fileA02 == null) {
                fileA02 = c0v3.A02();
            }
            if (!fileA02.exists()) {
                this.A04.shutdown();
            }
            if (C19510oB.A09()) {
                C0v3 c0v32 = this.A03;
                C20430po c20430poA01 = c0v32.A03;
                if (c20430poA01 == null) {
                    c20430poA01 = c0v32.A01();
                }
                c20430poA01.A09(System.currentTimeMillis());
                C19700oY c19700oY = new C19700oY(null);
                c19740oc.A09(c19700oY, EnumC20320pd.CRITICAL_REPORT, this);
                c19740oc.A09(c19700oY, EnumC20320pd.LARGE_REPORT, this);
            }
        }
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return this.A02;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        long j = this.A00;
        if (j > 0) {
            this.A04.scheduleWithFixedDelay(new Runnable() { // from class: X.04K
                public static final String __redex_internal_original_name = "PeriodicDetector$1";

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.A00();
                }
            }, j, j, TimeUnit.SECONDS);
        }
    }

    public C04I(C19740oc c19740oc, EnumC22360tE enumC22360tE, C0v3 c0v3, ScheduledExecutorService scheduledExecutorService, long j) {
        this.A02 = enumC22360tE;
        this.A03 = c0v3;
        this.A01 = c19740oc;
        this.A04 = scheduledExecutorService;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC21340rU
    public int getHealthEventSamplingRate() {
        return 50000000;
    }
}
