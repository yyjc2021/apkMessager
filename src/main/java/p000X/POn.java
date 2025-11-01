package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class POn extends C45Z implements ListenableFuture {
    public static final Executor A04;
    public static final ThreadFactory A05;
    public C1AV A00;
    public Executor A01;
    public Future A02;
    public AtomicBoolean A03;

    static {
        RYT ryt = new RYT(Executors.defaultThreadFactory(), new AtomicLong(0L));
        A05 = ryt;
        A04 = Executors.newCachedThreadPool(ryt);
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A02;
    }

    @Override // p000X.C45Z
    public Future A02() {
        return this.A02;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor exec) {
        C1AV c1av = this.A00;
        c1av.A02(listener, exec);
        if (AbstractC44812L6r.A1Y(this.A03)) {
            if (this.A02.isDone()) {
                c1av.A01();
            } else {
                this.A01.execute(new Runnable() { // from class: X.ROi
                    public static final String __redex_internal_original_name = "JdkFutureAdapters$ListenableFutureAdapter$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        POn pOn = this.A00;
                        try {
                            C1FZ.A00(pOn.A02);
                        } catch (Throwable unused) {
                        }
                        pOn.A00.A01();
                    }
                });
            }
        }
    }
}
