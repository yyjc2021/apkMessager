package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.3TI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3TI implements C0K3 {
    public static C3TI A00;

    @Override // p000X.C0K3
    public void Ctw(Runnable runnable, TimeUnit timeUnit) {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
