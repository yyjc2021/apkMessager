package p000X;

import java.util.concurrent.ThreadFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final /* synthetic */ class RYH implements ThreadFactory {
    public /* synthetic */ ThreadFactory A00;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        RunnableC54717RKa runnableC54717RKa = new RunnableC54717RKa();
        runnableC54717RKa.A00 = runnable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return this.A00.newThread(runnableC54717RKa);
    }
}
