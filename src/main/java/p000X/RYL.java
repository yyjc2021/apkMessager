package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYL implements ThreadFactory {
    public final /* synthetic */ int A00;

    public RYL(int i) {
        this.A00 = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C6O6(runnable, "Loader:DashMediaSource", this.A00);
    }
}
