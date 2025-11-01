package p000X;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.1Qx */
/* loaded from: classes2.dex */
public final class C31041Qx {
    public final ImmutableList A00;
    public final boolean A01;

    public C31041Qx(ImmutableList allMustSucceed, boolean futures) {
        this.A01 = futures;
        this.A00 = allMustSucceed;
    }

    public C1RC A00(final Runnable combiner, Executor executor) {
        return A01(new CallableC62262rw(this, combiner, 6), executor);
    }

    public C1RC A01(Callable combiner, Executor executor) {
        C1RC c1rc = new C1RC(this.A00, this.A01, false);
        c1rc.A00 = new C1RE(c1rc, combiner, executor);
        c1rc.A03();
        return c1rc;
    }
}
