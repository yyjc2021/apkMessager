package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.02X, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02X {
    public static final AtomicInteger A01 = new AtomicInteger(1);
    public static final Executor A00 = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: X.02Y
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, AbstractC10760Rg.A0V("FbJitTweaker-", C02X.A01.getAndIncrement()));
        }
    });
}
