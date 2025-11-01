package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class O9F implements Runnable {
    public static final String __redex_internal_original_name = "PeriodicPaidPingTask$createPaidPingRunnable$1";
    public final /* synthetic */ C48640NDu A00;

    public O9F(C48640NDu c48640NDu) {
        this.A00 = c48640NDu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48640NDu c48640NDu = this.A00;
        ListenableFuture listenableFutureA00 = ((C57412hj) C273418w.A0D(c48640NDu.A04)).A00(C18M.A00(1384));
        long j = c48640NDu.A02;
        ListenableFuture listenableFutureA08 = C1E6.A08(listenableFutureA00, AbstractC93754aD.A0z(c48640NDu.A03), TimeUnit.SECONDS, j);
        C273418w.A0J(c48640NDu.A03, new O4Z(c48640NDu), listenableFutureA08);
    }
}
