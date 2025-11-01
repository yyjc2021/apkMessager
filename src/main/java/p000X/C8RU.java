package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.8RU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8RU extends AbstractC63392ts implements Executor {
    public static final AbstractC63382tr A00;
    public static final C8RU A01 = new C8RU();

    static {
        A00 = C8RV.A00.limitedParallelism((int) AbstractC42551tt.A00(64 < AbstractC42561tu.A00 ? r1 : 64, "kotlinx.coroutines.io.parallelism", 2147483647L), null);
    }

    @Override // p000X.AbstractC63392ts
    public Executor A00() {
        return this;
    }

    @Override // p000X.AbstractC63392ts, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw AnonymousClass001.A0P("Cannot be invoked on Dispatchers.IO");
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        A00.dispatch(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        A00.dispatchYield(interfaceC09530Lf, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        A00.dispatch(C0AR.A00, runnable);
    }

    @Override // p000X.AbstractC63382tr
    public AbstractC63382tr limitedParallelism(int i, String str) {
        return C8RV.A00.limitedParallelism(i, str);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return "Dispatchers.IO";
    }
}
