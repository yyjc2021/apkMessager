package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* renamed from: X.3bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74763bj extends FutureTask implements ListenableFuture {
    public final Integer A00;
    public final C1AV A01;

    @NeverInline
    public C74763bj(Integer num, Runnable runnable) {
        super(runnable, null);
        this.A01 = new C1AV();
        this.A00 = num;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A01.A02(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.A01.A01();
    }
}
