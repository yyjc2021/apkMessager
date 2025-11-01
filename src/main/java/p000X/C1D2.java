package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.1D2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1D2 {
    public static final C1D2 A03 = new C1D2();
    public C1D2 A00;
    public final Runnable A01;
    public final Executor A02;

    public C1D2(Runnable task, Executor executor) {
        this.A01 = task;
        this.A02 = executor;
    }

    public C1D2() {
        this.A01 = null;
        this.A02 = null;
    }
}
