package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.2AE */
/* loaded from: classes2.dex */
public final class C2AE implements Executor {
    public final /* synthetic */ AbstractC62992t9 A00;
    public final /* synthetic */ Executor A01;

    public C2AE(final AbstractC62992t9 val$delegate, final Executor val$future) {
        this.A01 = val$future;
        this.A00 = val$delegate;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        try {
            this.A01.execute(command);
        } catch (RejectedExecutionException e) {
            this.A00.setException(e);
        }
    }
}
