package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4pS */
/* loaded from: classes4.dex */
public final class C101944pS {
    public final C0U1 A00;
    public final InterfaceC161307gu A01;
    public final AbstractC155267Mz A02;
    public final InterfaceC163427kR A03;
    public final InterfaceC161317gv A04;
    public final L7v A05;
    public final String A06;
    public final Executor A07;
    public final Executor A08;
    public final InterfaceC09530Lf A09;

    public C101944pS(C101934pR c101934pR) {
        final boolean z = true;
        Executor executorNewFixedThreadPool = c101934pR.A06;
        final boolean z2 = false;
        if (executorNewFixedThreadPool == null) {
            executorNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactory() { // from class: X.4pU
                public final AtomicInteger A00 = new AtomicInteger(0);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    C24750yX.A0G(runnable, 0);
                    return new Thread(runnable, AbstractC10760Rg.A0V(z2 ? "WM.task-" : "androidx.work-", this.A00.incrementAndGet()));
                }
            });
            C24750yX.A0C(executorNewFixedThreadPool);
        }
        this.A07 = executorNewFixedThreadPool;
        this.A09 = c101934pR.A06 != null ? AbstractC102594qe.A00(executorNewFixedThreadPool) : AbstractC42501to.A00;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactory() { // from class: X.4pU
            public final AtomicInteger A00 = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(runnable, AbstractC10760Rg.A0V(z ? "WM.task-" : "androidx.work-", this.A00.incrementAndGet()));
            }
        });
        C24750yX.A0C(executorServiceNewFixedThreadPool);
        this.A08 = executorServiceNewFixedThreadPool;
        this.A01 = new C101974pV();
        L7v l7v = c101934pR.A04;
        this.A05 = l7v == null ? C101984pW.A00 : l7v;
        AbstractC155267Mz abstractC155267Mz = c101934pR.A02;
        this.A02 = abstractC155267Mz == null ? C101994pX.A00 : abstractC155267Mz;
        InterfaceC163427kR interfaceC163427kR = c101934pR.A03;
        this.A03 = interfaceC163427kR == null ? new C102014pZ() : interfaceC163427kR;
        this.A00 = c101934pR.A01;
        this.A06 = c101934pR.A05;
        this.A04 = new InterfaceC161317gv() { // from class: X.4pa
        };
    }
}
