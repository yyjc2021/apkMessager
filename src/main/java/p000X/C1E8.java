package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.1E8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1E8 {
    public C1E8 A00;
    public final Runnable A01;
    public final Executor A02;

    public C1E8(C1E8 runnable, Runnable executor, Executor next) {
        this.A01 = executor;
        this.A02 = next;
        this.A00 = runnable;
    }
}
