package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S01 {
    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public static int A00(String str) {
        return Math.min(10, Integer.getInteger(str, 5).intValue());
    }

    public static STU A01(Object obj) {
        S08 s08 = (S08) ((S06) obj).A01.get();
        int i = s08.A01;
        if (i == 0) {
            return S06.A04;
        }
        STU[] stuArr = s08.A02;
        long j = s08.A00;
        s08.A00 = 1 + j;
        return stuArr[(int) (j % i)];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractC59549Ts9 A02() {
        STV stv;
        STR str;
        if (this instanceof S0E) {
            return new STS();
        }
        if (this instanceof S02) {
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((S02) this).A01.get();
            STP stp = new STP();
            stp.A01 = scheduledExecutorService;
            stp.A00 = new S0C();
            str = stp;
        } else {
            if (this instanceof S0H) {
                return new S07(((S0H) this).A00);
            }
            if (this instanceof S0B) {
                S0D s0d = (S0D) ((S0B) this).A01.get();
                STQ stq = new STQ();
                stq.A03 = new AtomicBoolean();
                stq.A01 = s0d;
                stq.A00 = new S0C();
                S0C s0c = s0d.A01;
                if (!s0c.A01) {
                    while (true) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = s0d.A02;
                        if (concurrentLinkedQueue.isEmpty()) {
                            stv = new STV(s0d.A05);
                            stv.A00 = 0L;
                            s0c.A56(stv);
                            break;
                        }
                        stv = (STV) concurrentLinkedQueue.poll();
                        if (stv != null) {
                            break;
                        }
                    }
                } else {
                    stv = S0B.A04;
                }
                stq.A02 = stv;
                str = stq;
            } else {
                STU stuA01 = A01(this);
                STR str2 = new STR();
                str2.A03 = stuA01;
                C59550TsA c59550TsA = new C59550TsA();
                str2.A02 = c59550TsA;
                S0C s0c2 = new S0C();
                str2.A00 = s0c2;
                C59550TsA c59550TsA2 = new C59550TsA();
                str2.A01 = c59550TsA2;
                c59550TsA2.A56(c59550TsA);
                c59550TsA2.A56(s0c2);
                str = str2;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return str;
    }

    public InterfaceC60122U8z A03(Runnable runnable, TimeUnit timeUnit) throws InterruptedException {
        try {
            if (this instanceof S02) {
                S02 s02 = (S02) this;
                CallableC56299Rzr callableC56299Rzr = new CallableC56299Rzr(runnable);
                callableC56299Rzr.A00(((ExecutorService) s02.A01.get()).submit(callableC56299Rzr));
                return callableC56299Rzr;
            }
            if (this instanceof S0E) {
                try {
                    timeUnit.sleep(0L);
                    runnable.run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    AbstractC57730SuB.A00(e);
                }
                return SYY.INSTANCE;
            }
            if (this instanceof S06) {
                STU stuA01 = A01(this);
                CallableC56299Rzr callableC56299Rzr2 = new CallableC56299Rzr(runnable);
                callableC56299Rzr2.A00(stuA01.A00.submit(callableC56299Rzr2));
                return callableC56299Rzr2;
            }
            AbstractC59549Ts9 abstractC59549Ts9A02 = A02();
            RunnableC59746Twh runnableC59746Twh = new RunnableC59746Twh();
            runnableC59746Twh.A01 = runnable;
            runnableC59746Twh.A00 = abstractC59549Ts9A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC59549Ts9A02.A00(runnableC59746Twh, timeUnit);
            return runnableC59746Twh;
        } catch (RejectedExecutionException e2) {
            AbstractC57730SuB.A00(e2);
            return SYY.INSTANCE;
        }
    }
}
