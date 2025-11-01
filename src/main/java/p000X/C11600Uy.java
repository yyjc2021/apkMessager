package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.0Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11600Uy extends CancellationException {
    public final transient Object A00;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public C11600Uy(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.A00 = obj;
    }
}
