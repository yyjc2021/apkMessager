package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* renamed from: X.12X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C12X extends C12W implements RunnableFuture {
    public static final String __redex_internal_original_name = "WakingExecutorService$ListenableScheduledRunnableFuture";
    public final /* synthetic */ C12Z A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12X(C12Z c12z, Object obj, Runnable runnable) {
        super(c12z, obj, runnable);
        this.A00 = c12z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12X(C12Z c12z, Callable callable) {
        super(c12z, callable);
        this.A00 = c12z;
    }
}
