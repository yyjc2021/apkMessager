package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ts9 */
/* loaded from: classes11.dex */
public abstract class AbstractC59549Ts9 implements InterfaceC60122U8z {
    public void A00(Runnable runnable, TimeUnit timeUnit) {
        S07 s07;
        S0C s0c;
        if (this instanceof STS) {
            STS sts = (STS) this;
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long jConvert = timeUnit2.convert(System.currentTimeMillis(), timeUnit2) + timeUnit.toMillis(0L);
            RunnableC59578Tsl runnableC59578Tsl = new RunnableC59578Tsl();
            runnableC59578Tsl.A02 = runnable;
            runnableC59578Tsl.A01 = sts;
            runnableC59578Tsl.A00 = jConvert;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (sts.A03) {
                return;
            }
            int iIncrementAndGet = sts.A01.incrementAndGet();
            C59562TsR c59562TsR = new C59562TsR();
            c59562TsR.A02 = runnableC59578Tsl;
            c59562TsR.A01 = jConvert;
            c59562TsR.A00 = iIncrementAndGet;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            PriorityBlockingQueue priorityBlockingQueue = sts.A00;
            priorityBlockingQueue.add(c59562TsR);
            AtomicInteger atomicInteger = sts.A02;
            if (atomicInteger.getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!sts.A03) {
                    C59562TsR c59562TsR2 = (C59562TsR) priorityBlockingQueue.poll();
                    if (c59562TsR2 == null) {
                        iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (!c59562TsR2.A03) {
                        c59562TsR2.A02.run();
                    }
                }
                priorityBlockingQueue.clear();
                return;
            }
            return;
        }
        if (this instanceof STP) {
            STP stp = (STP) this;
            if (stp.A02) {
                return;
            }
            S0C s0c2 = stp.A00;
            RunnableC59910Tzj runnableC59910Tzj = new RunnableC59910Tzj(3);
            runnableC59910Tzj.actual = runnable;
            runnableC59910Tzj.lazySet(0, s0c2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            s0c2.A56(runnableC59910Tzj);
            try {
                runnableC59910Tzj.A00(stp.A01.submit((Callable) runnableC59910Tzj));
                return;
            } catch (RejectedExecutionException e) {
                stp.dispose();
                AbstractC57730SuB.A00(e);
                return;
            }
        }
        if (this instanceof S07) {
            s07 = (S07) this;
            if (s07.A01) {
                return;
            } else {
                s0c = null;
            }
        } else {
            if (this instanceof STQ) {
                STQ stq = (STQ) this;
                S0C s0c3 = stq.A00;
                if (s0c3.A01) {
                    return;
                }
                stq.A02.A01(s0c3, runnable);
                return;
            }
            STR str = (STR) this;
            if (str.A04) {
                return;
            }
            s07 = str.A03;
            s0c = str.A00;
        }
        s07.A01(s0c, runnable);
    }
}
