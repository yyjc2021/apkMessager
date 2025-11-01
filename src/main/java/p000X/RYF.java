package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes10.dex */
public final class RYF implements Executor {
    public final /* synthetic */ InterfaceC56100Rvq A00;
    public final /* synthetic */ Executor A01;

    public RYF(InterfaceC56100Rvq interfaceC56100Rvq, Executor executor) {
        this.A01 = executor;
        this.A00 = interfaceC56100Rvq;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.A01.execute(runnable);
    }
}
