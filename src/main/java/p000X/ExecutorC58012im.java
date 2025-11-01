package p000X;

import com.facebook.msys.mci.Execution;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.concurrent.Executor;

/* renamed from: X.2im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ExecutorC58012im implements Executor {
    public static final ExecutorC58012im A00 = new ExecutorC58012im();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Execution.executeOnNetworkContext(new C57762iJ(runnable), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 0L, true);
    }
}
