package p000X;

import java.lang.Thread;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYJ implements ThreadFactory {
    public String A00;
    public Thread.UncaughtExceptionHandler A01;
    public boolean A02;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        Thread thread = new Thread(runnable);
        if (this.A02) {
            thread.setPriority(10);
        }
        thread.setName(this.A00);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A01;
        if (uncaughtExceptionHandler != null) {
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        return thread;
    }
}
