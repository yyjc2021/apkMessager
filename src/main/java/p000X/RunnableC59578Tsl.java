package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.Tsl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59578Tsl implements Runnable {
    public static final String __redex_internal_original_name = "TrampolineScheduler$SleepingRunnable";
    public long A00;
    public STS A01;
    public Runnable A02;

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        STS sts = this.A01;
        if (sts.A03) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        long j = this.A00;
        if (j > jConvert) {
            try {
                Thread.sleep(j - jConvert);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                AbstractC57730SuB.A00(e);
                return;
            }
        }
        if (sts.A03) {
            return;
        }
        this.A02.run();
    }
}
