package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1ZT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1ZT {
    public static C1ZT A08;
    public int A00;
    public int A01;
    public ScheduledExecutorService A04;
    public ScheduledFuture A05;
    public boolean A06;
    public Integer A02 = null;
    public Runnable A03 = null;
    public final Handler A07 = new Handler(Looper.getMainLooper());

    public void A00() {
        if (this.A06) {
            ScheduledExecutorService scheduledExecutorService = this.A04;
            if (scheduledExecutorService != null) {
                Runnable runnable = new Runnable() { // from class: X.23k
                    public static final String __redex_internal_original_name = "PeriodicThreadBooster$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1ZT c1zt = this.A00;
                        if (c1zt.A02 == null) {
                            c1zt.A02 = Integer.valueOf(Process.getThreadPriority(Process.myPid()));
                        }
                        AbstractC13400bm.A01(Process.myPid(), c1zt.A00, -2100261376);
                    }
                };
                this.A03 = runnable;
                this.A05 = scheduledExecutorService.scheduleAtFixedRate(runnable, 0L, this.A01, TimeUnit.MILLISECONDS);
            } else {
                Runnable runnable2 = new Runnable() { // from class: X.3Wv
                    public static final String __redex_internal_original_name = "PeriodicThreadBooster$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        C1ZT c1zt = this.A00;
                        if (c1zt.A02 == null) {
                            c1zt.A02 = Integer.valueOf(Process.getThreadPriority(Process.myPid()));
                        }
                        AbstractC13400bm.A00(c1zt.A00, 1700982686);
                        c1zt.A07.postDelayed(this, c1zt.A01);
                    }
                };
                this.A03 = runnable2;
                this.A07.post(runnable2);
            }
        }
    }

    @NeverInline
    public void A01() {
        Runnable runnable = this.A03;
        if (runnable != null) {
            ScheduledFuture scheduledFuture = this.A05;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A05 = null;
            } else {
                this.A07.removeCallbacks(runnable);
            }
            this.A03 = null;
        }
        this.A07.post(new Runnable() { // from class: X.5sC
            public static final String __redex_internal_original_name = "PeriodicThreadBooster$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C1ZT c1zt = this.A00;
                Integer num = c1zt.A02;
                if (num != null) {
                    AbstractC13400bm.A00(num.intValue(), 1476181497);
                    c1zt.A02 = null;
                }
            }
        });
    }
}
