package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYK implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        return new Thread(runnable);
    }
}
