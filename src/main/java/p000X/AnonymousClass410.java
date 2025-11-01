package p000X;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.410, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass410 implements ThreadFactory {
    public final String A00;
    public final ThreadFactory A01 = Executors.defaultThreadFactory();

    public AnonymousClass410(String str) {
        if (str != null) {
            this.A00 = str;
        } else {
            C1ZW.A03(str, "Name must not be null");
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.A01.newThread(new AnonymousClass411(runnable));
        threadNewThread.setName(this.A00);
        return threadNewThread;
    }
}
