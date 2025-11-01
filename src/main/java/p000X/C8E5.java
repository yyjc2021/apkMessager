package p000X;

import java.lang.Thread;

/* renamed from: X.8E5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8E5 implements Thread.UncaughtExceptionHandler {
    public C8EC A00;
    public Thread.UncaughtExceptionHandler A01;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C8EC c8ec = this.A00;
        if (c8ec != null) {
            c8ec.A02();
            this.A00 = null;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A01;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
