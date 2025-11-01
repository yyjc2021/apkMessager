package p000X;

/* renamed from: X.1iP */
/* loaded from: classes2.dex */
public final class C36811iP extends C1BU {
    @Override // p000X.C47W, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (((C47W) this).A00.getLooper().getThread() != Thread.currentThread()) {
            super.execute(runnable);
            return;
        }
        try {
            ((C1BU) this).A00.CRF(runnable).run();
        } catch (Throwable th) {
            C18960nH.A0S("HandlerImmediateListeningExecutorServiceImpl", th, "Unhandled exception");
            throw th;
        }
    }
}
