package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MXT {
    public C53893Qi9 A00;
    public AtomicBoolean A01;
    public AtomicInteger A02;

    public AnonymousClass416 A01(NCV ncv, Callable callable, Executor executor) {
        if (this.A02.get() <= 0) {
            throw new IllegalStateException();
        }
        if (ncv.A00.A0E()) {
            AnonymousClass416 anonymousClass416 = new AnonymousClass416();
            anonymousClass416.A06();
            return anonymousClass416;
        }
        C47867Mpc c47867Mpc = new C47867Mpc();
        AnonymousClass415 anonymousClass415 = new AnonymousClass415(c47867Mpc.A00);
        OHU ohu = new OHU();
        ohu.A03 = executor;
        ohu.A02 = ncv;
        ohu.A00 = c47867Mpc;
        ohu.A01 = anonymousClass415;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53893Qi9 c53893Qi9 = this.A00;
        RunnableC49972O6j runnableC49972O6j = new RunnableC49972O6j();
        runnableC49972O6j.A03 = this;
        runnableC49972O6j.A02 = ncv;
        runnableC49972O6j.A00 = c47867Mpc;
        runnableC49972O6j.A04 = callable;
        runnableC49972O6j.A01 = anonymousClass415;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53893Qi9.A02(ohu, runnableC49972O6j);
        return anonymousClass415.A00;
    }
}
