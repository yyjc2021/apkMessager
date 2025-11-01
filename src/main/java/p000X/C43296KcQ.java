package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.KcQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43296KcQ extends CancellationException {
    public C43296KcQ() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
