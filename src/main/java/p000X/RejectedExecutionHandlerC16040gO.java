package p000X;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.0gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RejectedExecutionHandlerC16040gO implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        C24750yX.A0G(runnable, 0);
        C18960nH.A0E("AppInitScheduler", "Executor rejected execution; Running inline.");
        runnable.run();
    }
}
