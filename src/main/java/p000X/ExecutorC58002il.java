package p000X;

import com.facebook.msys.mci.Execution;
import java.util.concurrent.Executor;

/* renamed from: X.2il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ExecutorC58002il implements Executor {
    public static final ExecutorC58002il A00 = new ExecutorC58002il();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Execution.executeOnNetworkContext(new C57762iJ(runnable), 0, 0L, true);
    }
}
