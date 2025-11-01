package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QA0 {
    public static ListenableFuture A00(Future future) {
        if (future instanceof ListenableFuture) {
            return (ListenableFuture) future;
        }
        Executor executor = POn.A04;
        POn pOn = new POn();
        pOn.A00 = new C1AV();
        pOn.A03 = AbstractC93744aC.A10();
        Preconditions.checkNotNull(future);
        pOn.A02 = future;
        Preconditions.checkNotNull(executor);
        pOn.A01 = executor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pOn;
    }
}
