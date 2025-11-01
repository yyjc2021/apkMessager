package p000X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.1dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC34171dU implements ThreadFactory {
    public static final ThreadFactory A00 = new ThreadFactoryC34171dU();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "firebase-iid-executor");
    }
}
