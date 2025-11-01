package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.1Dy */
/* loaded from: classes2.dex */
public final class C28361Dy {
    public final C273418w A00 = C273518x.A00(147528);

    public C28371Dz A00(ExecutorService executorService) {
        C24750yX.A0G(executorService, 0);
        return new AbstractC89874Hd((InterfaceC88614Az) this.A00.A00.get(), executorService) { // from class: X.1Dz
            public final InterfaceC88614Az A00;
            public final ExecutorService A01;

            public C28371Dz(InterfaceC88614Az interfaceC88614Az, ExecutorService executorService2) {
                C24750yX.A0G(interfaceC88614Az, 1);
                this.A00 = interfaceC88614Az;
                this.A01 = executorService2;
            }

            @Override // p000X.AbstractC89874Hd, java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                this.A00.DDn(C0RG.A0C, runnable, "DefaultProcessIdleExecutor", this.A01);
            }
        };
    }
}
