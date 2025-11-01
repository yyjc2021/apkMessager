package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.02W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02W implements Executor {
    public static final C02W A00 = new C02W();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
