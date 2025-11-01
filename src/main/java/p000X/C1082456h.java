package p000X;

import com.google.common.base.Preconditions;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.56h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1082456h extends AbstractC64282vf {
    public final ExecutorService A00;

    public C1082456h(ExecutorService delegate) {
        if (delegate != null) {
            this.A00 = delegate;
        } else {
            Preconditions.checkNotNull(delegate);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long timeout, TimeUnit unit) {
        return this.A00.awaitTermination(timeout, unit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        this.A00.execute(command);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.A00.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.A00.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.A00.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.A00.shutdownNow();
    }

    public final String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append("[");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
