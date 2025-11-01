package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.6Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133156Nq implements InterfaceExecutorC165587oO {
    public final /* synthetic */ InterfaceC56100Rvq A00;
    public final /* synthetic */ Executor A01;

    @NeverInline
    public C133156Nq(InterfaceC56100Rvq interfaceC56100Rvq, Executor executor) {
        this.A01 = executor;
        this.A00 = interfaceC56100Rvq;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.A01.execute(runnable);
    }
}
