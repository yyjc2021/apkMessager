package p000X;

import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.1b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32931b0 {
    public static final ThreadFactory A03 = new ThreadFactory() { // from class: X.3aj
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "heartbeat-information-executor");
        }
    };
    public C4LU A00;
    public Set A01;
    public Executor A02;
}
